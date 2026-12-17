package com.levi.evafans.simulacao;

import java.util.Random;

/**
 * Gera posts variados combinando um assunto de Evangelion com o "jeito" de cada membro.
 * São milhares de combinações possíveis, então o feed quase nunca se repete.
 */
public final class GeradorPosts {

    private GeradorPosts() { }

    /** Assuntos que os fãs comentam. */
    static final String[] TEMAS = {
            "a Operação Yashima", "o episódio 24", "o final de The End of Evangelion",
            "a Unidade 01 em modo berserk", "o Segundo Impacto", "o Projeto de Instrumentalidade",
            "a trilha sonora da série", "o Geofront", "o MAGI", "a Lança de Longinus",
            "o Terminal Dogma", "a cena do elevador", "o Evangelion 3.0+1.0", "a praia vermelha",
            "o dilema do porco-espinho", "a luta contra o Zeruel", "a sincronização de 400%",
            "o Pen Pen", "o violoncelo do Shinji", "o SDAT do Shinji", "a estreia da Mari no 2.0",
            "a cozinha da Misato", "as melancias do Kaji", "a SEELE", "o dummy plug", "o campo AT",
            "a Unidade 08", "a WILLE", "o Wunder", "a abertura da série", "Fly Me to the Moon",
            "o episódio 26", "Tokyo-3 ao pôr do sol", "a escola de Tokyo-3", "o Sachiel", "o Ramiel",
            "o entry plug", "o LCL", "o Kaworu tocando piano", "a Lança de Cassius",
            "a teoria dos três MAGI", "o cabo umbilical", "o quiz difícil de Anjos", "o ranking desta semana",
            "o carro da Misato", "a Operação de captura do Sandalphon", "o Leliel e o mar de Dirac",
            "a Unidade 00 de azul", "o Gendo com as luvas", "a cruz da Misato"
    };

    /** Frases de cada membro; {t} é o assunto. */
    static String[] frases(String apelido) {
        switch (apelido) {
            case "misato_k": return new String[]{
                    "Reunião de emergência sobre {t}. Alguém traz a cerveja? 🍺",
                    "Opinião de capitã: {t} é subestimado demais 😤",
                    "Revendo {t} com o Pen Pen. Ele aprovou 🐧",
                    "Quem me explicar {t} em três frases ganha um jantar 🍜",
                    "Plano tático do dia: falar de {t} sem brigar 📋",
                    "Fiquei o dia todo pensando em {t}… 🤔"};
            case "asuka02": return new String[]{
                    "Sério que ninguém comentou {t} ainda? Vocês são lentos 🙄",
                    "{T}? Fácil. Eu faria melhor 😎",
                    "No meu ranking pessoal, {t} está no top 3. Discordem se tiverem coragem 🔥",
                    "Quem achou {t} chato precisa rever com atenção 😤",
                    "Só eu notei um detalhe novo em {t}? 👀"};
            case "shinji_01": return new String[]{
                    "Revi {t} e… acho que entendi um pouco mais 🎧",
                    "Alguém mais ficou mexido com {t}? 😶",
                    "Tô ouvindo música e pensando em {t} 🎵",
                    "Hoje foi um dia bom. Conversei sobre {t} sem travar 🙂",
                    "{T} me lembra que fugir não ajuda 😔"};
            case "rei00": return new String[]{
                    "{T}. Interessante. 🌙",
                    "Pensei em {t}. Não sei o que sinto. 💙",
                    "Disseram que {t} é importante. Vou ver de novo. 🔵",
                    "{T}… gostei. Acho. 🍵"};
            case "kaworu_n": return new String[]{
                    "{T} é digno de graça, não acham? ✨",
                    "Os Lilin criam coisas belas, como {t} 🎶",
                    "Conversar sobre {t} com vocês me faz feliz 😊",
                    "Até em {t} existe música 🎹"};
            case "toji_suzu": return new String[]{
                    "Mano, {t} foi brabo demais 🔥",
                    "Minha irmã perguntou sobre {t} e eu expliquei tudo errado 😅",
                    "Quem falar mal de {t} me paga um yakisoba 🍞",
                    "{T} é melhor do que qualquer coisa que vocês disserem 🏀"};
            case "kensuke_a": return new String[]{
                    "Thread: tudo o que eu sei sobre {t} 🧵",
                    "Gravei uma análise de {t}, quem quer ver? 🎥",
                    "Curiosidade sobre {t}: tem mais detalhe do que parece ⚓",
                    "{T} em 4K mudaria minha vida 📸"};
            case "ritsuko_dr": return new String[]{
                    "Análise técnica de {t}: inconclusiva, como sempre ☕",
                    "Para quem perguntou sobre {t}: leiam o relatório antes 🖥️",
                    "{T} tem uma lógica que pouca gente percebe 🔬",
                    "Meus gatos não ligam para {t}. Eu ligo. 🐈"};
            case "gendo_ikari": return new String[]{
                    "{T}. Conforme o cenário. 🕶️",
                    "Não discutam {t}. Apenas aceitem.",
                    "{T} não é assunto de vocês. Ainda.",
                    "Fuyutsuki, anote: {t}. 👓"};
            case "maya_ibuki": return new String[]{
                    "A senpai me explicou {t} e foi lindo 💕",
                    "Dados do MAGI sobre {t}: tudo verde ✅",
                    "{T} me deu medo, mas valeu a pena 😖",
                    "Monitorando {t} da ponte agora 📈"};
            case "mari_makinami": return new String[]{
                    "Nyaa~ {t} tem cheiro de aventura 😼",
                    "Quem topa reassistir {t} comigo? 🎶",
                    "{T}! Adoro, adoro, adoro 💗",
                    "Princesa, você viu {t}? 👓✨"};
            case "ryoji_kaji": return new String[]{
                    "Entre uma melancia e outra, pensei em {t} 🍉",
                    "{T} guarda segredos que ninguém conta 🕵️",
                    "Misato, lembra de {t}? 😏",
                    "Dica de amigo: prestem atenção em {t} 🌙"};
            case "hikari_h": return new String[]{
                    "Turma, chega de brigar por causa de {t}! 📚",
                    "Fiz um resumo de {t} para quem faltou 📝",
                    "{T} foi o assunto do almoço hoje 🍱",
                    "Toji, {t} não é desculpa pra não fazer o dever 😤"};
            case "makoto_hyuga": return new String[]{
                    "Plantão na ponte e só pensando em {t} 📟",
                    "{T} me lembra por que eu trabalho aqui 💼",
                    "Misato-san, quer conversar sobre {t}? ☕",
                    "Revista nova falando de {t}, recomendo 📰"};
            case "shigeru_aoba": return new String[]{
                    "Fiz um riff de guitarra inspirado em {t} 🎸",
                    "{T} pede uma trilha de rock 🤘",
                    "Sinal estável e eu pensando em {t} 📡"};
            case "fuyutsuki_k": return new String[]{
                    "Ikari, {t} já foi longe demais.",
                    "Na minha época de professor, {t} seria tema de aula 📖",
                    "Uma partida de shogi e reflexões sobre {t} ♟️"};
            case "pen_pen": return new String[]{
                    "Kwaa! {t}! 🐧",
                    "Kwa kwa… {t}… peixe? 🐟",
                    "🐧❄️ {t} 🐧"};
            default: return null;
        }
    }

