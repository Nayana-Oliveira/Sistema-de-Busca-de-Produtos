package com.loja;

import com.loja.model.Produto;
import com.loja.service.Estoque;

public class Main {
    public static void main(String[] args) {
        Estoque estoque = new Estoque();

        System.out.println("=== ADICIONANDO PRODUTOS (FORA DE ORDEM) ===");
        estoque.adicionarProduto(new Produto("Laranja", 103));
        estoque.adicionarProduto(new Produto("Maçã", 101));
        estoque.adicionarProduto(new Produto("Uva", 105));
        estoque.adicionarProduto(new Produto("Banana", 102));

        estoque.listarProdutos();

        System.out.println("=== BUSCANDO PRODUTOS (BUSCA BINÁRIA) ===");
        
        String busca1 = "Maçã";
        int indice1 = estoque.buscarProduto(busca1);
        if (indice1 != -1) {
            System.out.println("'" + busca1 + "' encontrado no índice: " + indice1);
            System.out.println("Detalhes: " + estoque.getProdutoPeloIndice(indice1));
        } else {
            System.out.println("'" + busca1 + "' não encontrado.");
        }

        System.out.println();
        String busca2 = "Pera";
        int indice2 = estoque.buscarProduto(busca2);
        if (indice2 != -1) {
            System.out.println("'" + busca2 + "' encontrado no índice: " + indice2);
        } else {
            System.out.println("'" + busca2 + "' não encontrado.");
        }
    }
}