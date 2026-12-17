package com.levi.evafans.simulacao;

import java.text.Normalizer;

/**
 * Converte mensagens dos Anjos para o alfabeto enoquiano.
 * O alfabeto tem 21 letras; J usa a letra de G, K a de C, V e W a de U.
 */
public final class Enoquiano {

    /** Marca, no texto salvo, que o post deve ser mostrado em enoquiano. */
    public static final String PREFIXO = "ENO:";

    private Enoquiano() { }

    /** @return true se o texto do post estiver em enoquiano */
    public static boolean ehEnoquiano(String texto) {
        return texto != null && texto.startsWith(PREFIXO);
    }

    /**
     * @param texto texto salvo do post
     * @return a mensagem em letras comuns, sem a marca e sem acentos, em maiúsculas
     */
    public static String mensagem(String texto) {
        String semMarca = ehEnoquiano(texto) ? texto.substring(PREFIXO.length()) : texto;
        String semAcento = Normalizer.normalize(semMarca, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return semAcento.toUpperCase();
    }

    /**
     * @param letra letra em maiúscula, sem acento
     * @return nome do drawable da letra enoquiana, ou null se não houver equivalente
     */
    public static String drawableDaLetra(char letra) {
        char l;
        switch (letra) {
            case 'J': l = 'G'; break;
            case 'K': l = 'C'; break;
            case 'V':
            case 'W': l = 'U'; break;
            default: l = letra;
        }
        if ("ABCDEFGHILMNOPQRSTUXYZ".indexOf(l) < 0) {
            return null;
        }
        return "eno_" + Character.toLowerCase(l);
    }
}
