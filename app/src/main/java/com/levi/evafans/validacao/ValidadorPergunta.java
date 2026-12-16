package com.levi.evafans.validacao;

import com.levi.evafans.model.Pergunta;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Regras de validação das perguntas do quiz (RF06).
 * Classe Java pura, sem dependência do Android, para poder ser testada com JUnit.
 */
public class ValidadorPergunta {

    public static final int ENUNCIADO_MIN = 10;
    public static final int ENUNCIADO_MAX = 200;
    public static final int ALTERNATIVA_MAX = 80;
    public static final int DIFICULDADE_MIN = 1;
    public static final int DIFICULDADE_MAX = 3;
    public static final int APELIDO_MIN = 3;
    public static final int APELIDO_MAX = 20;

    /** Categorias aceitas no quiz. */
    public static final String[] CATEGORIAS = {"EVAs", "Anjos", "NERV", "Personagens", "Episódios", "Curiosidades"};

    /**
     * Valida todos os campos de uma pergunta.
     *
     * @param pergunta pergunta a ser validada
     * @throws DadosInvalidosException com a primeira regra que não foi atendida
     */
    public void validar(Pergunta pergunta) throws DadosInvalidosException {
        if (pergunta == null) {
            throw new DadosInvalidosException("pergunta", "Pergunta não informada.");
        }
        validarEnunciado(pergunta.getEnunciado());
        validarAlternativas(pergunta.getAlternativas());
        validarIndiceCorreto(pergunta.getIndiceCorreto());
        validarCategoria(pergunta.getCategoria());
        validarDificuldade(pergunta.getDificuldade());
        validarApelido(pergunta.getAutor());
    }

    /**
     * O enunciado é obrigatório e deve ter entre 10 e 200 caracteres.
     *
     * @param enunciado texto da pergunta
     * @throws DadosInvalidosException se estiver vazio ou fora do tamanho
     */
    public void validarEnunciado(String enunciado) throws DadosInvalidosException {
        String texto = limpar(enunciado);
        if (texto.isEmpty()) {
            throw new DadosInvalidosException("enunciado", "Escreva o enunciado da pergunta.");
        }
        if (texto.length() < ENUNCIADO_MIN) {
            throw new DadosInvalidosException("enunciado",
                    "O enunciado precisa ter pelo menos " + ENUNCIADO_MIN + " caracteres.");
        }
        if (texto.length() > ENUNCIADO_MAX) {
            throw new DadosInvalidosException("enunciado",
                    "O enunciado pode ter no máximo " + ENUNCIADO_MAX + " caracteres.");
        }
    }

    /**
     * As quatro alternativas são obrigatórias, com até 80 caracteres, e não podem se repetir.
     *
     * @param alternativas vetor com as quatro alternativas
     * @throws DadosInvalidosException se faltar alguma, se for longa demais ou se houver repetidas
     */
    public void validarAlternativas(String[] alternativas) throws DadosInvalidosException {
        if (alternativas == null || alternativas.length != Pergunta.TOTAL_ALTERNATIVAS) {
            throw new DadosInvalidosException("alternativas", "A pergunta precisa de 4 alternativas.");
        }
        Set<String> vistas = new HashSet<>();
        for (int i = 0; i < alternativas.length; i++) {
            String texto = limpar(alternativas[i]);
            char letra = (char) ('A' + i);
            if (texto.isEmpty()) {
                throw new DadosInvalidosException("alternativa" + letra, "Preencha a alternativa " + letra + ".");
            }
            if (texto.length() > ALTERNATIVA_MAX) {
                throw new DadosInvalidosException("alternativa" + letra,
                        "A alternativa " + letra + " pode ter no máximo " + ALTERNATIVA_MAX + " caracteres.");
            }
            if (!vistas.add(texto.toLowerCase())) {
                throw new DadosInvalidosException("alternativa" + letra,
                        "A alternativa " + letra + " repete outra alternativa.");
            }
        }
    }

    /**
     * A alternativa correta deve ser uma das quatro (índice de 0 a 3).
     *
     * @param indice índice da alternativa correta
     * @throws DadosInvalidosException se estiver fora do intervalo
     */
    public void validarIndiceCorreto(int indice) throws DadosInvalidosException {
        if (indice < 0 || indice >= Pergunta.TOTAL_ALTERNATIVAS) {
            throw new DadosInvalidosException("correta", "Escolha qual alternativa é a correta.");
        }
    }

    /**
     * A categoria deve ser uma das categorias do quiz.
     *
     * @param categoria categoria escolhida
     * @throws DadosInvalidosException se não estiver na lista
     */
    public void validarCategoria(String categoria) throws DadosInvalidosException {
        if (!Arrays.asList(CATEGORIAS).contains(limpar(categoria))) {
            throw new DadosInvalidosException("categoria", "Escolha uma categoria válida.");
        }
    }

    /**
     * A dificuldade vai de 1 (fácil) a 3 (difícil).
     *
     * @param dificuldade nível de dificuldade
     * @throws DadosInvalidosException se estiver fora do intervalo
     */
    public void validarDificuldade(int dificuldade) throws DadosInvalidosException {
        if (dificuldade < DIFICULDADE_MIN || dificuldade > DIFICULDADE_MAX) {
            throw new DadosInvalidosException("dificuldade", "Escolha a dificuldade: fácil, médio ou difícil.");
        }
    }

    /**
     * O apelido tem de 3 a 20 caracteres, só letras, números, ponto e sublinhado.
     *
     * @param apelido apelido do fã
     * @throws DadosInvalidosException se estiver fora do padrão
     */
    public void validarApelido(String apelido) throws DadosInvalidosException {
        String texto = limpar(apelido);
        if (texto.length() < APELIDO_MIN || texto.length() > APELIDO_MAX) {
            throw new DadosInvalidosException("apelido",
                    "O apelido deve ter entre " + APELIDO_MIN + " e " + APELIDO_MAX + " caracteres.");
        }
        if (!texto.matches("[A-Za-z0-9_.]+")) {
            throw new DadosInvalidosException("apelido",
                    "Use só letras, números, ponto ou sublinhado no apelido.");
        }
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.trim();
    }
}
