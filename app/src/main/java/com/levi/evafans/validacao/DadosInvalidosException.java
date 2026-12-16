package com.levi.evafans.validacao;

/**
 * Lançada quando o usuário informa dados que não passam nas regras de validação.
 * A mensagem é pensada para ser mostrada diretamente na tela.
 */
public class DadosInvalidosException extends Exception {

    private final String campo;

    /**
     * @param campo    nome do campo com problema (ex.: "enunciado")
     * @param mensagem texto explicando o erro ao usuário
     */
    public DadosInvalidosException(String campo, String mensagem) {
        super(mensagem);
        this.campo = campo;
    }

    /** @return o nome do campo que falhou na validação */
    public String getCampo() {
        return campo;
    }
}
