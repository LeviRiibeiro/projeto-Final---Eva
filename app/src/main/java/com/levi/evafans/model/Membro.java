package com.levi.evafans.model;

/**
 * Membro da comunidade EvaFans. Pode ser o próprio usuário do aparelho
 * ou um membro simulado, usado para dar vida ao feed e ao ranking.
 */
public class Membro {

    private long id;
    private String apelido;
    private String personagemFavorito;
    private String avatar;
    private int xp;
    private boolean simulado;

    public Membro() { }

    public Membro(String apelido, String personagemFavorito, String avatar, int xp, boolean simulado) {
        this.apelido = apelido;
        this.personagemFavorito = personagemFavorito;
        this.avatar = avatar;
        this.xp = xp;
        this.simulado = simulado;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getApelido() { return apelido; }
    public void setApelido(String apelido) { this.apelido = apelido; }

    public String getPersonagemFavorito() { return personagemFavorito; }
    public void setPersonagemFavorito(String personagemFavorito) { this.personagemFavorito = personagemFavorito; }

    /** Nome do drawable do avatar. */
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }

    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = xp; }

    public boolean isSimulado() { return simulado; }
    public void setSimulado(boolean simulado) { this.simulado = simulado; }
}