    /** Membros que usam o gerador. */
    static final String[] AUTORES = {
            "misato_k", "asuka02", "shinji_01", "rei00", "kaworu_n", "toji_suzu", "kensuke_a",
            "ritsuko_dr", "gendo_ikari", "maya_ibuki", "mari_makinami", "ryoji_kaji", "hikari_h",
            "makoto_hyuga", "shigeru_aoba", "fuyutsuki_k", "pen_pen"
    };

    private static final String[] CATEGORIAS = {"Geral", "Geral", "Teorias", "Memes"};

    /**
     * Cria um post aleatório.
     *
     * @param aleatorio gerador de números aleatórios
     * @return modelo de post pronto para publicar
     */
    public static ConteudoSimulado.ModeloPost gerar(Random aleatorio) {
        String autor = AUTORES[aleatorio.nextInt(AUTORES.length)];
        String[] frases = frases(autor);
        String frase = frases[aleatorio.nextInt(frases.length)];
        String tema = TEMAS[aleatorio.nextInt(TEMAS.length)];
        String texto = contrair(frase.replace("{T}", maiuscula(tema)).replace("{t}", tema));
        String categoria = CATEGORIAS[aleatorio.nextInt(CATEGORIAS.length)];
        return new ConteudoSimulado.ModeloPost(autor, texto, null, categoria, false);
    }

    /**
     * Quantos textos diferentes o gerador consegue criar.
     *
     * @return número de combinações possíveis
     */
    public static int combinacoes() {
        int total = 0;
        for (String a : AUTORES) {
            total += frases(a).length * TEMAS.length;
        }
        return total;
    }

    /** Junta preposição e artigo: "em o" vira "no", "de a" vira "da". */
    static String contrair(String s) {
        return s.replace(" em o ", " no ").replace(" em a ", " na ")
                .replace(" em os ", " nos ").replace(" em as ", " nas ")
                .replace(" de o ", " do ").replace(" de a ", " da ")
                .replace(" de os ", " dos ").replace(" de as ", " das ");
    }

    static String maiuscula(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
