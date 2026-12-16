package com.levi.evafans.data;

import static com.levi.evafans.data.EvaDbHelper.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.levi.evafans.model.Pergunta;

import java.util.ArrayList;
import java.util.List;

/**
 * Acesso às perguntas do quiz no SQLite (CRUD completo: RF01 a RF05).
 * Todos os valores digitados pelo usuário entram por ContentValues ou por
 * parâmetros "?", nunca concatenados no SQL.
 */
public class PerguntaDao {

    private static final String TAG = "PerguntaDao";
    private final EvaDbHelper helper;

    /** @param context contexto usado para abrir o banco */
    public PerguntaDao(Context context) {
        this.helper = EvaDbHelper.getInstance(context);
    }

    /**
     * Cadastra uma nova pergunta (RF01).
     *
     * @param pergunta pergunta já validada
     * @return id gerado pelo banco
     * @throws BancoException se a gravação falhar
     */
    public long inserir(Pergunta pergunta) throws BancoException {
        try {
            long id = helper.getWritableDatabase().insertOrThrow(TABELA_PERGUNTAS, null, paraValores(pergunta));
            pergunta.setId(id);
            return id;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao inserir pergunta", e);
            throw new BancoException("Não foi possível salvar a pergunta. Tente novamente.", e);
        }
    }

    /**
     * Lista todas as perguntas, das mais novas para as mais antigas (RF02).
     *
     * @return lista de perguntas (vazia se não houver nenhuma)
     * @throws BancoException se a leitura falhar
     */
    public List<Pergunta> listarTodas() throws BancoException {
        return consultar(null, null);
    }

    /**
     * Lista as perguntas de uma categoria.
     *
     * @param categoria categoria desejada
     * @return perguntas da categoria
     * @throws BancoException se a leitura falhar
     */
    public List<Pergunta> listarPorCategoria(String categoria) throws BancoException {
        return consultar(COL_CATEGORIA + " = ?", new String[]{categoria});
    }

    /**
     * Busca uma pergunta pelo id (RF03).
     *
     * @param id id da pergunta
     * @return a pergunta, ou null se não existir
     * @throws BancoException se a leitura falhar
     */
    public Pergunta buscarPorId(long id) throws BancoException {
        List<Pergunta> lista = consultar(COL_ID + " = ?", new String[]{String.valueOf(id)});
        return lista.isEmpty() ? null : lista.get(0);
    }

    /**
     * Atualiza uma pergunta existente (RF04).
     *
     * @param pergunta pergunta com o id preenchido
     * @return true se alguma linha foi alterada
     * @throws BancoException se a gravação falhar
     */
    public boolean atualizar(Pergunta pergunta) throws BancoException {
        try {
            int linhas = helper.getWritableDatabase().update(TABELA_PERGUNTAS, paraValores(pergunta),
                    COL_ID + " = ?", new String[]{String.valueOf(pergunta.getId())});
            return linhas > 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao atualizar pergunta " + pergunta.getId(), e);
            throw new BancoException("Não foi possível atualizar a pergunta.", e);
        }
    }

    /**
     * Exclui uma pergunta (RF05). A confirmação é pedida na tela antes da chamada.
     *
     * @param id id da pergunta
     * @return true se a pergunta foi excluída
     * @throws BancoException se a exclusão falhar
     */
    public boolean excluir(long id) throws BancoException {
        try {
            return helper.getWritableDatabase().delete(TABELA_PERGUNTAS,
                    COL_ID + " = ?", new String[]{String.valueOf(id)}) > 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao excluir pergunta " + id, e);
            throw new BancoException("Não foi possível excluir a pergunta.", e);
        }
    }

    /**
     * Conta quantas perguntas existem, no total.
     *
     * @return quantidade de perguntas
     * @throws BancoException se a leitura falhar
     */
    public int contar() throws BancoException {
        try (Cursor c = helper.getReadableDatabase()
                .rawQuery("SELECT COUNT(*) FROM " + TABELA_PERGUNTAS, null)) {
            return c.moveToFirst() ? c.getInt(0) : 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao contar perguntas", e);
            throw new BancoException("Não foi possível carregar o quiz.", e);
        }
    }

    /**
     * Conta as perguntas de uma categoria.
     *
     * @param categoria categoria desejada
     * @return quantidade de perguntas na categoria
     * @throws BancoException se a leitura falhar
     */
    public int contarPorCategoria(String categoria) throws BancoException {
        try (Cursor c = helper.getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM " + TABELA_PERGUNTAS + " WHERE " + COL_CATEGORIA + " = ?",
                new String[]{categoria})) {
            return c.moveToFirst() ? c.getInt(0) : 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao contar perguntas da categoria " + categoria, e);
            throw new BancoException("Não foi possível carregar o quiz.", e);
        }
    }

    private List<Pergunta> consultar(String where, String[] args) throws BancoException {
        List<Pergunta> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        try (Cursor c = db.query(TABELA_PERGUNTAS, null, where, args, null, null, COL_ID + " DESC")) {
            while (c.moveToNext()) {
                lista.add(deCursor(c));
            }
            return lista;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao consultar perguntas", e);
            throw new BancoException("Não foi possível carregar as perguntas.", e);
        }
    }

    private ContentValues paraValores(Pergunta p) {
        ContentValues v = new ContentValues();
        v.put(COL_ENUNCIADO, p.getEnunciado().trim());
        v.put(COL_ALT_A, p.getAlternativa(0).trim());
        v.put(COL_ALT_B, p.getAlternativa(1).trim());
        v.put(COL_ALT_C, p.getAlternativa(2).trim());
        v.put(COL_ALT_D, p.getAlternativa(3).trim());
        v.put(COL_CORRETA, p.getIndiceCorreto());
        v.put(COL_CATEGORIA, p.getCategoria());
        v.put(COL_DIFICULDADE, p.getDificuldade());
        v.put(COL_AUTOR, p.getAutor().trim());
        return v;
    }

    private Pergunta deCursor(Cursor c) {
        Pergunta p = new Pergunta();
        p.setId(c.getLong(c.getColumnIndexOrThrow(COL_ID)));
        p.setEnunciado(c.getString(c.getColumnIndexOrThrow(COL_ENUNCIADO)));
        p.setAlternativas(new String[]{
                c.getString(c.getColumnIndexOrThrow(COL_ALT_A)),
                c.getString(c.getColumnIndexOrThrow(COL_ALT_B)),
                c.getString(c.getColumnIndexOrThrow(COL_ALT_C)),
                c.getString(c.getColumnIndexOrThrow(COL_ALT_D))});
        p.setIndiceCorreto(c.getInt(c.getColumnIndexOrThrow(COL_CORRETA)));
        p.setCategoria(c.getString(c.getColumnIndexOrThrow(COL_CATEGORIA)));
        p.setDificuldade(c.getInt(c.getColumnIndexOrThrow(COL_DIFICULDADE)));
        p.setAutor(c.getString(c.getColumnIndexOrThrow(COL_AUTOR)));
        return p;
    }
}
