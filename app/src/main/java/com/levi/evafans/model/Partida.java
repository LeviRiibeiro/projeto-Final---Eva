package com.levi.evafans.model;

/**
 * Resultado de uma partida do quiz, usado no ranking.
 */
public class Partida {

    private long id;
    private String apelido;
    private String categoria;
    private int acertos;
    private int total;
    private int pontos;
    private long jogadaEm;

    public Partida() { }

    public Partida(String apelido, String categoria, int acertos, int total, int pontos, long jogadaEm) {
        this.apelido = apelido;
        this.categoria = categoria;
        this.acertos = acertos;
        this.total = total;
        this.pontos = pontos;
        this.jogadaEm = jogadaEm;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getApelido() { return apelido; }
    public void setApelido(String apelido) { this.apelido = apelido; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getAcertos() { return acertos; }
    public void setAcertos(int acertos) { this.acertos = acertos; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public int getPontos() { return pontos; }
    public void setPontos(int pontos) { this.pontos = pontos; }

    public long getJogadaEm() { return jogadaEm; }
    public void setJogadaEm(long jogadaEm) { this.jogadaEm = jogadaEm; }
}
