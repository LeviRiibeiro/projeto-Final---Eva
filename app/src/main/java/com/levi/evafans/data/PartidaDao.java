package com.levi.evafans.data;

import static com.levi.evafans.data.EvaDbHelper.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.util.Log;

import com.levi.evafans.model.Partida;

import java.util.ArrayList;
import java.util.List;

/**
 * Acesso ao histórico de partidas do quiz (RF07).
 */
public class PartidaDao {

    private static final String TAG = "PartidaDao";
    private final EvaDbHelper helper;

    /** @param context contexto usado para abrir o banco */
    public PartidaDao(Context context) {
        this.helper = EvaDbHelper.getInstance(context);
    }

    /**
     * Registra uma partida terminada.
     *
     * @param partida resultado da partida
     * @return id gerado
     * @throws BancoException se a gravação falhar
     */
    public long inserir(Partida partida) throws BancoException {
        try {
            ContentValues v = new ContentValues();
            v.put(COL_APELIDO, partida.getApelido());
            v.put(COL_CATEGORIA, partida.getCategoria());
            v.put(COL_ACERTOS, partida.getAcertos());
            v.put(COL_TOTAL, partida.getTotal());
            v.put(COL_PONTOS, partida.getPontos());
            v.put(COL_JOGADA_EM, partida.getJogadaEm());
            long id = helper.getWritableDatabase().insertOrThrow(TABELA_PARTIDAS, null, v);
            partida.setId(id);
            return id;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao salvar partida", e);
            throw new BancoException("Não foi possível salvar o resultado da partida.", e);
        }
    }

    /**
     * Melhores partidas, pela pontuação.
     *
     * @param limite quantas partidas trazer
     * @return partidas ordenadas da maior para a menor pontuação
     * @throws BancoException se a leitura falhar
     */
    public List<Partida> melhores(int limite) throws BancoException {
        return consultar(null, null, String.valueOf(limite));
    }

    /**
     * Partidas de um membro.
     *
     * @param apelido apelido do membro
     * @return partidas do membro
     * @throws BancoException se a leitura falhar
     */
    public List<Partida> doMembro(String apelido) throws BancoException {
        return consultar(COL_APELIDO + " = ?", new String[]{apelido}, null);
    }

    private List<Partida> consultar(String where, String[] args, String limite) throws BancoException {
        List<Partida> lista = new ArrayList<>();
        try (Cursor c = helper.getReadableDatabase().query(TABELA_PARTIDAS, null, where, args,
                null, null, COL_PONTOS + " DESC, " + COL_JOGADA_EM + " DESC", limite)) {
            while (c.moveToNext()) {
                Partida p = new Partida();
                p.setId(c.getLong(c.getColumnIndexOrThrow(COL_ID)));
                p.setApelido(c.getString(c.getColumnIndexOrThrow(COL_APELIDO)));
                p.setCategoria(c.getString(c.getColumnIndexOrThrow(COL_CATEGORIA)));
                p.setAcertos(c.getInt(c.getColumnIndexOrThrow(COL_ACERTOS)));
                p.setTotal(c.getInt(c.getColumnIndexOrThrow(COL_TOTAL)));
                p.setPontos(c.getInt(c.getColumnIndexOrThrow(COL_PONTOS)));
                p.setJogadaEm(c.getLong(c.getColumnIndexOrThrow(COL_JOGADA_EM)));
                lista.add(p);
            }
            return lista;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao consultar partidas", e);
            throw new BancoException("Não foi possível carregar o ranking.", e);
        }
    }
}
