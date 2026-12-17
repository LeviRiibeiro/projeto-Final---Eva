package com.levi.evafans.simulacao;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.MembroDao;
import com.levi.evafans.data.PartidaDao;
import com.levi.evafans.data.PostDao;
import com.levi.evafans.model.Membro;
import com.levi.evafans.model.Partida;
import com.levi.evafans.model.Post;
import com.levi.evafans.util.Sessao;
import com.levi.evafans.validacao.ValidadorPergunta;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Random;

/**
 * Simula a atividade de outros fãs para a comunidade parecer "online":
 * novos posts, curtidas e partidas do quiz. Tudo fica salvo no SQLite.
 * Os membros simulados são identificados assim no README.
 */
public final class SimuladorComunidade {

    private static final String TAG = "SimuladorComunidade";
    private static final String ARQUIVO = "evafans_simulacao";
    private static final String CHAVE_SEMEADO = "semeado_v1";
    private static final String CHAVE_ULTIMA = "ultima_simulacao";
    private static final String CHAVE_EXTRA = "conteudo_v2";
    private static final String CHAVE_TERCEIRA = "conteudo_v3";
    private static final int POSTS_GERADOS = 1000;

    private static final long MINUTO = 60_000L;
    private static final long INTERVALO_POST = 12 * MINUTO;
    private static final long INTERVALO_PARTIDA = 30 * MINUTO;
    private static final int MAX_POSTS_POR_VEZ = 6;
    private static final int MAX_PARTIDAS_POR_VEZ = 3;

    private static final Random aleatorio = new Random();

    private SimuladorComunidade() { }

    /**
     * Cria os membros e o feed inicial, só na primeira abertura.
     *
     * @param context contexto do app
     */
    public static void semear(Context context) {
        SharedPreferences prefs = prefs(context);
        if (prefs.getBoolean(CHAVE_SEMEADO, false)) {
            semearExtra(context);
            return;
        }
        try {
            MembroDao membros = new MembroDao(context);
            for (Membro m : ConteudoSimulado.membros()) {
                membros.inserirSeNaoExistir(m);
            }
            membros.inserirSeNaoExistir(new Membro(Sessao.getApelido(context), "", "avatar_usuario", 0, false));

            PostDao posts = new PostDao(context);
            long agora = System.currentTimeMillis();
            List<ConteudoSimulado.ModeloPost> comImagem = ConteudoSimulado.postsComImagem();
            List<ConteudoSimulado.ModeloPost> deTexto = ConteudoSimulado.postsDeTexto();
            int totalIniciais = comImagem.size() + 14;
            long janela = 48 * 60 * MINUTO;
            int proximaFoto = 0;
            for (int i = 0; i < totalIniciais; i++) {
                // Intercala: dois posts com foto para cada post de texto, enquanto houver fotos.
                ConteudoSimulado.ModeloPost modelo;
                if (i % 3 != 2 && proximaFoto < comImagem.size()) {
                    modelo = comImagem.get(proximaFoto++);
                } else {
                    modelo = deTexto.get(aleatorio.nextInt(deTexto.size()));
                }
                long momento = agora - 5 * MINUTO - (janela * i / totalIniciais)
                        - aleatorio.nextInt((int) (20 * MINUTO));
                Post p = criarPost(modelo, momento);
                p.setCurtidas(3 + aleatorio.nextInt(modelo.destaque ? 80 : 40));
                posts.inserir(p);
            }

            PartidaDao partidas = new PartidaDao(context);
            for (Membro m : ConteudoSimulado.membros()) {
                partidas.inserir(partidaAleatoria(m.getApelido(), agora - aleatorio.nextInt((int) (24 * 60 * MINUTO))));
            }

            prefs.edit().putBoolean(CHAVE_SEMEADO, true).putLong(CHAVE_ULTIMA, agora).apply();
        } catch (BancoException e) {
            Log.e(TAG, "Falha ao criar a comunidade inicial", e);
        }
        semearExtra(context);
    }

