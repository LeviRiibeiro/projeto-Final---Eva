package com.levi.evafans.dados_iniciais;

import com.levi.evafans.model.Pergunta;

import java.util.ArrayList;
import java.util.List;

/**
 * Perguntas que já vêm no app na primeira abertura, para o quiz não começar vazio.
 * Os fãs podem cadastrar quantas perguntas quiserem além destas.
 */
public final class PerguntasIniciais {

    private PerguntasIniciais() { }

    private static final int F = 1, M = 2, D = 3;

    /** @return lista com as perguntas iniciais do quiz */
    public static List<Pergunta> lista() {
        List<Pergunta> l = new ArrayList<>();

        // EVAs
        add(l, "Qual EVA o Shinji pilota durante a série?", "Unidade 00", "Unidade 01", "Unidade 02", "Unidade 03", 1, "EVAs", F, "misato_k");
        add(l, "Qual EVA é pilotada pela Asuka?", "Unidade 00", "Unidade 01", "Unidade 02", "Unidade 04", 2, "EVAs", F, "asuka02");
        add(l, "Qual EVA a Rei pilota na maior parte da série?", "Unidade 00", "Unidade 01", "Unidade 02", "Unidade 03", 0, "EVAs", F, "rei00");
        add(l, "Quem era o piloto escolhido para a Unidade 03?", "Kensuke Aida", "Toji Suzuhara", "Kaworu Nagisa", "Hikari Horaki", 1, "EVAs", M, "kensuke_a");
        add(l, "Como se chama o campo de força usado pelas EVAs e pelos Anjos?", "Campo S2", "Campo AT", "Campo LCL", "Campo Magi", 1, "EVAs", F, "ritsuko_dr");
        add(l, "Onde o piloto fica dentro da EVA?", "Cockpit lateral", "Entry plug", "Torre de comando", "Núcleo S2", 1, "EVAs", F, "maya_ibuki");
        add(l, "Qual líquido enche o entry plug durante a sincronização?", "LCL", "Água pesada", "Sangue sintético", "Fluido S2", 0, "EVAs", F, "ritsuko_dr");
        add(l, "Qual é a cor predominante da Unidade 01?", "Vermelho", "Azul", "Roxo", "Branco", 2, "EVAs", F, "shinji_01");
        add(l, "Qual era a cor da Unidade 00 antes de ser repintada de azul?", "Laranja", "Verde", "Preto", "Rosa", 0, "EVAs", M, "rei00");
        add(l, "Como se chama a faca padrão usada pelas EVAs?", "Lâmina sônica", "Progressive Knife", "Espada de Longinus", "Faca térmica", 1, "EVAs", M, "kensuke_a");
        add(l, "O que conecta a EVA à fonte de energia externa?", "Cabo umbilical", "Reator S2", "Bateria solar", "Antena MAGI", 0, "EVAs", F, "maya_ibuki");
        add(l, "Quantas EVAs de produção em massa atacam a Unidade 02 em The End of Evangelion?", "5", "7", "9", "12", 2, "EVAs", D, "asuka02");
        add(l, "Como se chama a medida de ligação entre piloto e EVA?", "Taxa de sincronização", "Índice AT", "Nível de LCL", "Fator S2", 0, "EVAs", F, "ritsuko_dr");
        add(l, "Qual EVA o Kaworu controla no episódio 24?", "Unidade 00", "Unidade 01", "Unidade 02", "Unidade 03", 2, "EVAs", D, "kaworu_n");
        add(l, "O sistema dummy plug foi criado a partir de dados de qual piloto?", "Shinji", "Asuka", "Rei", "Toji", 2, "EVAs", D, "gendo_ikari");
        add(l, "Que tipo de arma foi usada na Operação Yashima?", "Rifle positrônico", "Canhão sônico", "Lança de Longinus", "Míssil N2", 0, "EVAs", M, "misato_k");
        add(l, "De onde veio a energia para o tiro da Operação Yashima?", "Do reator da NERV", "De todo o Japão", "Do núcleo S2", "De baterias das EVAs", 1, "EVAs", M, "misato_k");

        // Anjos
        add(l, "Qual Anjo ataca Tokyo-3 no primeiro episódio?", "Ramiel", "Sachiel", "Shamshel", "Israfel", 1, "Anjos", F, "toji_suzu");
        add(l, "Qual Anjo tem a forma de um octaedro azul?", "Ramiel", "Arael", "Leliel", "Zeruel", 0, "Anjos", F, "shinji_01");
        add(l, "Qual Anjo se divide em dois e exige ataques sincronizados?", "Gaghiel", "Israfel", "Matarael", "Bardiel", 1, "Anjos", M, "asuka02");
        add(l, "Qual Anjo é encontrado ainda em forma de embrião dentro de um vulcão?", "Sandalphon", "Sahaquiel", "Iruel", "Armisael", 0, "Anjos", M, "kensuke_a");
        add(l, "Qual Anjo parece uma aranha e derrama ácido?", "Matarael", "Shamshel", "Leliel", "Gaghiel", 0, "Anjos", M, "toji_suzu");
        add(l, "Qual Anjo tenta cair do espaço sobre Tokyo-3?", "Arael", "Sahaquiel", "Ramiel", "Tabris", 1, "Anjos", M, "misato_k");
        add(l, "Qual Anjo invade o MAGI como se fosse um vírus?", "Iruel", "Leliel", "Bardiel", "Armisael", 0, "Anjos", D, "maya_ibuki");
        add(l, "Qual Anjo engole a Unidade 01 com sua sombra?", "Zeruel", "Leliel", "Arael", "Sachiel", 1, "Anjos", D, "shinji_01");
        add(l, "Qual Anjo toma o controle da Unidade 03?", "Bardiel", "Iruel", "Matarael", "Gaghiel", 0, "Anjos", M, "toji_suzu");
        add(l, "Qual Anjo é derrotado quando a Unidade 01 entra em modo berserk e o devora?", "Zeruel", "Sachiel", "Ramiel", "Sahaquiel", 0, "Anjos", M, "shinji_01");
        add(l, "Qual Anjo ataca a mente da Asuka a partir da órbita?", "Armisael", "Arael", "Leliel", "Israfel", 1, "Anjos", M, "asuka02");
        add(l, "Qual Anjo se funde com a Unidade 00?", "Armisael", "Bardiel", "Iruel", "Tabris", 0, "Anjos", D, "rei00");
        add(l, "Qual é o nome de Kaworu como Anjo?", "Tabris", "Zeruel", "Adam", "Arael", 0, "Anjos", M, "kaworu_n");
        add(l, "Qual Anjo ataca a frota da ONU no mar?", "Gaghiel", "Sandalphon", "Matarael", "Shamshel", 0, "Anjos", M, "kensuke_a");
        add(l, "Qual Anjo luta usando chicotes de energia?", "Shamshel", "Ramiel", "Zeruel", "Israfel", 0, "Anjos", M, "toji_suzu");
        add(l, "Quem é considerado o Primeiro Anjo?", "Lilith", "Adam", "Sachiel", "Tabris", 1, "Anjos", M, "gendo_ikari");
        add(l, "Quem é considerado o Segundo Anjo?", "Adam", "Lilith", "Ramiel", "Tabris", 1, "Anjos", D, "gendo_ikari");
        add(l, "Os seres humanos (Lilin) são considerados qual Anjo?", "O 16º", "O 17º", "O 18º", "O 19º", 2, "Anjos", D, "kaworu_n");
        add(l, "Em que ano aconteceu o Segundo Impacto?", "1995", "2000", "2015", "2020", 1, "Anjos", F, "misato_k");
        add(l, "Onde aconteceu o Segundo Impacto?", "Antártida", "Tóquio", "Alemanha", "Oceano Pacífico", 0, "Anjos", F, "misato_k");

        // NERV
        add(l, "Quem é o comandante da NERV?", "Kozo Fuyutsuki", "Gendo Ikari", "Ryoji Kaji", "Misato Katsuragi", 1, "NERV", F, "gendo_ikari");
        add(l, "Quem é o subcomandante da NERV?", "Kozo Fuyutsuki", "Makoto Hyuga", "Shigeru Aoba", "Ryoji Kaji", 0, "NERV", M, "gendo_ikari");
        add(l, "Como se chama o supercomputador da NERV?", "HAL", "MAGI", "SEELE", "GEHIRN", 1, "NERV", F, "maya_ibuki");
        add(l, "Qual destes NÃO é um dos três computadores do MAGI?", "Melchior", "Balthasar", "Casper", "Lazarus", 3, "NERV", M, "ritsuko_dr");
        add(l, "Quem criou o sistema MAGI?", "Ritsuko Akagi", "Naoko Akagi", "Yui Ikari", "Kozo Fuyutsuki", 1, "NERV", M, "ritsuko_dr");
        add(l, "Qual organização secreta dá ordens à NERV?", "SEELE", "GEHIRN", "WILLE", "ONU", 0, "NERV", F, "kaworu_n");
        add(l, "Como se chamava a organização que deu origem à NERV?", "WILLE", "GEHIRN", "SEELE", "Marduk", 1, "NERV", M, "ritsuko_dr");
        add(l, "Em qual cidade fica a sede da NERV?", "Tokyo-2", "Tokyo-3", "Kyoto", "Matsushiro", 1, "NERV", F, "shinji_01");
        add(l, "Como se chama a enorme caverna subterrânea abaixo de Tokyo-3?", "Geofront", "Terminal Dogma", "Central Dogma", "Hangar 7", 0, "NERV", M, "kensuke_a");
        add(l, "Qual é o plano secreto da SEELE?", "Projeto E", "Projeto de Instrumentalidade Humana", "Projeto Marduk", "Operação Yashima", 1, "NERV", F, "kaworu_n");
        add(l, "Qual destes NÃO trabalha como operador na ponte de comando?", "Maya Ibuki", "Makoto Hyuga", "Shigeru Aoba", "Ryoji Kaji", 3, "NERV", M, "maya_ibuki");
        add(l, "Quem é a cientista-chefe do Projeto E?", "Misato Katsuragi", "Ritsuko Akagi", "Maya Ibuki", "Yui Ikari", 1, "NERV", F, "ritsuko_dr");
        add(l, "Qual é a função da Misato na NERV?", "Chefe de operações táticas", "Cientista-chefe", "Subcomandante", "Piloto reserva", 0, "NERV", M, "misato_k");
        add(l, "Para quem o Kaji trabalha às escondidas além da NERV?", "Só para a SEELE", "Para a SEELE e para o governo japonês", "Para a ONU", "Para a WILLE", 1, "NERV", D, "misato_k");

        // Personagens
        add(l, "Qual é o nome do pai do Shinji?", "Kozo", "Gendo", "Ryoji", "Kaworu", 1, "Personagens", F, "shinji_01");
        add(l, "Qual é o nome da mãe do Shinji?", "Naoko", "Yui", "Kyoko", "Misato", 1, "Personagens", M, "shinji_01");
        add(l, "Qual é o nome completo da Asuka na série clássica?", "Asuka Shikinami Langley", "Asuka Langley Soryu", "Asuka Katsuragi", "Asuka Horaki", 1, "Personagens", F, "asuka02");
        add(l, "Em que país a Asuka foi criada?", "Estados Unidos", "Alemanha", "França", "Japão", 1, "Personagens", M, "asuka02");
        add(l, "Qual é o nome do pinguim que mora com a Misato?", "Pen Pen", "Pingu", "Kiki", "Tux", 0, "Personagens", F, "misato_k");
        add(l, "Qual é a bebida favorita da Misato?", "Café", "Chá verde", "Cerveja", "Refrigerante", 2, "Personagens", F, "misato_k");
        add(l, "Quem são os melhores amigos do Shinji na escola?", "Toji e Kensuke", "Kaji e Makoto", "Kaworu e Shigeru", "Toji e Kaworu", 0, "Personagens", F, "toji_suzu");
        add(l, "Quem é a representante da turma do Shinji?", "Maya Ibuki", "Hikari Horaki", "Rei Ayanami", "Mari Makinami", 1, "Personagens", M, "toji_suzu");
        add(l, "Por que o Toji bate no Shinji logo que se conhecem?", "Por causa de uma briga no futebol", "Porque a irmã dele se feriu na luta", "Por ciúmes da Asuka", "Por ordem da NERV", 1, "Personagens", M, "toji_suzu");
        add(l, "Que instrumento o Shinji toca?", "Piano", "Violino", "Violoncelo", "Guitarra", 2, "Personagens", M, "shinji_01");
        add(l, "Qual é o sobrenome do Kaworu?", "Nagisa", "Ayanami", "Aida", "Fuyutsuki", 0, "Personagens", F, "kaworu_n");
        add(l, "O que o Kaji cultiva escondido no Geofront?", "Tomates", "Melancias", "Flores", "Bonsais", 1, "Personagens", M, "misato_k");
        add(l, "Quantos anos o Shinji tem na série?", "12", "14", "16", "17", 1, "Personagens", F, "kensuke_a");
        add(l, "A Asuka é chamada de qual \"Criança\"?", "Primeira", "Segunda", "Terceira", "Quarta", 1, "Personagens", M, "asuka02");
        add(l, "O Shinji é chamado de qual \"Criança\"?", "Primeira", "Segunda", "Terceira", "Quinta", 2, "Personagens", M, "shinji_01");
        add(l, "Quem é a mãe da Ritsuko?", "Yui Ikari", "Kyoko Zeppelin Soryu", "Naoko Akagi", "Misato Katsuragi", 2, "Personagens", M, "ritsuko_dr");
        add(l, "Fuyutsuki foi professor de qual personagem antes da NERV?", "Misato", "Yui Ikari", "Ritsuko", "Kaji", 1, "Personagens", D, "gendo_ikari");
        add(l, "Qual personagem nova estreia em Evangelion 2.0?", "Mari Illustrious Makinami", "Hikari Horaki", "Maya Ibuki", "Kyoko Soryu", 0, "Personagens", M, "asuka02");
        add(l, "Qual é o sobrenome da Asuka nos filmes Rebuild?", "Langley Soryu", "Shikinami", "Katsuragi", "Makinami", 1, "Personagens", M, "asuka02");
        add(l, "O que a Misato usa sempre no pescoço?", "Uma cruz", "Um relógio", "Uma chave", "Um apito", 0, "Personagens", F, "rei00");

        // Episódios
        add(l, "Quantos episódios tem a série de TV original?", "13", "24", "26", "52", 2, "Episódios", F, "kensuke_a");
        add(l, "Qual filme de 1997 reconta o final da série?", "Death and Rebirth", "The End of Evangelion", "Evangelion 1.0", "Thrice Upon a Time", 1, "Episódios", F, "kaworu_n");
        add(l, "Em que ano a série estreou no Japão?", "1993", "1995", "1997", "2001", 1, "Episódios", F, "kensuke_a");
        add(l, "Qual estúdio produziu a série de TV?", "Gainax", "Studio Ghibli", "Madhouse", "Sunrise", 0, "Episódios", M, "kensuke_a");
        add(l, "Quem é o criador e diretor de Evangelion?", "Hayao Miyazaki", "Hideaki Anno", "Mamoru Oshii", "Satoshi Kon", 1, "Episódios", F, "gendo_ikari");
        add(l, "Quem fez o design dos personagens?", "Yoshiyuki Sadamoto", "Akira Toriyama", "Ikuto Yamashita", "Hiroyuki Imaishi", 0, "Episódios", M, "maya_ibuki");
        add(l, "Qual é a música de abertura da série?", "Fly Me to the Moon", "A Cruel Angel's Thesis", "Komm, süsser Tod", "Beautiful World", 1, "Episódios", F, "asuka02");
        add(l, "Quem canta a música de abertura?", "Megumi Hayashibara", "Yoko Takahashi", "Hikaru Utada", "Arianne", 1, "Episódios", M, "maya_ibuki");
        add(l, "Qual música toca no encerramento dos episódios?", "Fly Me to the Moon", "Beautiful World", "One Last Kiss", "Thanatos", 0, "Episódios", F, "shinji_01");
        add(l, "Quantos filmes tem a série Rebuild of Evangelion?", "3", "4", "5", "6", 1, "Episódios", F, "kaworu_n");
        add(l, "Qual é o último filme da série Rebuild?", "Evangelion 2.0", "Evangelion 3.0", "Evangelion 3.0+1.0", "Evangelion 4.0", 2, "Episódios", M, "kaworu_n");
        add(l, "Qual palavra todos repetem para o Shinji no fim do episódio 26?", "Adeus", "Parabéns", "Obrigado", "Bem-vindo", 1, "Episódios", F, "rei00");

        // Curiosidades
        add(l, "O que acontece com os prédios de Tokyo-3 durante um ataque?", "Ganham escudos AT", "Descem para o subsolo", "São evacuados e explodem", "Viram canhões", 1, "Curiosidades", M, "kensuke_a");
        add(l, "Em que as pessoas se transformam durante a Instrumentalidade?", "Em Anjos", "Em LCL", "Em EVAs", "Em luz", 1, "Curiosidades", M, "kaworu_n");
        add(l, "Qual arma é arremessada para derrotar Arael?", "Rifle positrônico", "Lança de Longinus", "Progressive Knife", "Bomba N2", 1, "Curiosidades", M, "rei00");
        add(l, "Para onde vai a Lança de Longinus depois de ser arremessada contra Arael?", "Para o fundo do mar", "Para a órbita da Lua", "Para o Terminal Dogma", "Para a Antártida", 1, "Curiosidades", D, "rei00");
        add(l, "Qual dilema a Ritsuko cita para explicar a solidão do Shinji?", "Dilema do prisioneiro", "Dilema do porco-espinho", "Dilema do bonde", "Dilema do náufrago", 1, "Curiosidades", M, "ritsuko_dr");
        add(l, "Qual é o carro esportivo azul da Misato na série?", "Renault Alpine A310", "Nissan Skyline", "Mazda RX-7", "Toyota Supra", 0, "Curiosidades", D, "misato_k");
        add(l, "A palavra Evangelion vem do grego e significa:", "Guerreiro", "Boa nova", "Anjo caído", "Máquina", 1, "Curiosidades", M, "kaworu_n");
        add(l, "Em que ano a Netflix lançou Evangelion no mundo todo?", "2015", "2017", "2019", "2021", 2, "Curiosidades", M, "kensuke_a");
        return l;
    }

    private static void add(List<Pergunta> l, String enunciado, String a, String b, String c, String d,
                            int correta, String categoria, int dificuldade, String autor) {
        l.add(new Pergunta(enunciado, new String[]{a, b, c, d}, correta, categoria, dificuldade, autor));
    }
}
