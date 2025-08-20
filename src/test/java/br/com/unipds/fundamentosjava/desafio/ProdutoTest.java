package br.com.unipds.fundamentosjava.desafio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProdutoTest {

    @Test
    void dadoValoresValidos_quandoForCriarUmProduto_entaoDeveRetornarProdutoComOsDadosInformados() {
        final var idEsperado = 1;
        final var nomeProdutoEsperado = "Produto";
        final var precoEsperado = 10.0;
        final var quantidadeEmEstoqueEsperado = 10;

        final var atual = Produto.criar(idEsperado, nomeProdutoEsperado, precoEsperado, quantidadeEmEstoqueEsperado);

        assertNotNull(atual);
        assertEquals(idEsperado, atual.getId());
        assertEquals(nomeProdutoEsperado, atual.getNome());
        assertEquals(precoEsperado, atual.getPreco());
        assertEquals(quantidadeEmEstoqueEsperado, atual.getQuantidadeEmEstoque());
    }

    @Test
    void dadoValoresValidosComPrecoNegativo_quandoForCriarUmProduto_entaoDeveRetornarUmaProdutoException() {
        final var idEsperado = 1;
        final var nomeProdutoEsperado = "Produto";
        final var precoEsperado = -10.0;
        final var quantidadeEmEstoqueEsperado = 10;
        final var mensagemEsperada = "O Preço informado deve ser maior ou igual a zero.";

        final var atual = assertThrows(ProdutoException.class, () -> Produto.criar(idEsperado, nomeProdutoEsperado, precoEsperado, quantidadeEmEstoqueEsperado));

        assertNotNull(atual);
        assertEquals(ProdutoException.class, atual.getClass());
        assertEquals(mensagemEsperada, atual.getMessage());
    }

    @Test
    void dadoValoresValidosComQuantidadeDeEstoqueNegativo_quandoForCriarUmProduto_entaoDeveRetornarUmaProdutoException() {
        final var idEsperado = 1;
        final var nomeProdutoEsperado = "Produto";
        final var precoEsperado = 10.0;
        final var quantidadeEmEstoqueEsperado = -10;
        final var mensagemEsperada = "A quantidade informada deve ser maior ou igual a zero.";

        final var atual = assertThrows(ProdutoException.class, () -> Produto.criar(idEsperado, nomeProdutoEsperado, precoEsperado, quantidadeEmEstoqueEsperado));

        assertNotNull(atual);
        assertEquals(ProdutoException.class, atual.getClass());
        assertEquals(mensagemEsperada, atual.getMessage());
    }

    @Test
    void dadoUmProduto_quandoAlterarPrecoComUmValorNegativo_entaoDeveRetornarUmaProdutoException() {
        final var idEsperado = 1;
        final var nomeProdutoEsperado = "Produto";
        final var precoEsperado = 10.0;
        final var quantidadeEmEstoqueEsperado = 10;
        final var mensagemEsperada = "O Preço informado deve ser maior ou igual a zero.";

        final var umProduto = Produto.criar(idEsperado, nomeProdutoEsperado, precoEsperado, quantidadeEmEstoqueEsperado);
        final var atual = assertThrows(ProdutoException.class, () -> umProduto.atualizarPreco(-2.0));

        assertNotNull(atual);
        assertEquals(ProdutoException.class, atual.getClass());
        assertEquals(mensagemEsperada, atual.getMessage());
    }

    @Test
    void dadoUmProduto_quandoAlterarPrecoComValorMaiorQueZero_entaoDeveRetornarProdutoComPrecoAtualAlterado() {
        final var idEsperado = 1;
        final var nomeProdutoEsperado = "Produto";
        final var precoEsperado = 20.0;
        final var quantidadeEmEstoqueEsperado = 10;

        final var atual = Produto.criar(idEsperado, nomeProdutoEsperado, 0.0, quantidadeEmEstoqueEsperado);
        atual.atualizarPreco(precoEsperado);

        assertNotNull(atual);
        assertEquals(idEsperado, atual.getId());
        assertEquals(nomeProdutoEsperado, atual.getNome());
        assertEquals(precoEsperado, atual.getPreco());
        assertEquals(quantidadeEmEstoqueEsperado, atual.getQuantidadeEmEstoque());
    }

    @Test
    void dadoUmProduto_quandoAlterarEstoqueComValorNegativo_entaoDeveRetornarUmaProdutoException() {
        final var idEsperado = 1;
        final var nomeProdutoEsperado = "Produto";
        final var precoEsperado = 10.0;
        final var quantidadeEmEstoqueEsperado = 0;
        final var mensagemEsperada = "A quantidade informada deve ser maior ou igual a zero.";

        final var umProduto = Produto.criar(idEsperado, nomeProdutoEsperado, precoEsperado, quantidadeEmEstoqueEsperado);
        final var actual = assertThrows(ProdutoException.class, () -> umProduto.atualizarQuantidadeEmEstoque(-5));

        assertNotNull(actual);
        assertEquals(ProdutoException.class, actual.getClass());
        assertEquals(mensagemEsperada, actual.getMessage());
    }

    @Test
    void dadoUmProduto_quandoAlterarEstoqueComValorMaiorQueEstoqueAtual_entaoDeveRetornarProdutoComEstoqueAtualAlterado() {
        final var idEsperado = 1;
        final var nomeProdutoEsperado = "Produto";
        final var precoEsperado = 10.0;
        final var quantidadeEmEstoqueEsperado = 50;

        final var atual = Produto.criar(idEsperado, nomeProdutoEsperado, precoEsperado, 0);
        atual.atualizarQuantidadeEmEstoque(quantidadeEmEstoqueEsperado);

        assertNotNull(atual);
        assertEquals(idEsperado, atual.getId());
        assertEquals(nomeProdutoEsperado, atual.getNome());
        assertEquals(precoEsperado, atual.getPreco());
        assertEquals(quantidadeEmEstoqueEsperado, atual.getQuantidadeEmEstoque());
    }

}
