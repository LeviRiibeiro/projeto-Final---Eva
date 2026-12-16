package com.levi.evafans.quiz;

import com.levi.evafans.model.Pergunta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Regras de uma partida do quiz (RF07): sorteia as perguntas, confere as respostas
 * e calcula a pontuação. Não depende do Android, por isso é testada com JUnit.
 *
 * <p>Pontuação: 10 pontos por acerto em pergunta fácil, 20 em média e 30 em difícil,
 * mais um bônus de 5 pontos por acerto seguido a partir do segundo (no máximo 25).</p>
 */
public class MotorQuiz {

    public static final int BONUS_SEQUENCIA = 5;
    public static final int BONUS_MAXIMO = 25;

    private final List<Pergunta> perguntas;
    private int posicao;
    private int acertos;
    private int pontos;
    private int sequencia;
    private int melhorSequencia;
    private boolean respondida;

    /**
     * Monta uma partida com até {@code quantidade} perguntas sorteadas.
     *
     * @param disponiveis perguntas que podem ser sorteadas
     * @param quantidade  quantas perguntas a partida deve ter
     * @param aleatorio   gerador usado no sorteio (permite testes previsíveis)
     * @throws IllegalArgumentException se não houver perguntas ou a quantidade for menor que 1
     */
    public MotorQuiz(List<Pergunta> disponiveis, int quantidade, Random aleatorio) {
        if (disponiveis == null || disponiveis.isEmpty()) {
            throw new IllegalArgumentException("Não há perguntas para jogar.");
        }
        if (quantidade < 1) {
            throw new IllegalArgumentException("A partida precisa de pelo menos 1 pergunta.");
        }
        List<Pergunta> copia = new ArrayList<>(disponiveis);
        Collections.shuffle(copia, aleatorio);
        this.perguntas = copia.subList(0, Math.min(quantidade, copia.size()));
    }

    /** @return a pergunta da vez */
    public Pergunta perguntaAtual() {
        return perguntas.get(posicao);
    }

    /**
     * Registra a resposta da pergunta atual.
     *
     * @param indiceEscolhido alternativa escolhida (0 a 3)
     * @return true se acertou
     * @throws IllegalStateException se a pergunta já foi respondida ou a partida terminou
     */
    public boolean responder(int indiceEscolhido) {
        if (terminou()) {
            throw new IllegalStateException("A partida já terminou.");
        }
        if (respondida) {
            throw new IllegalStateException("Essa pergunta já foi respondida.");
        }
        respondida = true;
        Pergunta atual = perguntaAtual();
        if (atual.isCorreta(indiceEscolhido)) {
            acertos++;
            sequencia++;
            melhorSequencia = Math.max(melhorSequencia, sequencia);
            pontos += pontosBase(atual.getDificuldade()) + bonus(sequencia);
            return true;
        }
        sequencia = 0;
        return false;
    }

    /**
     * Passa para a próxima pergunta. Só pode ser chamado depois de responder.
     *
     * @throws IllegalStateException se a pergunta atual ainda não foi respondida
     */
    public void avancar() {
        if (!respondida) {
            throw new IllegalStateException("Responda antes de avançar.");
        }
        posicao++;
        respondida = false;
    }

    /** @return true quando todas as perguntas foram respondidas */
    public boolean terminou() {
        return posicao >= perguntas.size() || (posicao == perguntas.size() - 1 && respondida);
    }

    /**
     * Pontos de um acerto, conforme a dificuldade.
     *
     * @param dificuldade 1 (fácil), 2 (média) ou 3 (difícil)
     * @return pontos base
     */
    public static int pontosBase(int dificuldade) {
        int nivel = Math.max(1, Math.min(3, dificuldade));
        return nivel * 10;
    }

    /**
     * Bônus por acertos seguidos.
     *
     * @param sequencia quantidade de acertos seguidos, contando o atual
     * @return bônus em pontos
     */
    public static int bonus(int sequencia) {
        if (sequencia < 2) {
            return 0;
        }
        return Math.min(BONUS_MAXIMO, (sequencia - 1) * BONUS_SEQUENCIA);
    }

    /** @return número da pergunta atual, começando em 1 */
    public int getNumeroAtual() { return Math.min(posicao + 1, perguntas.size()); }

    /** @return quantidade de perguntas da partida */
    public int getTotal() { return perguntas.size(); }

    /** @return quantidade de acertos até agora */
    public int getAcertos() { return acertos; }

    /** @return pontos acumulados */
    public int getPontos() { return pontos; }

    /** @return acertos seguidos no momento */
    public int getSequencia() { return sequencia; }

    /** @return maior sequência de acertos da partida */
    public int getMelhorSequencia() { return melhorSequencia; }

    /** @return true se a pergunta atual já foi respondida */
    public boolean isRespondida() { return respondida; }
}
