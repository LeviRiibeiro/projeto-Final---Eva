package com.levi.evafans.util;

/**
 * Formata datas do feed no estilo "há 14 minutos".
 */
public final class TempoRelativo {

    private static final long MINUTO = 60_000L;
    private static final long HORA = 60 * MINUTO;
    private static final long DIA = 24 * HORA;

    private TempoRelativo() { }

    /**
     * @param momento momento do evento, em milissegundos
     * @param agora   momento atual, em milissegundos
     * @return texto como "agora", "há 1 minuto", "há 3 horas" ou "há 2 dias"
     */
    public static String formatar(long momento, long agora) {
        long diferenca = Math.max(0, agora - momento);
        if (diferenca < MINUTO) {
            return "agora";
        }
        if (diferenca < HORA) {
            return plural(diferenca / MINUTO, "minuto", "minutos");
        }
        if (diferenca < DIA) {
            return plural(diferenca / HORA, "hora", "horas");
        }
        return plural(diferenca / DIA, "dia", "dias");
    }

    private static String plural(long valor, String singular, String plural) {
        return "há " + valor + " " + (valor == 1 ? singular : plural);
    }
}
