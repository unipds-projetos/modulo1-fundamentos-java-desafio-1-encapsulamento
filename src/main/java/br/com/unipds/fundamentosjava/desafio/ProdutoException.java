package br.com.unipds.fundamentosjava.desafio;

public class ProdutoException extends RuntimeException {

    private ProdutoException(String message) {
        super(message);
    }

    public static ProdutoException criar(final String mensagem) {
        return new ProdutoException(mensagem);
    }

}
