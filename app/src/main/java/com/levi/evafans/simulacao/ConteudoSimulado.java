package com.levi.evafans.simulacao;

import com.levi.evafans.model.Membro;

import java.util.ArrayList;
import java.util.List;

/**
 * Membros e posts simulados da comunidade. Os textos são originais, escritos
 * no "jeito" de cada personagem; nenhum é fala copiada do anime.
 */
public final class ConteudoSimulado {

    private ConteudoSimulado() { }

    /** Modelo de post que um membro simulado pode publicar. */
    public static class ModeloPost {
        public final String apelido;
        public final String texto;
        public final String imagem;
        public final String categoria;
        public final boolean destaque;

        ModeloPost(String apelido, String texto, String imagem, String categoria, boolean destaque) {
            this.apelido = apelido;
            this.texto = texto;
            this.imagem = imagem;
            this.categoria = categoria;
            this.destaque = destaque;
        }
    }

    /** @return os membros simulados da comunidade */
    public static List<Membro> membros() {
        List<Membro> l = new ArrayList<>();
        l.add(new Membro("gendo_ikari", "Gendo", "avatar_gendo", 4100, true));
        l.add(new Membro("kaworu_n", "Kaworu", "avatar_kaworu", 3400, true));
        l.add(new Membro("misato_k", "Misato", "avatar_misato", 2850, true));
        l.add(new Membro("asuka02", "Asuka", "avatar_asuka", 2310, true));
        l.add(new Membro("ritsuko_dr", "Ritsuko", "avatar_ritsuko", 2100, true));
        l.add(new Membro("shinji_01", "Shinji", "avatar_shinji", 1720, true));
        l.add(new Membro("maya_ibuki", "Maya", "avatar_maya", 1500, true));
        l.add(new Membro("kensuke_a", "Kensuke", "avatar_kensuke", 1290, true));
        l.add(new Membro("rei00", "Rei", "avatar_rei", 980, true));
        l.add(new Membro("toji_suzu", "Toji", "avatar_toji", 640, true));
        l.add(new Membro("mari_makinami", "Mari", "avatar_mari", 2650, true));
        l.add(new Membro("ryoji_kaji", "Kaji", "avatar_kaji", 1980, true));
        l.add(new Membro("fuyutsuki_k", "Fuyutsuki", "avatar_fuyutsuki", 3700, true));
        l.add(new Membro("makoto_hyuga", "Hyuga", "avatar_hyuga", 1150, true));
        l.add(new Membro("shigeru_aoba", "Aoba", "avatar_aoba", 1080, true));
        l.add(new Membro("hikari_h", "Hikari", "avatar_hikari", 860, true));
        l.add(new Membro("pen_pen", "Pen Pen", "avatar_penpen", 420, true));
        l.add(new Membro("sachiel", "Sachiel", "avatar_anjo", 300, true));
        l.add(new Membro("ramiel", "Ramiel", "avatar_anjo", 300, true));
        l.add(new Membro("israfel", "Israfel", "avatar_anjo", 300, true));
        l.add(new Membro("leliel", "Leliel", "avatar_anjo", 300, true));
        l.add(new Membro("zeruel", "Zeruel", "avatar_anjo", 300, true));
        l.add(new Membro("arael", "Arael", "avatar_anjo", 300, true));
        return l;
    }

    /** Apelidos dos Anjos, que postam no alfabeto enoquiano. */
    public static final String[] ANJOS = {"sachiel", "ramiel", "israfel", "leliel", "zeruel", "arael"};

