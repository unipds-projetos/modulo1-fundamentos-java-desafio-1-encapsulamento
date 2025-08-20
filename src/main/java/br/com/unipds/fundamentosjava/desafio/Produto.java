package br.com.unipds.fundamentosjava.desafio;

public class Produto {

    private int id;
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    private Produto(
            final int id,
            final String nome,
            final double preco,
            final int quantidadeEmEstoque
    ) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
        this.validarProduto();
    }

    public static Produto criar(
            final int id,
            final String nome,
            final double preco,
            final int quantidadeEmEstoque
    ) {
        return new Produto(id, nome, preco, quantidadeEmEstoque);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void atualizarPreco(final double preco) throws ProdutoException {
        verificarRegrasDePrecificacao(preco);
        this.preco = preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void atualizarQuantidadeEmEstoque(final int quantidadeEmEstoque) throws ProdutoException {
        verificarRegrasDoEstoque(quantidadeEmEstoque);
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    private void validarProduto() throws ProdutoException {
        verificarRegrasDoNomeDoProduto(this.nome);
        verificarRegrasDePrecificacao(this.preco);
        verificarRegrasDoEstoque(this.quantidadeEmEstoque);
    }

    private static void verificarRegrasDoNomeDoProduto(final String nome) {
        if (nome == null || nome.isEmpty()) {
            throw ProdutoException.criar("Nome do produto não pode ser nulo ou vazio.");
        }
    }

    private static void verificarRegrasDePrecificacao(final double preco) {
        if (preco < 0.0) {
            throw ProdutoException.criar("O Preço informado deve ser maior ou igual a zero.");
        }
    }

    private static void verificarRegrasDoEstoque(final int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw ProdutoException.criar("A quantidade informada deve ser maior ou igual a zero.");
        }
    }

    @Override
    public String toString() {
        return "Produto [ID=" + id + ", Nome=" + nome + ", Preço=" + preco + ", Estoque=" + quantidadeEmEstoque + "]";
    }
}
