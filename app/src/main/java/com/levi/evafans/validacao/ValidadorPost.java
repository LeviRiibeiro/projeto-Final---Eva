package com.levi.evafans.validacao;

/**
 * Regras de validação dos posts do feed (RF08).
 */
public class ValidadorPost {

    public static final int TEXTO_MAX = 280;
    public static final String[] CATEGORIAS = {"Geral", "Teorias", "Fanart", "Memes"};

    /**
     * O texto do post é obrigatório e tem no máximo 280 caracteres.
     *
     * @param texto texto do post
     * @throws DadosInvalidosException se estiver vazio ou longo demais
     */
    public void validarTexto(String texto) throws DadosInvalidosException {
        String limpo = texto == null ? "" : texto.trim();
        if (limpo.isEmpty()) {
            throw new DadosInvalidosException("texto", "Escreva alguma coisa antes de publicar.");
        }
        if (limpo.length() > TEXTO_MAX) {
            throw new DadosInvalidosException("texto", "O post pode ter no máximo " + TEXTO_MAX + " caracteres.");
        }
    }
}