    /**
     * Segunda leva de conteúdo: novos membros, novas fotos, posts dos Anjos e
     * mil posts gerados, espalhados pelos últimos 30 dias. Roda uma única vez.
     *
     * @param context contexto do app
     */
    public static void semearExtra(Context context) {
        SharedPreferences prefs = prefs(context);
        if (prefs.getBoolean(CHAVE_EXTRA, false)) {
            semearTerceira(context);
            return;
        }
        try {
            MembroDao membros = new MembroDao(context);
            for (Membro m : ConteudoSimulado.membros()) {
                membros.inserirSeNaoExistir(m);
            }
            long agora = System.currentTimeMillis();
            long janela = 30L * 24 * 60 * MINUTO;
            List<Post> novos = new ArrayList<>();
            Set<String> usados = new HashSet<>();
            int tentativas = 0;
            while (novos.size() < POSTS_GERADOS && tentativas < POSTS_GERADOS * 5) {
                tentativas++;
                ConteudoSimulado.ModeloPost modelo = GeradorPosts.gerar(aleatorio);
                if (usados.add(modelo.apelido + modelo.texto)) {
                    Post p = criarPost(modelo, agora - 10 * MINUTO - (long) (aleatorio.nextDouble() * janela));
                    p.setCurtidas(aleatorio.nextInt(60));
                    novos.add(p);
                }
            }
            List<ConteudoSimulado.ModeloPost> fotos = ConteudoSimulado.postsComImagemExtra();
            for (int i = 0; i < fotos.size(); i++) {
                ConteudoSimulado.ModeloPost modelo = fotos.get(i);
                Post p = criarPost(modelo, agora - 3 * MINUTO - i * 95 * MINUTO - aleatorio.nextInt((int) (30 * MINUTO)));
                p.setCurtidas(10 + aleatorio.nextInt(modelo.destaque ? 120 : 70));
                novos.add(p);
            }
            for (ConteudoSimulado.ModeloPost modelo : ConteudoSimulado.postsDosAnjos()) {
                Post p = criarPost(modelo, agora - 20 * MINUTO - (long) (aleatorio.nextDouble() * 7 * 24 * 60 * MINUTO));
                p.setCurtidas(aleatorio.nextInt(25));
                novos.add(p);
            }
            new PostDao(context).inserirVarios(novos);
            prefs.edit().putBoolean(CHAVE_EXTRA, true).apply();
        } catch (BancoException e) {
            Log.e(TAG, "Falha ao criar a segunda leva de conteúdo", e);
        }
        semearTerceira(context);
    }

    /**
     * Terceira leva: mais fotos dos membros, publicadas nas últimas horas. Roda uma única vez.
     *
     * @param context contexto do app
     */
    public static void semearTerceira(Context context) {
        SharedPreferences prefs = prefs(context);
        if (prefs.getBoolean(CHAVE_TERCEIRA, false)) {
            return;
        }
        try {
            long agora = System.currentTimeMillis();
            List<Post> novos = new ArrayList<>();
            List<ConteudoSimulado.ModeloPost> fotos = ConteudoSimulado.postsComImagemTerceira();
            for (int i = 0; i < fotos.size(); i++) {
                ConteudoSimulado.ModeloPost modelo = fotos.get(i);
                Post p = criarPost(modelo, agora - 2 * MINUTO - i * 40 * MINUTO - aleatorio.nextInt((int) (15 * MINUTO)));
                p.setCurtidas(5 + aleatorio.nextInt(modelo.destaque ? 150 : 80));
                novos.add(p);
            }
            new PostDao(context).inserirVarios(novos);
            prefs.edit().putBoolean(CHAVE_TERCEIRA, true).apply();
        } catch (BancoException e) {
            Log.e(TAG, "Falha ao criar a terceira leva de conteúdo", e);
        }
    }

