package br.com.unipds.fundamentosjava.desafio;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Criando Produtos e Alterando Atributos ---");

        try {
            Produto produto1 = Produto.of(101, "Caneta Azul", new BigDecimal("1.50"), 100);
            System.out.println("Produto 1 (Inicial): " + produto1);

            Produto produto1ComNovoPreco = produto1.alterarPreco(new BigDecimal("2.00"));
            System.out.println("Produto 1 (Preço alterado): " + produto1ComNovoPreco);

            Produto produto1ComMaisEstoque = produto1ComNovoPreco.adicionarEstoque(50);
            System.out.println("Produto 1 (Estoque aumentado): " + produto1ComMaisEstoque);

            Produto produto1ComMenosEstoque = produto1ComMaisEstoque.removerEstoque(30);
            System.out.println("Produto 1 (Estoque reduzido): " + produto1ComMenosEstoque);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar/alterar produto 1: " + e.getMessage());
        }

        System.out.println();

        try {
            Produto produto2 = Produto.of(102, "Azul Caneta", new BigDecimal("15.00"), 50);
            System.out.println("Produto 2 (Inicial): " + produto2);

            produto2.removerEstoque(100);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar/alterar produto 2: " + e.getMessage());
        }

        System.out.println();

        try {
            Produto produto3 = Produto.of(103, "Borracha Branca", new BigDecimal("-0.50"), 0);
            System.out.println("Produto 3 (Inicial): " + produto3);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar produto 3: " + e.getMessage());
        }

        System.out.println();

        try {
            Produto produto4 = Produto.of(104, null, new BigDecimal("10.00"), 10);
            System.out.println("Produto 4 (Inicial): " + produto4);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar produto 4: " + e.getMessage());
        }
    }
}
