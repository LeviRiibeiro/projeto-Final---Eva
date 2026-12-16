package com.levi.evafans.util;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Testes do texto de tempo do feed (RF08).
 */
public class TempoRelativoTest {

    private static final long AGORA = 1_000_000_000_000L;
    private static final long MINUTO = 60_000L;

    /** RF08: posts de menos de um minuto aparecem como "agora". */
    @Test
    public void menosDeUmMinuto() {
        assertEquals("agora", TempoRelativo.formatar(AGORA - 30_000, AGORA));
    }

    /** RF08: singular e plural de minutos. */
    @Test
    public void minutos() {
        assertEquals("há 1 minuto", TempoRelativo.formatar(AGORA - MINUTO, AGORA));
        assertEquals("há 14 minutos", TempoRelativo.formatar(AGORA - 14 * MINUTO, AGORA));
    }

    /** RF08: horas e dias. */
    @Test
    public void horasEDias() {
        assertEquals("há 2 horas", TempoRelativo.formatar(AGORA - 125 * MINUTO, AGORA));
        assertEquals("há 3 dias", TempoRelativo.formatar(AGORA - 3 * 24 * 60 * MINUTO, AGORA));
    }
}
