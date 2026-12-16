package com.levi.evafans.quiz;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Testes do cálculo de nível e título do perfil (RF07).
 */
public class CalculadoraNivelTest {

    /** RF07: fã sem XP começa no nível 1. */
    @Test
    public void semXpEstaNoNivel1() {
        assertEquals(1, CalculadoraNivel.nivel(0));
        assertEquals("Civil de Tokyo-3", CalculadoraNivel.titulo(1));
    }

    /** RF07: os limites de nível são respeitados. */
    @Test
    public void limitesDeNivel() {
        assertEquals(1, CalculadoraNivel.nivel(99));
        assertEquals(2, CalculadoraNivel.nivel(100));
        assertEquals(3, CalculadoraNivel.nivel(300));
        assertEquals(9, CalculadoraNivel.nivel(3600));
    }

    /** RF07: o nível nunca passa do máximo. */
    @Test
    public void nivelMaximo() {
        assertEquals(CalculadoraNivel.NIVEL_MAXIMO, CalculadoraNivel.nivel(1_000_000));
        assertEquals(100, CalculadoraNivel.progressoPercentual(1_000_000));
        assertEquals("Comandante da NERV", CalculadoraNivel.titulo(20));
    }

    /** RF07: progresso até o próximo nível. */
    @Test
    public void progressoNoMeioDoNivel() {
        assertEquals(50, CalculadoraNivel.progressoPercentual(50));
        assertEquals(50, CalculadoraNivel.progressoPercentual(200));
    }
}
