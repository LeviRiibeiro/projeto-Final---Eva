package com.levi.evafans.data;

import static com.levi.evafans.data.EvaDbHelper.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.levi.evafans.model.Post;

import java.util.ArrayList;
import java.util.List;

/**
 * Acesso aos posts do feed da comunidade (RF08).
 */
public class PostDao {

    private static final String TAG = "PostDao";
    /** Quantos posts o feed mostra de cada vez. */
    public static final int LIMITE_FEED = 300;
    private final EvaDbHelper helper;

    /** @param context contexto usado para abrir o banco */
    public PostDao(Context context) {
        this.helper = EvaDbHelper.getInstance(context);
    }

    /**
     * Publica um post no feed.
     *
     * @param post post a publicar
     * @return id gerado
     * @throws BancoException se a gravação falhar
     */
    public long inserir(Post post) throws BancoException {
        try {
            ContentValues v = new ContentValues();
            v.put(COL_AUTOR, post.getAutor());
            v.put(COL_PERSONAGEM, post.getPersonagemFavorito());
            v.put(COL_TEXTO, post.getTexto());
            v.put(COL_IMAGEM, post.getImagem());
            v.put(COL_CATEGORIA, post.getCategoria());
            v.put(COL_DESTAQUE, post.isDestaque() ? 1 : 0);
            v.put(COL_CURTIDAS, post.getCurtidas());
            v.put(COL_CRIADO_EM, post.getCriadoEm());
            long id = helper.getWritableDatabase().insertOrThrow(TABELA_POSTS, null, v);
            post.setId(id);
            return id;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao publicar post", e);
            throw new BancoException("Não foi possível publicar. Tente novamente.", e);
        }
    }

    /**
     * Publica vários posts de uma vez, numa única transação (bem mais rápido).
     *
     * @param lista posts a publicar
     * @throws BancoException se a gravação falhar; nesse caso nenhum post é salvo
     */
    public void inserirVarios(List<Post> lista) throws BancoException {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            for (Post post : lista) {
                inserir(post);
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    /**
     * Lista o feed, do post mais recente para o mais antigo.
     *
     * @param categoria categoria para filtrar, ou null para todas
     * @return posts do feed
     * @throws BancoException se a leitura falhar
     */
    public List<Post> listarFeed(String categoria) throws BancoException {
        String where = categoria == null ? null : COL_CATEGORIA + " = ?";
        String[] args = categoria == null ? null : new String[]{categoria};
        List<Post> lista = new ArrayList<>();
        try (Cursor c = helper.getReadableDatabase().query(TABELA_POSTS, null, where, args,
                null, null, COL_CRIADO_EM + " DESC", String.valueOf(LIMITE_FEED))) {
            while (c.moveToNext()) {
                lista.add(deCursor(c));
            }
            return lista;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao carregar feed", e);
            throw new BancoException("Não foi possível carregar o feed.", e);
        }
    }

    /**
     * Soma curtidas a um post.
     *
     * @param id         id do post
     * @param quantidade quantas curtidas somar (1 quando o usuário curte)
     * @throws BancoException se a gravação falhar
     */
    public void curtir(long id, int quantidade) throws BancoException {
        try {
            helper.getWritableDatabase().execSQL(
                    "UPDATE " + TABELA_POSTS + " SET " + COL_CURTIDAS + " = " + COL_CURTIDAS + " + ? WHERE " + COL_ID + " = ?",
                    new Object[]{quantidade, id});
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao curtir post " + id, e);
            throw new BancoException("Não foi possível curtir o post.", e);
        }
    }

    /**
     * @return data do post mais recente, ou 0 se o feed estiver vazio
     * @throws BancoException se a leitura falhar
     */
    public long dataDoMaisRecente() throws BancoException {
        try (Cursor c = helper.getReadableDatabase()
                .rawQuery("SELECT MAX(" + COL_CRIADO_EM + ") FROM " + TABELA_POSTS, null)) {
            return c.moveToFirst() ? c.getLong(0) : 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao ler data do feed", e);
            throw new BancoException("Não foi possível carregar o feed.", e);
        }
    }

    /**
     * @return ids de todos os posts (usado pela simulação de curtidas)
     * @throws BancoException se a leitura falhar
     */
    public List<Long> listarIds() throws BancoException {
        List<Long> ids = new ArrayList<>();
        try (Cursor c = helper.getReadableDatabase().query(TABELA_POSTS, new String[]{COL_ID},
                null, null, null, null, COL_CRIADO_EM + " DESC")) {
            while (c.moveToNext()) {
                ids.add(c.getLong(0));
            }
            return ids;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao listar ids dos posts", e);
            throw new BancoException("Não foi possível carregar o feed.", e);
        }
    }

    private Post deCursor(Cursor c) {
        Post p = new Post();
        p.setId(c.getLong(c.getColumnIndexOrThrow(COL_ID)));
        p.setAutor(c.getString(c.getColumnIndexOrThrow(COL_AUTOR)));
        p.setPersonagemFavorito(c.getString(c.getColumnIndexOrThrow(COL_PERSONAGEM)));
        p.setTexto(c.getString(c.getColumnIndexOrThrow(COL_TEXTO)));
        p.setImagem(c.getString(c.getColumnIndexOrThrow(COL_IMAGEM)));
        p.setCategoria(c.getString(c.getColumnIndexOrThrow(COL_CATEGORIA)));
        p.setDestaque(c.getInt(c.getColumnIndexOrThrow(COL_DESTAQUE)) == 1);
        p.setCurtidas(c.getInt(c.getColumnIndexOrThrow(COL_CURTIDAS)));
        p.setCriadoEm(c.getLong(c.getColumnIndexOrThrow(COL_CRIADO_EM)));
        return p;
    }
}
