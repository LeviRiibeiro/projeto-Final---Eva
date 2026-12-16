package com.levi.evafans.data;

/**
 * Representa uma falha ao acessar o banco SQLite.
 * A mensagem é amigável e pode ser mostrada ao usuário; o erro técnico vai para o Logcat.
 */
public class BancoException extends Exception {

    /**
     * @param mensagem texto para o usuário
     * @param causa    exceção original do SQLite
     */
    public BancoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
