package com.levi.evafans.util;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Guarda o apelido do fã que usa este aparelho.
 */
public final class Sessao {

    private static final String ARQUIVO = "evafans_sessao";
    private static final String CHAVE_APELIDO = "apelido";
    public static final String APELIDO_PADRAO = "piloto_novo";

    private Sessao() { }

    /**
     * @param context contexto do app
     * @return apelido salvo, ou o padrão se ainda não foi definido
     */
    public static String getApelido(Context context) {
        return prefs(context).getString(CHAVE_APELIDO, APELIDO_PADRAO);
    }

    /**
     * @param context contexto do app
     * @param apelido novo apelido (já validado)
     */
    public static void setApelido(Context context, String apelido) {
        prefs(context).edit().putString(CHAVE_APELIDO, apelido).apply();
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(ARQUIVO, Context.MODE_PRIVATE);
    }
}
