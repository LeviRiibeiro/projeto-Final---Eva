# EvaFans

Comunidade para fãs de **Neon Genesis Evangelion**, no estilo do Amino: feed de posts com fotos, perfil com nível e título, ranking e um **quiz** em que os próprios fãs cadastram as perguntas.

- **Aluno:** Levi Ribeiro da Cruz
- **Turma:** Programação de Aplicativos – Noite (101662)
- **Tema:** Rede social e quiz de fãs de Evangelion

O app funciona offline: todos os dados ficam salvos no aparelho, em SQLite.

## Requisitos funcionais

| Código | Requisito |
|--------|-----------|
| RF01 | O app deve permitir cadastrar perguntas do quiz com enunciado, quatro alternativas, a alternativa correta, a categoria e a dificuldade. |
| RF02 | O app deve listar todas as perguntas cadastradas na aba Quiz. |
| RF03 | O app deve abrir uma pergunta pelo seu id para visualização e edição. |
| RF04 | O app deve permitir editar uma pergunta cadastrada. |
| RF05 | O app deve excluir uma pergunta somente após o usuário confirmar. |
| RF06 | O app deve rejeitar perguntas com dados inválidos e mostrar ao usuário o motivo. |
| RF07 | O app deve permitir jogar o quiz por categoria, informando acerto ou erro a cada resposta e a pontuação final, que soma XP ao perfil do fã e entra no ranking. |
| RF08 | O app deve permitir publicar posts no feed da comunidade e curtir posts. |

## Telas

| Tela | Tipo | O que faz |
|------|------|-----------|
| `MainActivity` | Activity | Barra inferior com as abas Início, Quiz, Ranking e Perfil |
| `FeedFragment` | Aba Início | Feed com fotos e textos, filtro por categoria, curtidas e posts novos chegando |
| `QuizFragment` | Aba Quiz | Lista de perguntas (RecyclerView + `PerguntaAdapter`), filtro por categoria e partida rápida |
| `RankingFragment` | Aba Ranking | Membros ordenados por XP |
| `PerfilFragment` | Aba Perfil | Nível, título, XP, estatísticas e edição do perfil |
| `FormPerguntaActivity` | Activity | Cadastro, visualização por id, edição e exclusão de pergunta |
| `JogarQuizActivity` | Activity | Partida de 10 perguntas com placar e resultado |
| `NovoPostActivity` | Activity | Publicação de post no feed |

A navegação entre a aba Quiz e as telas de pergunta e de partida usa **Intent explícita** (`new Intent(context, FormPerguntaActivity.class)`), com o id da pergunta ou a categoria passados como extra. Todos os layouts são em XML.

## Arquitetura

```
com.levi.evafans
├── model/           Pergunta, Post, Membro, Partida (classes simples)
├── data/            EvaDbHelper (SQLiteOpenHelper), DAOs e BancoException
├── validacao/       ValidadorPergunta, ValidadorPost e DadosInvalidosException
├── quiz/            MotorQuiz (regras da partida) e CalculadoraNivel (XP → nível)
├── simulacao/       Membros e posts simulados da comunidade
├── dados_iniciais/  91 perguntas iniciais e carga na primeira abertura
├── util/            Sessao (apelido do usuário) e TempoRelativo ("há 14 minutos")
└── ui/              Activities, Fragments e Adapters
```

- **Banco:** `EvaDbHelper` cria as tabelas `perguntas`, `posts`, `membros` e `partidas` em `onCreate` e as recria em `onUpgrade`. Os dados continuam salvos depois de girar a tela e de fechar o app.
- **SQL seguro:** os DAOs usam `ContentValues` e parâmetros `?`. Nenhum texto digitado pelo usuário é concatenado em comando SQL.
- **Validação fora da Activity:** as regras ficam em `ValidadorPergunta` e `ValidadorPost`, que são classes Java puras e lançam a exceção própria `DadosInvalidosException`. A tela mostra o erro no campo correspondente.
- **Erros do banco:** cada DAO captura `SQLException`, registra no Logcat com `Log.e` e lança `BancoException` com uma mensagem amigável, que a tela mostra num `Toast`. O app não fecha sozinho.
- **Rotação:** a partida em andamento fica num `ViewModel`, e os formulários e filtros guardam o estado em `onSaveInstanceState`.

### Comunidade simulada

Para o feed parecer vivo mesmo sem servidor, o app tem **membros simulados** (misato_k, asuka02, shinji_01, rei00, kaworu_n e outros), criados no próprio aparelho por `SimuladorComunidade`:

- na primeira abertura, o feed já vem com posts de fotos e de texto dos últimos dois dias;
- ao abrir o app de novo, aparecem os posts que esses membros "fizeram" enquanto ele estava fechado;
- com o app aberto, chega um post novo a cada 35–70 segundos, e as curtidas e o ranking mudam.

Os textos desses posts são originais, escritos no jeito de cada personagem. A tela de perfil avisa que os outros membros são simulados.

Detalhes da simulação:

