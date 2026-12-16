package com.levi.evafans.data;

import static com.levi.evafans.data.EvaDbHelper.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.levi.evafans.model.Membro;

import java.util.ArrayList;
import java.util.List;

/**
 * Acesso aos membros da comunidade (o usuário e os membros simulados).
 */
public class MembroDao {

    private static final String TAG = "MembroDao";
    private final EvaDbHelper helper;

    /** @param context contexto usado para abrir o banco */
    public MembroDao(Context context) {
        this.helper = EvaDbHelper.getInstance(context);
    }

    /**
     * Insere o membro, ou ignora se o apelido já existir.
     *
     * @param membro membro a salvar
     * @throws BancoException se a gravação falhar
     */
    public void inserirSeNaoExistir(Membro membro) throws BancoException {
        try {
            ContentValues v = new ContentValues();
            v.put(COL_APELIDO, membro.getApelido());
            v.put(COL_PERSONAGEM, membro.getPersonagemFavorito());
            v.put(COL_AVATAR, membro.getAvatar());
            v.put(COL_XP, membro.getXp());
            v.put(COL_SIMULADO, membro.isSimulado() ? 1 : 0);
            helper.getWritableDatabase().insertWithOnConflict(TABELA_MEMBROS, null, v,
                    SQLiteDatabase.CONFLICT_IGNORE);
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao inserir membro " + membro.getApelido(), e);
            throw new BancoException("Não foi possível salvar o perfil.", e);
        }
    }

    /**
     * Busca um membro pelo apelido.
     *
     * @param apelido apelido do membro
     * @return o membro, ou null se não existir
     * @throws BancoException se a leitura falhar
     */
    public Membro buscarPorApelido(String apelido) throws BancoException {
        try (Cursor c = helper.getReadableDatabase().query(TABELA_MEMBROS, null,
                COL_APELIDO + " = ?", new String[]{apelido}, null, null, null)) {
            return c.moveToFirst() ? deCursor(c) : null;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao buscar membro " + apelido, e);
            throw new BancoException("Não foi possível carregar o perfil.", e);
        }
    }

    /**
     * Lista os membros simulados da comunidade.
     *
     * @return membros simulados
     * @throws BancoException se a leitura falhar
     */
    public List<Membro> listarSimulados() throws BancoException {
        return consultar(COL_SIMULADO + " = 1", null, null);
    }

    /**
     * Ranking geral por XP, do maior para o menor.
     *
     * @return todos os membros ordenados por XP
     * @throws BancoException se a leitura falhar
     */
    public List<Membro> ranking() throws BancoException {
        return consultar(null, null, COL_XP + " DESC");
    }

    /**
     * Soma XP a um membro.
     *
     * @param apelido apelido do membro
     * @param xp      quantidade de XP a somar
     * @throws BancoException se a gravação falhar
     */
    public void somarXp(String apelido, int xp) throws BancoException {
        try {
            helper.getWritableDatabase().execSQL(
                    "UPDATE " + TABELA_MEMBROS + " SET " + COL_XP + " = " + COL_XP + " + ? WHERE " + COL_APELIDO + " = ?",
                    new Object[]{xp, apelido});
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao somar XP de " + apelido, e);
            throw new BancoException("Não foi possível atualizar o XP.", e);
        }
    }

    /**
     * Atualiza apelido e personagem favorito do usuário do aparelho.
     *
     * @param apelidoAntigo apelido atual
     * @param membro        dados novos
     * @throws BancoException se a gravação falhar
     */
    public void atualizarPerfil(String apelidoAntigo, Membro membro) throws BancoException {
        try {
            ContentValues v = new ContentValues();
            v.put(COL_APELIDO, membro.getApelido());
            v.put(COL_PERSONAGEM, membro.getPersonagemFavorito());
            helper.getWritableDatabase().update(TABELA_MEMBROS, v, COL_APELIDO + " = ?",
                    new String[]{apelidoAntigo});
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao atualizar perfil " + apelidoAntigo, e);
            throw new BancoException("Esse apelido já está em uso ou não pôde ser salvo.", e);
        }
    }

    private List<Membro> consultar(String where, String[] args, String ordem) throws BancoException {
        List<Membro> lista = new ArrayList<>();
        try (Cursor c = helper.getReadableDatabase().query(TABELA_MEMBROS, null, where, args,
                null, null, ordem)) {
            while (c.moveToNext()) {
                lista.add(deCursor(c));
            }
            return lista;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao consultar membros", e);
            throw new BancoException("Não foi possível carregar os membros.", e);
        }
    }

    private Membro deCursor(Cursor c) {
        Membro m = new Membro();
        m.setId(c.getLong(c.getColumnIndexOrThrow(COL_ID)));
        m.setApelido(c.getString(c.getColumnIndexOrThrow(COL_APELIDO)));
        m.setPersonagemFavorito(c.getString(c.getColumnIndexOrThrow(COL_PERSONAGEM)));
        m.setAvatar(c.getString(c.getColumnIndexOrThrow(COL_AVATAR)));
        m.setXp(c.getInt(c.getColumnIndexOrThrow(COL_XP)));
        m.setSimulado(c.getInt(c.getColumnIndexOrThrow(COL_SIMULADO)) == 1);
        return m;
    }
}
