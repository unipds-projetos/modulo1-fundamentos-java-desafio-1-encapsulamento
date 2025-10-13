package br.com.unipds.fundamentosjava.desafio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Representa um produto no domínio da aplicação.
 * <p>
 * A classe é imutável — qualquer modificação gera uma nova instância.
 * </p>
 */
public final class Produto {

    private final int id;
    private final String nome;
    private final BigDecimal preco;
    private final int quantidadeEmEstoque;

    private Produto(int id, String nome, BigDecimal preco, int quantidadeEmEstoque) {
        validarId(id);
        validarNome(nome);
        validarPreco(preco);
        validarQuantidade(quantidadeEmEstoque);

        this.id = id;
        this.nome = nome.trim();
        this.preco = preco.setScale(2, RoundingMode.HALF_UP);
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public static Produto of(int id, String nome, BigDecimal preco, int quantidadeEmEstoque) {
        return new Produto(id, nome, preco, quantidadeEmEstoque);
    }

    public Produto adicionarEstoque(int quantidade) {
        if (quantidade <= 0)
            throw new IllegalArgumentException("A quantidade a adicionar deve ser positiva.");
        return new Produto(this.id, this.nome, this.preco, this.quantidadeEmEstoque + quantidade);
    }

    public Produto removerEstoque(int quantidade) {
        if (quantidade <= 0)
            throw new IllegalArgumentException("A quantidade a remover deve ser positiva.");
        if (quantidade > this.quantidadeEmEstoque)
            throw new IllegalArgumentException("Estoque insuficiente para remoção.");
        return new Produto(this.id, this.nome, this.preco, this.quantidadeEmEstoque - quantidade);
    }

    public Produto alterarPreco(BigDecimal novoPreco) {
        validarPreco(novoPreco);
        return new Produto(this.id, this.nome, novoPreco, this.quantidadeEmEstoque);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    private static void validarId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("O ID deve ser maior que zero.");
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("O nome do produto não pode ser nulo ou vazio.");
    }

    private static void validarPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
    }

    private static void validarQuantidade(int quantidade) {
        if (quantidade < 0)
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
    }

    @Override
    public String toString() {
        return String.format(
                "Produto [ID=%d, Nome=%s, Preço=R$ %s, Estoque=%d]",
                id,
                nome,
                preco.setScale(2, RoundingMode.HALF_UP),
                quantidadeEmEstoque
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Produto)) return false;
        Produto produto = (Produto) o;
        return id == produto.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