    /**
     * Função do membro na história. Membros sem função mostram a patente do nível.
     *
     * @param apelido apelido do membro
     * @return a função, ou null se o membro não tiver uma
     */
    public static String funcao(String apelido) {
        if (apelido == null) return null;
        switch (apelido) {
            case "gendo_ikari": return "Comandante da NERV";
            case "fuyutsuki_k": return "Subcomandante da NERV";
            case "misato_k": return "Diretora de Operações";
            case "ritsuko_dr": return "Cientista-chefe";
            case "maya_ibuki": return "Técnica do MAGI";
            case "makoto_hyuga": return "Operador da ponte";
            case "shigeru_aoba": return "Operador da ponte";
            case "ryoji_kaji": return "Agente especial";
            case "shinji_01": return "Piloto da Unidade 01";
            case "asuka02": return "Piloto da Unidade 02";
            case "rei00": return "Piloto da Unidade 00";
            case "mari_makinami": return "Piloto da Unidade 08";
            case "kaworu_n": return "Quinta Criança";
            case "toji_suzu": return "Quarta Criança";
            case "hikari_h": return "Representante da turma";
            case "pen_pen": return "Mascote oficial";
            case "sachiel": return "3º Anjo";
            case "ramiel": return "5º Anjo";
            case "israfel": return "7º Anjo";
            case "leliel": return "12º Anjo";
            case "zeruel": return "14º Anjo";
            case "arael": return "15º Anjo";
            default: return null;
        }
    }

    /** @return true se o membro for um Anjo */
    public static boolean ehAnjo(String apelido) {
        for (String a : ANJOS) {
            if (a.equals(apelido)) return true;
        }
        return false;
    }

    /** @return posts com as fotos da segunda leva */
    public static List<ModeloPost> postsComImagemExtra() {
        List<ModeloPost> l = new ArrayList<>();
        l.add(new ModeloPost("misato_k", "Quando alguém mexe na minha cerveja da geladeira 😤🍺", "post_misato_brava", "Memes", false));
        l.add(new ModeloPost("gendo_ikari", "Quando o relatório do quiz chega atrasado. 🕶️", "post_gendo_oculos", "Memes", true));
        l.add(new ModeloPost("mari_makinami", "Vista de cabeça pra baixo é sempre mais divertida 🙃💗", "post_mari_cabeca_baixo", "Fanart", false));
        l.add(new ModeloPost("ryoji_kaji", "Noite tranquila em Tokyo-3. Ou quase 🌃", "post_kaji_noite", "Geral", false));
        l.add(new ModeloPost("mari_makinami", "Modo batalha ativado! Quem vem comigo? ⚔️", "post_mari_batalha", "Fanart", false));
        l.add(new ModeloPost("hikari_h", "Foto da turma! Até o Toji ficou parado pra foto 📸", "post_turma_escola", "Geral", true));
        l.add(new ModeloPost("kensuke_a", "Wallpaper com os pilotos. Qual é o seu favorito? 🤖", "post_pilotos_banner", "Fanart", false));
        l.add(new ModeloPost("kensuke_a", "Mural gigante com a tripulação toda. Contei 18 pessoas 👀", "post_mural_wille", "Fanart", false));
        l.add(new ModeloPost("maya_ibuki", "Cabine pronta pro teste de hoje 🚀", "post_piloto_cabine", "Geral", false));
        l.add(new ModeloPost("toji_suzu", "Foto nova de perfil, ficou braba? 😎", "post_toji_jaqueta", "Geral", false));
        l.add(new ModeloPost("mari_makinami", "Ajustando os óculos antes da missão 👓", "post_mari_oculos", "Fanart", false));
        l.add(new ModeloPost("shinji_01", "Domingo, fone de ouvido e mais nada 🎧", "post_shinji_cama", "Geral", false));
        l.add(new ModeloPost("ritsuko_dr", "Jaleco novo, mesmo laboratório ☕", "post_ritsuko_jaleco", "Geral", false));
        l.add(new ModeloPost("makoto_hyuga", "Tripulação sempre de bom humor 😄", "post_tripulante_wille", "Geral", false));
        l.add(new ModeloPost("kensuke_a", "Dia de céu azul, dia de filmar 📹☁️", "post_kensuke_ceu", "Geral", false));
        l.add(new ModeloPost("gendo_ikari", "Uma lembrança. 🕶️", "post_gendo_yui", "Geral", false));
        l.add(new ModeloPost("ritsuko_dr", "Pausa pro café. Não me perguntem do MAGI agora 😏☕", "post_ritsuko_oculos", "Geral", false));
        l.add(new ModeloPost("maya_ibuki", "A senpai em foto de arquivo. Elegância 💕", "post_ritsuko_sentada", "Fanart", false));
        l.add(new ModeloPost("makoto_hyuga", "Intervalo na ponte = revista em dia 📰😁", "post_hyuga_revista", "Memes", false));
        return l;
    }

