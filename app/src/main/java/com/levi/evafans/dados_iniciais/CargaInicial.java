package com.levi.evafans.dados_iniciais;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.PerguntaDao;
import com.levi.evafans.model.Pergunta;
import com.levi.evafans.simulacao.SimuladorComunidade;

/**
 * Coloca os dados iniciais no banco uma única vez (primeira abertura do app).
 * Se o fã apagar as perguntas depois, elas não voltam sozinhas.
 */
public final class CargaInicial {

    private static final String TAG = "CargaInicial";
    private static final String ARQUIVO = "evafans_carga";
    private static final String CHAVE_PERGUNTAS = "perguntas_v1";

    private CargaInicial() { }

    /**
     * Executa as cargas que ainda não foram feitas neste aparelho.
     *
     * @param context contexto do app
     */
    public static void executar(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(ARQUIVO, Context.MODE_PRIVATE);
        if (!prefs.getBoolean(CHAVE_PERGUNTAS, false)) {
            try {
                PerguntaDao dao = new PerguntaDao(context);
                for (Pergunta p : PerguntasIniciais.lista()) {
                    dao.inserir(p);
                }
                prefs.edit().putBoolean(CHAVE_PERGUNTAS, true).apply();
            } catch (BancoException e) {
                Log.e(TAG, "Falha ao carregar perguntas iniciais", e);
            }
        }
        SimuladorComunidade.semear(context);
    }
}