    /**
     * Gera a atividade que "aconteceu" enquanto o app estava fechado.
     *
     * @param context contexto do app
     * @return quantos posts novos foram criados
     */
    public static int atualizar(Context context) {
        SharedPreferences prefs = prefs(context);
        long agora = System.currentTimeMillis();
        long ultima = prefs.getLong(CHAVE_ULTIMA, agora);
        long passou = Math.max(0, agora - ultima);
        int novosPosts = (int) Math.min(MAX_POSTS_POR_VEZ, passou / INTERVALO_POST);
        int novasPartidas = (int) Math.min(MAX_PARTIDAS_POR_VEZ, passou / INTERVALO_PARTIDA);
        try {
            PostDao posts = new PostDao(context);
            for (int i = 0; i < novosPosts; i++) {
                long momento = ultima + (long) (aleatorio.nextDouble() * passou);
                posts.inserir(criarPost(sortearTexto(), momento));
            }
            simularCurtidas(posts, novosPosts + 2);
            List<Membro> membros = ConteudoSimulado.membros();
            for (int i = 0; i < novasPartidas; i++) {
                registrarPartida(context, membros.get(aleatorio.nextInt(membros.size())).getApelido(),
                        ultima + (long) (aleatorio.nextDouble() * passou));
            }
            prefs.edit().putLong(CHAVE_ULTIMA, agora).apply();
        } catch (BancoException e) {
            Log.e(TAG, "Falha ao atualizar a comunidade", e);
        }
        return novosPosts;
    }

    /**
     * Publica agora um post de um membro simulado (usado com o app aberto).
     *
     * @param context contexto do app
     * @return o post criado, ou null se houver falha no banco
     */
    public static Post publicarAgora(Context context) {
        try {
            PostDao posts = new PostDao(context);
            Post p = criarPost(sortearTexto(), System.currentTimeMillis());
            posts.inserir(p);
            simularCurtidas(posts, 3);
            prefs(context).edit().putLong(CHAVE_ULTIMA, System.currentTimeMillis()).apply();
            return p;
        } catch (BancoException e) {
            Log.e(TAG, "Falha ao publicar post simulado", e);
            return null;
        }
    }

    private static void simularCurtidas(PostDao posts, int quantidade) throws BancoException {
        List<Long> ids = posts.listarIds();
        int limite = Math.min(ids.size(), 12);
        for (int i = 0; i < quantidade && limite > 0; i++) {
            posts.curtir(ids.get(aleatorio.nextInt(limite)), 1 + aleatorio.nextInt(4));
        }
    }

    private static void registrarPartida(Context context, String apelido, long quando) throws BancoException {
        Partida partida = partidaAleatoria(apelido, quando);
        new PartidaDao(context).inserir(partida);
        new MembroDao(context).somarXp(apelido, partida.getPontos());
    }

    private static Partida partidaAleatoria(String apelido, long quando) {
        int total = 10;
        int acertos = 4 + aleatorio.nextInt(7);
        int pontos = acertos * (10 + aleatorio.nextInt(15)) + aleatorio.nextInt(30);
        String categoria = ValidadorPergunta.CATEGORIAS[aleatorio.nextInt(ValidadorPergunta.CATEGORIAS.length)];
        return new Partida(apelido, categoria, acertos, total, pontos, quando);
    }

    private static ConteudoSimulado.ModeloPost sortearTexto() {
        int sorteio = aleatorio.nextInt(10);
        if (sorteio == 0) {
            List<ConteudoSimulado.ModeloPost> anjos = ConteudoSimulado.postsDosAnjos();
            return anjos.get(aleatorio.nextInt(anjos.size()));
        }
        if (sorteio < 4) {
            List<ConteudoSimulado.ModeloPost> textos = ConteudoSimulado.postsDeTexto();
            return textos.get(aleatorio.nextInt(textos.size()));
        }
        return GeradorPosts.gerar(aleatorio);
    }

    private static Post criarPost(ConteudoSimulado.ModeloPost modelo, long momento) {
        Membro autor = null;
        for (Membro m : ConteudoSimulado.membros()) {
            if (m.getApelido().equals(modelo.apelido)) {
                autor = m;
            }
        }
        Post p = new Post(modelo.apelido, autor == null ? "" : autor.getPersonagemFavorito(), modelo.texto);
        p.setImagem(modelo.imagem);
        p.setCategoria(modelo.categoria);
        p.setDestaque(modelo.destaque);
        p.setCriadoEm(momento);
        return p;
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(ARQUIVO, Context.MODE_PRIVATE);
    }
}