    /** @return posts com as fotos da terceira leva */
    public static List<ModeloPost> postsComImagemTerceira() {
        List<ModeloPost> l = new ArrayList<>();
        l.add(new ModeloPost("makoto_hyuga", "Cara de quem não dormiu depois do turno duplo 😴", "post3_tripulante_cansado", "Memes", false));
        l.add(new ModeloPost("shigeru_aoba", "O Hyuga quando o MAGI dá alerta vermelho 😱", "post3_hyuga_panico", "Memes", false));
        l.add(new ModeloPost("maya_ibuki", "Arte linda da equipe voltando pra casa de trem 🚃💜", "post3_equipe_trem", "Fanart", false));
        l.add(new ModeloPost("maya_ibuki", "Eu e a senpai no turno da noite ☕💕", "post3_ritsuko_maya", "Geral", true));
        l.add(new ModeloPost("ritsuko_dr", "Exame de sincronização concluído. Ele aguentou bem. 🔬", "post3_ritsuko_shinji", "Geral", false));
        l.add(new ModeloPost("misato_k", "Noite de bar com a Ritsuko. Ela fingiu que não queria vir 🍸", "post3_bar_ritsuko_misato", "Geral", false));
        l.add(new ModeloPost("misato_k", "Dia de piscina na NERV? Ninguém me avisou 😑", "post3_piscina_nerv", "Memes", false));
        l.add(new ModeloPost("misato_k", "Sexta-feira oficial começou 🍺🍺🍺", "post3_misato_cerveja", "Memes", true));
        l.add(new ModeloPost("kensuke_a", "Esse meme me pegou 😭 (via @nervcentral)", "post3_meme_gendo", "Memes", false));
        l.add(new ModeloPost("shinji_01", "Ela parece brava, mas eu sei que não é 💜", "post3_unidade01", "Fanart", false));
        l.add(new ModeloPost("kaworu_n", "Uma visita ao Terminal Dogma ✨", "post3_terminal_dogma", "Teorias", false));
        l.add(new ModeloPost("kaworu_n", "Lilith. Tudo começa aqui. 🔴", "post3_lilith", "Teorias", true));
        l.add(new ModeloPost("toji_suzu", "Educação física e o Shinji olhando pro nada 😂", "post3_educacao_fisica", "Memes", false));
        l.add(new ModeloPost("kaworu_n", "Pronto para a sincronia dupla 🎹", "post3_kaworu_shinji", "Fanart", false));
        return l;
    }

    /** @return mensagens dos Anjos (o texto é mostrado no alfabeto enoquiano) */
    public static List<ModeloPost> postsDosAnjos() {
        List<ModeloPost> l = new ArrayList<>();
        a(l, "sachiel", "EU VI A CIDADE");
        a(l, "sachiel", "ONDE ESTA ADAO");
        a(l, "sachiel", "LILIM");
        a(l, "ramiel", "LUZ AZUL");
        a(l, "ramiel", "O ESCUDO NAO CAI");
        a(l, "israfel", "NOS DOIS SOMOS UM");
        a(l, "israfel", "SINCRONIA");
        a(l, "leliel", "A SOMBRA E INFINITA");
        a(l, "leliel", "CAIAM NO MAR DE DIRAC");
        a(l, "zeruel", "EU SOU A FORCA");
        a(l, "zeruel", "ABRAM O PORTAO");
        a(l, "arael", "EU VEJO SEU CORACAO");
        a(l, "arael", "A LUZ E MINHA");
        return l;
    }

    private static void a(List<ModeloPost> l, String anjo, String mensagem) {
        l.add(new ModeloPost(anjo, Enoquiano.PREFIXO + mensagem, null, "Teorias", false));
    }

