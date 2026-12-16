package com.levi.evafans.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Cria e atualiza o banco SQLite do EvaFans.
 */
public class EvaDbHelper extends SQLiteOpenHelper {

    public static final String NOME_BANCO = "evafans.db";
    public static final int VERSAO = 1;

    public static final String TABELA_PERGUNTAS = "perguntas";
    public static final String COL_ID = "_id";
    public static final String COL_ENUNCIADO = "enunciado";
    public static final String COL_ALT_A = "alternativa_a";
    public static final String COL_ALT_B = "alternativa_b";
    public static final String COL_ALT_C = "alternativa_c";
    public static final String COL_ALT_D = "alternativa_d";
    public static final String COL_CORRETA = "indice_correto";
    public static final String COL_CATEGORIA = "categoria";
    public static final String COL_DIFICULDADE = "dificuldade";
    public static final String COL_AUTOR = "autor";

    public static final String TABELA_POSTS = "posts";
    public static final String COL_PERSONAGEM = "personagem_favorito";
    public static final String COL_TEXTO = "texto";
    public static final String COL_IMAGEM = "imagem";
    public static final String COL_DESTAQUE = "destaque";
    public static final String COL_CURTIDAS = "curtidas";
    public static final String COL_CRIADO_EM = "criado_em";

    public static final String TABELA_MEMBROS = "membros";
    public static final String COL_APELIDO = "apelido";
    public static final String COL_AVATAR = "avatar";
    public static final String COL_XP = "xp";
    public static final String COL_SIMULADO = "simulado";

    public static final String TABELA_PARTIDAS = "partidas";
    public static final String COL_ACERTOS = "acertos";
    public static final String COL_TOTAL = "total";
    public static final String COL_PONTOS = "pontos";
    public static final String COL_JOGADA_EM = "jogada_em";

    private static EvaDbHelper instancia;

    /** Retorna a instância única do helper, para não abrir várias conexões. */
    public static synchronized EvaDbHelper getInstance(Context context) {
        if (instancia == null) {
            instancia = new EvaDbHelper(context.getApplicationContext());
        }
        return instancia;
    }

    private EvaDbHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABELA_PERGUNTAS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_ENUNCIADO + " TEXT NOT NULL, "
                + COL_ALT_A + " TEXT NOT NULL, "
                + COL_ALT_B + " TEXT NOT NULL, "
                + COL_ALT_C + " TEXT NOT NULL, "
                + COL_ALT_D + " TEXT NOT NULL, "
                + COL_CORRETA + " INTEGER NOT NULL, "
                + COL_CATEGORIA + " TEXT NOT NULL, "
                + COL_DIFICULDADE + " INTEGER NOT NULL, "
                + COL_AUTOR + " TEXT NOT NULL)");

        db.execSQL("CREATE TABLE " + TABELA_POSTS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_AUTOR + " TEXT NOT NULL, "
                + COL_PERSONAGEM + " TEXT, "
                + COL_TEXTO + " TEXT NOT NULL, "
                + COL_IMAGEM + " TEXT, "
                + COL_CATEGORIA + " TEXT NOT NULL DEFAULT 'Geral', "
                + COL_DESTAQUE + " INTEGER NOT NULL DEFAULT 0, "
                + COL_CURTIDAS + " INTEGER NOT NULL DEFAULT 0, "
                + COL_CRIADO_EM + " INTEGER NOT NULL)");

        db.execSQL("CREATE TABLE " + TABELA_MEMBROS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_APELIDO + " TEXT NOT NULL UNIQUE, "
                + COL_PERSONAGEM + " TEXT, "
                + COL_AVATAR + " TEXT, "
                + COL_XP + " INTEGER NOT NULL DEFAULT 0, "
                + COL_SIMULADO + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + TABELA_PARTIDAS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_APELIDO + " TEXT NOT NULL, "
                + COL_CATEGORIA + " TEXT NOT NULL, "
                + COL_ACERTOS + " INTEGER NOT NULL, "
                + COL_TOTAL + " INTEGER NOT NULL, "
                + COL_PONTOS + " INTEGER NOT NULL, "
                + COL_JOGADA_EM + " INTEGER NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int versaoNova) {
        db.execSQL("DROP TABLE IF EXISTS " + TABELA_PERGUNTAS);
        db.execSQL("DROP TABLE IF EXISTS " + TABELA_POSTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABELA_MEMBROS);
        db.execSQL("DROP TABLE IF EXISTS " + TABELA_PARTIDAS);
        onCreate(db);
    }
}
