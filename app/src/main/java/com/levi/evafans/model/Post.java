package com.levi.evafans.model;

/**
 * Publicação de um fã no feed do EvaFans.
 */
public class Post {

    private long id;
    private String autor;
    private String personagemFavorito;
    private String texto;
    /** Nome do drawable da imagem do post, ou null se o post for só texto. */
    private String imagem;
    private String categoria = "Geral";
    private boolean destaque;
    private int curtidas;
    private long criadoEm;

    public Post() { }

    public Post(String autor, String personagemFavorito, String texto) {
        this.autor = autor;
        this.personagemFavorito = personagemFavorito;
        this.texto = texto;
        this.curtidas = 0;
        this.criadoEm = System.currentTimeMillis();
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getPersonagemFavorito() { return personagemFavorito; }
    public void setPersonagemFavorito(String personagemFavorito) { this.personagemFavorito = personagemFavorito; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }

    public boolean temImagem() { return imagem != null && !imagem.isEmpty(); }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public boolean isDestaque() { return destaque; }
    public void setDestaque(boolean destaque) { this.destaque = destaque; }

    public int getCurtidas() { return curtidas; }
    public void setCurtidas(int curtidas) { this.curtidas = curtidas; }

    public long getCriadoEm() { return criadoEm; }
    public void setCriadoEm(long criadoEm) { this.criadoEm = criadoEm; }
}