    /** @return posts com imagem que formam o feed inicial */
    public static List<ModeloPost> postsComImagem() {
        List<ModeloPost> l = new ArrayList<>();
        l.add(new ModeloPost("gendo_ikari", "Reunião com a SEELE em 5 minutos. Pose ensaiada. 🤝", "post_gendo_maos", "Memes", true));
        l.add(new ModeloPost("misato_k", "Missão cumprida, time! ✌️ Hoje tem churrasco lá em casa", "post_misato_paz", "Geral", false));
        l.add(new ModeloPost("asuka02", "Pose oficial da piloto número 1. Podem salvar 😎🔥", "post_asuka_unit02", "Fanart", true));
        l.add(new ModeloPost("rei00", "Lua cheia sobre Tokyo-3. 🌕", "post_rei_lua", "Fanart", false));
        l.add(new ModeloPost("shinji_01", "Foto com o Kaji depois do treino. Ele prometeu me mostrar as melancias 🍉", "post_shinji_kaji", "Geral", false));
        l.add(new ModeloPost("kensuke_a", "Achei essa fanart do comandante brilhando e não consigo parar de rir ✨😂", "post_gendo_fanart", "Fanart", false));
        l.add(new ModeloPost("kaworu_n", "Sorrindo porque hoje tem música no ar 🎶", "post_kaworu_sorriso", "Geral", false));
        l.add(new ModeloPost("maya_ibuki", "Pausa do café com a senpai e a Misato ☕💕", "post_equipe_nerv", "Geral", false));
        l.add(new ModeloPost("asuka02", "Treino de sincronia: dividir o fone sem brigar. Falhamos. 🎧😤", "post_shinji_asuka_musica", "Memes", false));
        l.add(new ModeloPost("ritsuko_dr", "Eu e a Misato no dia da foto oficial. Ela atrasou, óbvio ⏰", "post_misato_ritsuko", "Geral", false));
        l.add(new ModeloPost("shinji_01", "Fanart linda do Kaworu (arte: @aDistracion) 🎨", "post_kaworu_fanart", "Fanart", false));
        l.add(new ModeloPost("misato_k", "Busquei o Shinji na estação. Adivinha quem ficou enjoado no carro 🚗💨", "post_shinji_carro", "Memes", false));
        l.add(new ModeloPost("rei00", "Fui ver a passagem de nível. O verão aqui é longo. ☀️", "post_rei_verao", "Fanart", false));
        l.add(new ModeloPost("gendo_ikari", "Inspeção de rotina. Ninguém me olhe nos olhos. 🕶️", "post_gendo_comandante", "Geral", false));
        l.add(new ModeloPost("shinji_01", "Ela lê revista e eu faço o dever. Divisão justa? 📚🙃", "post_asuka_revista", "Memes", false));
        l.add(new ModeloPost("kaworu_n", "Uma arte antiga que eu adoro ✨", "post_kaworu_arte", "Fanart", false));
        l.add(new ModeloPost("kensuke_a", "Wallpaper novo do celular. Rei sempre impecável 💙", "post_rei_retrato", "Fanart", false));
        l.add(new ModeloPost("rei00", "Teste de ativação concluído. 🔵", "post_rei_entry_plug", "Geral", false));
        return l;
    }

