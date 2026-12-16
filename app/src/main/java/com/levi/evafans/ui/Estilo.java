package com.levi.evafans.ui;

import android.content.Context;
import android.graphics.Color;

import com.levi.evafans.R;

/**
 * Cores e textos usados em várias telas.
 */
public final class Estilo {

    private Estilo() { }

    /**
     * @param categoria categoria do quiz ou do feed
     * @return cor da categoria
     */
    public static int corDaCategoria(String categoria) {
        if (categoria == null) return Color.parseColor("#7CFC00");
        switch (categoria) {
            case "EVAs": return Color.parseColor("#9B6BE0");
            case "Anjos": return Color.parseColor("#FF5252");
            case "NERV": return Color.parseColor("#FF7A00");
            case "Personagens": return Color.parseColor("#64B5F6");
            case "Episódios": return Color.parseColor("#4DD0C4");
            case "Curiosidades": return Color.parseColor("#F5B82E");
            case "Teorias": return Color.parseColor("#9B6BE0");
            case "Fanart": return Color.parseColor("#E0609E");
            case "Memes": return Color.parseColor("#F5B82E");
            default: return Color.parseColor("#7CFC00");
        }
    }

    /**
     * @param context     contexto para ler os textos
     * @param dificuldade 1, 2 ou 3
     * @return "Fácil", "Médio" ou "Difícil"
     */
    public static String nomeDificuldade(Context context, int dificuldade) {
        switch (dificuldade) {
            case 1: return context.getString(R.string.facil);
            case 2: return context.getString(R.string.medio);
            default: return context.getString(R.string.dificil);
        }
    }
}