- **27 membros:** pilotos, equipe da NERV, colegas de escola, o Pen Pen e seis Anjos.
- **Mais de mil posts:** `GeradorPosts` combina 50 assuntos da série com frases no estilo de cada membro (3.450 combinações), espalhadas pelos últimos 30 dias.
- **Função ou patente:** cada post mostra, no canto superior direito, a função do membro (por exemplo "Comandante da NERV") ou, se ele não tiver uma, a patente do seu nível, em degradê de arco-íris (`Patentes`).
- **Anjos em enoquiano:** os Anjos postam com as letras do alfabeto enoquiano (`Enoquiano`, imagens em `drawable-nodpi/eno_*.png`). Um toque no post mostra a tradução.

## Matriz de rastreabilidade

| Requisito | Classes principais | Testes JUnit |
|-----------|--------------------|--------------|
| RF01 | `FormPerguntaActivity`, `PerguntaDao.inserir`, `ValidadorPergunta` | `ValidadorPerguntaTest.perguntaValidaPassa` |
| RF02 | `QuizFragment`, `PerguntaAdapter`, `PerguntaDao.listarTodas`, `PerguntaDao.listarPorCategoria` | Teste manual (lista e filtro) |
| RF03 | `FormPerguntaActivity.carregarPergunta`, `PerguntaDao.buscarPorId` | Teste manual (abrir pergunta) |
| RF04 | `FormPerguntaActivity.salvar`, `PerguntaDao.atualizar` | Teste manual (editar e salvar) |
| RF05 | `QuizFragment.aoExcluir`, `FormPerguntaActivity.confirmarExclusao`, `PerguntaDao.excluir` | Teste manual (confirmar e cancelar) |
| RF06 | `ValidadorPergunta`, `ValidadorPost`, `DadosInvalidosException` | `ValidadorPerguntaTest`: `enunciadoVazioFalha`, `enunciadoCurtoFalha`, `alternativaVaziaFalha`, `alternativasRepetidasFalham`, `indiceCorretoForaDoIntervaloFalha`, `categoriaInvalidaFalha`, `dificuldadeInvalidaFalha`, `apelidoComEspacoFalha` |
| RF07 | `JogarQuizActivity`, `MotorQuiz`, `CalculadoraNivel`, `PartidaDao`, `MembroDao.somarXp`, `RankingFragment` | `MotorQuizTest` (7 testes), `CalculadoraNivelTest` (4 testes) |
| RF08 | `FeedFragment`, `PostAdapter`, `NovoPostActivity`, `PostDao`, `SimuladorComunidade`, `TempoRelativo` | `TempoRelativoTest` (3 testes) |

São 23 testes unitários em `app/src/test`.

## Baixar o APK

O APK de depuração está em [`apk/EvaFans.apk`](apk/EvaFans.apk). Baixe pelo celular, permita a instalação de fontes desconhecidas e instale. Funciona no Android 7.0 ou superior.

## Como rodar

1. Clone o repositório e abra a pasta no **Android Studio** (File → Open).
2. Espere o Gradle sincronizar. O projeto usa Gradle 8.9, compileSdk 35 e minSdk 24.
3. Rode o app num emulador ou celular com Android 7.0 ou superior (Run ▶).
4. Para rodar os testes, clique com o botão direito em `app/src/test/java` e escolha **Run 'Tests in java'**, ou rode `./gradlew testDebugUnitTest`.

## Capturas de tela

Capturas feitas num celular Android real (POCO X7 Pro), com o APK de depuração.

| Feed com foto | Feed com patentes | Ranking |
|---|---|---|
| ![Feed com foto](docs/prints/01_feed_foto.jpg) | ![Feed com patentes](docs/prints/02_feed_patentes.jpg) | ![Ranking](docs/prints/03_ranking.jpg) |

| Perfil | Partida: acerto | Partida: erro |
|---|---|---|
| ![Perfil](docs/prints/04_perfil.jpg) | ![Acerto](docs/prints/05_partida_acerto.jpg) | ![Erro](docs/prints/06_partida_erro.jpg) |

## Defeito encontrado e corrigido

**Sintoma:** ao testar o APK num celular com Android 15, o título das telas ficava por baixo da barra de status. Na partida, o texto "Todas · 3 de 10" aparecia encavalado com o relógio, e o mesmo acontecia com o título do banner do feed e do ranking (veja os prints acima, que são de antes da correção).

**Onde estava o problema:** o projeto usa `targetSdk 35`. A partir do Android 15 (API 35), o sistema passa a desenhar todo app de ponta a ponta, inclusive na área da barra de status, e as telas do EvaFans não reservavam espaço para ela.

**Como foi corrigido:** foi criado `res/values-v35/themes.xml`, que mantém o mesmo tema e liga `android:windowOptOutEdgeToEdgeEnforcement`. Assim, nos aparelhos com Android 15 o conteúdo volta a começar abaixo da barra de status. Os aparelhos com versões anteriores não são afetados.

## Créditos

- Imagens dos posts: Neon Genesis Evangelion © Khara / Gainax, usadas sem fins comerciais neste projeto acadêmico. A fanart do Kaworu é de @aDistracion, o meme do Gendo é de @nervcentral e a fanart do Gendo é de autoria desconhecida.
- Letras do alfabeto enoquiano recortadas de uma tabela de referência enviada pelo autor.
- Ícone do app: máscara do Anjo Sachiel, de Neon Genesis Evangelion © Khara / Gainax.
- Avatares, ícones das telas, banner e cores do app são originais.
