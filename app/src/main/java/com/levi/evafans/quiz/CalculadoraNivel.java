package com.levi.evafans.quiz;

/**
 * Converte XP em nível e título do fã, no estilo do Amino.
 * O XP necessário cresce a cada nível: do nível n para o n+1 são precisos 100 × n de XP.
 */
public final class CalculadoraNivel {

    public static final int NIVEL_MAXIMO = 20;

    private static final String[] TITULOS = {
            "Civil de Tokyo-3",        // 1-2
            "Estagiário da NERV",      // 3-4
            "Técnico da NERV",         // 5-6
            "Piloto reserva",          // 7-8
            "Piloto EVA",              // 9-11
            "Piloto de elite",         // 12-14
            "Operador do Comando",     // 15-17
            "Comandante da NERV"       // 18-20
    };

    private CalculadoraNivel() { }

    /**
     * XP total para chegar a um nível.
     *
     * @param nivel nível desejado (1 a 20)
     * @return XP acumulado necessário
     */
    public static int xpParaNivel(int nivel) {
        int n = Math.max(1, Math.min(NIVEL_MAXIMO, nivel));
        return 50 * n * (n - 1);
    }

    /**
     * Nível correspondente a um total de XP.
     *
     * @param xp XP acumulado (valores negativos contam como 0)
     * @return nível de 1 a 20
     */
    public static int nivel(int xp) {
        int nivel = 1;
        while (nivel < NIVEL_MAXIMO && xp >= xpParaNivel(nivel + 1)) {
            nivel++;
        }
        return nivel;
    }

    /**
     * Título exibido no perfil.
     *
     * @param nivel nível do fã
     * @return título correspondente
     */
    public static String titulo(int nivel) {
        if (nivel <= 2) return TITULOS[0];
        if (nivel <= 4) return TITULOS[1];
        if (nivel <= 6) return TITULOS[2];
        if (nivel <= 8) return TITULOS[3];
        if (nivel <= 11) return TITULOS[4];
        if (nivel <= 14) return TITULOS[5];
        if (nivel <= 17) return TITULOS[6];
        return TITULOS[7];
    }

    /**
     * Porcentagem do caminho até o próximo nível.
     *
     * @param xp XP acumulado
     * @return valor de 0 a 100 (100 no nível máximo)
     */
    public static int progressoPercentual(int xp) {
        int nivel = nivel(xp);
        if (nivel >= NIVEL_MAXIMO) {
            return 100;
        }
        int inicio = xpParaNivel(nivel);
        int fim = xpParaNivel(nivel + 1);
        return (Math.max(0, xp) - inicio) * 100 / (fim - inicio);
    }
}
