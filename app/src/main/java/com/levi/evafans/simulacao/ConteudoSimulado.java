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
        return l;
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