    /** @return posts só de texto, usados no feed inicial e na simulação contínua */
    public static List<ModeloPost> postsDeTexto() {
        List<ModeloPost> l = new ArrayList<>();
        t(l, "misato_k", "Péssimo dia pra lutar contra um Anjo, tá muito quente 🥵🍺", "Geral");
        t(l, "misato_k", "Alguém viu o Pen Pen? Saiu da geladeira de novo 🐧", "Geral");
        t(l, "misato_k", "Relatório entregue, cerveja merecida. Kanpai! 🍻", "Geral");
        t(l, "misato_k", "Shinji, se estiver lendo: hoje o jantar é por sua conta 😇", "Memes");
        t(l, "asuka02", "Unit-02 é a melhor EVA e ponto final 😤🔥", "Geral");
        t(l, "asuka02", "Teste de sincronização hoje: 1º lugar de novo. Alguém surpreso? 💅", "Geral");
        t(l, "asuka02", "Quem errar a pergunta de Anjos difícil me deve um sorvete 🍦", "Memes");
        t(l, "asuka02", "Ninguém lava a louça nessa casa?! 😡🍽️", "Memes");
        t(l, "shinji_01", "Fugir não resolve. Tô tentando lembrar disso hoje 🎧", "Geral");
        t(l, "shinji_01", "Alguém mais acha o violoncelo relaxante? 🎻", "Geral");
        t(l, "shinji_01", "Fiz o quiz de Anjos e errei o Leliel… de novo 😅", "Memes");
        t(l, "shinji_01", "Cozinhei pra três hoje. Ninguém agradeceu 🙃", "Memes");
        t(l, "rei00", "Hoje a lua estava bonita. 🌙", "Geral");
        t(l, "rei00", "Não sei bem o que sentir. Mas gostei do chá. 🍵", "Geral");
        t(l, "rei00", "Obrigada. Acho que é isso que se diz. 💙", "Geral");
        t(l, "kaworu_n", "A música é uma das coisas mais bonitas que os Lilin criaram 🎶", "Teorias");
        t(l, "kaworu_n", "Corações frágeis como vidro merecem cuidado ✨", "Geral");
        t(l, "kaworu_n", "Gabaritei o quiz de Curiosidades. A cultura de vocês é fascinante 😊", "Geral");
        t(l, "toji_suzu", "A representante da turma brigou comigo de novo. Valeu, Hikari 🙄", "Memes");
        t(l, "toji_suzu", "Minha irmã mandou um abraço pra todo mundo da comunidade ❤️", "Geral");
        t(l, "toji_suzu", "Acabou o pão de yakisoba na cantina. Dia arruinado 😩", "Memes");
        t(l, "kensuke_a", "Filmei a decolagem da Unit-01 de longe. Melhor vídeo da minha vida 📹🔥", "Geral");
        t(l, "kensuke_a", "Teoria: quantos cabos umbilicais existem espalhados por Tokyo-3? Bora contar 🧵", "Teorias");
        t(l, "kensuke_a", "Alguém tem fotos da frota da ONU? Troco por vídeos das EVAs ⚓", "Geral");
        t(l, "ritsuko_dr", "Lembrete: entry plug não é lugar pra lanchar. Obrigada. ☕", "Memes");
        t(l, "ritsuko_dr", "MAGI em manutenção hoje à noite. Paciência, gente 🖥️", "Geral");
        t(l, "ritsuko_dr", "Teoria (nem tão teoria): os três MAGI são três lados da mesma pessoa 🤔", "Teorias");
        t(l, "ritsuko_dr", "Meus gatos me ignorando de novo. Clássico 🐈", "Geral");
        t(l, "gendo_ikari", "Tudo de acordo com o cenário. 🕶️", "Geral");
        t(l, "gendo_ikari", "Se vai fazer o quiz, faça. Se não, saia.", "Memes");
        t(l, "gendo_ikari", "Fuyutsuki, assuma o turno. 👓", "Geral");
        t(l, "maya_ibuki", "A senpai fez outro milagre no laboratório hoje 💕", "Geral");
        t(l, "maya_ibuki", "Taxa de sincronização da semana: recorde da Asuka 📈", "Geral");
        t(l, "maya_ibuki", "Ponte de comando silenciosa hoje. Bom sinal? 🤞", "Geral");
        t(l, "kaworu_n", "Teoria: o Pen Pen sabe mais do que todo mundo da NERV 🐧👀", "Teorias");
        t(l, "misato_k", "Teoria: o Kaji só cultiva melancias pra ter desculpa de sumir 🍉🤨", "Teorias");
        return l;
    }

    private static void t(List<ModeloPost> l, String apelido, String texto, String categoria) {
        l.add(new ModeloPost(apelido, texto, null, categoria, false));
    }
}
