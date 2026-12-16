package com.levi.evafans.quiz;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import com.levi.evafans.model.Pergunta;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Testes das regras da partida do quiz (RF07).
 */
public class MotorQuizTest {

    private List<Pergunta> perguntas(int quantidade, int dificuldade) {
        List<Pergunta> lista = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            Pergunta p = new Pergunta("Pergunta de teste número " + i,
                    new String[]{"A" + i, "B" + i, "C" + i, "D" + i}, 0, "EVAs", dificuldade, "teste");
            p.setId(i);
            lista.add(p);
        }
        return lista;
    }

    /** RF07: a partida usa no máximo a quantidade pedida. */
    @Test
    public void partidaLimitaQuantidade() {
        MotorQuiz motor = new MotorQuiz(perguntas(30, 1), 10, new Random(1));
        assertEquals(10, motor.getTotal());
    }

    /** RF07: com menos perguntas que o pedido, usa todas. */
    @Test
    public void partidaComPoucasPerguntas() {
        MotorQuiz motor = new MotorQuiz(perguntas(3, 1), 10, new Random(1));
        assertEquals(3, motor.getTotal());
    }

    /** RF07: acerto soma pontos conforme a dificuldade; erro não soma. */
    @Test
    public void acertoEErroAtualizamPontuacao() {
        MotorQuiz motor = new MotorQuiz(perguntas(2, 3), 2, new Random(1));
        assertTrue(motor.responder(0));
        assertEquals(30, motor.getPontos());
        motor.avancar();
        assertFalse(motor.responder(2));
        assertEquals(30, motor.getPontos());
        assertEquals(1, motor.getAcertos());
        assertTrue(motor.terminou());
    }

    /** RF07: acertos seguidos dão bônus e erro zera a sequência. */
    @Test
    public void sequenciaDaBonus() {
        MotorQuiz motor = new MotorQuiz(perguntas(4, 1), 4, new Random(1));
        motor.responder(0); motor.avancar();   // 10
        motor.responder(0); motor.avancar();   // 10 + 5
        motor.responder(0); motor.avancar();   // 10 + 10
        assertEquals(45, motor.getPontos());
        assertEquals(3, motor.getSequencia());
        motor.responder(1);
        assertEquals(0, motor.getSequencia());
        assertEquals(3, motor.getMelhorSequencia());
    }

    /** RF07: o bônus de sequência tem limite. */
    @Test
    public void bonusTemLimite() {
        assertEquals(0, MotorQuiz.bonus(1));
        assertEquals(5, MotorQuiz.bonus(2));
        assertEquals(MotorQuiz.BONUS_MAXIMO, MotorQuiz.bonus(50));
    }

    /** RF07: não dá para responder duas vezes a mesma pergunta. */
    @Test
    public void naoRespondeDuasVezes() {
        MotorQuiz motor = new MotorQuiz(perguntas(2, 1), 2, new Random(1));
        motor.responder(0);
        assertThrows(IllegalStateException.class, () -> motor.responder(0));
    }

    /** RF07: sem perguntas cadastradas, a partida não começa. */
    @Test
    public void semPerguntasFalha() {
        assertThrows(IllegalArgumentException.class, () -> new MotorQuiz(new ArrayList<>(), 10, new Random()));
    }
}
