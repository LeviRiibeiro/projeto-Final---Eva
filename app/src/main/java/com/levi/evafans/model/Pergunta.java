package com.levi.evafans.model;

/**
 * Pergunta do quiz de Evangelion, cadastrada pelos fãs.
 * Cada pergunta tem exatamente quatro alternativas e uma correta.
 */
public class Pergunta {

    public static final int TOTAL_ALTERNATIVAS = 4;

    private long id;
    private String enunciado;
    private String[] alternativas = new String[TOTAL_ALTERNATIVAS];
    private int indiceCorreto;
    private String categoria;
    private int dificuldade;
    private String autor;

    public Pergunta() { }

    public Pergunta(String enunciado, String[] alternativas, int indiceCorreto,
                    String categoria, int dificuldade, String autor) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.indiceCorreto = indiceCorreto;
        this.categoria = categoria;
        this.dificuldade = dificuldade;
        this.autor = autor;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getEnunciado() { return enunciado; }
    public void setEnunciado(String enunciado) { this.enunciado = enunciado; }

    public String[] getAlternativas() { return alternativas; }
    public void setAlternativas(String[] alternativas) { this.alternativas = alternativas; }

    public String getAlternativa(int indice) { return alternativas[indice]; }

    public int getIndiceCorreto() { return indiceCorreto; }
    public void setIndiceCorreto(int indiceCorreto) { this.indiceCorreto = indiceCorreto; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getDificuldade() { return dificuldade; }
    public void setDificuldade(int dificuldade) { this.dificuldade = dificuldade; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    /** Indica se a alternativa escolhida é a correta. */
    public boolean isCorreta(int indiceEscolhido) {
        return indiceEscolhido == indiceCorreto;
    }
}
