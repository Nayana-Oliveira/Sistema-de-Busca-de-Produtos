package com.loja.service;

import com.loja.model.Produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estoque {

    private List<Produto> produtos;

    public Estoque() {
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
        Collections.sort(produtos);
        System.out.println("Produto adicionado e lista reordenada: " + produto.getNome());
    }

    public int buscarProduto(String nome) {
        int inicio = 0;
        int fim = produtos.size() - 1;

        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;
            Produto produtoMeio = produtos.get(meio);
            
            int comparacao = produtoMeio.getNome().compareToIgnoreCase(nome);

            if (comparacao == 0) {
                return meio;
            }

            if (comparacao < 0) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        
        return -1;
    }

    public Produto getProdutoPeloIndice(int index) {
        if (index >= 0 && index < produtos.size()) {
            return produtos.get(index);
        }
        return null;
    }

    public void listarProdutos() {
        System.out.println("\n--- Estoque Ordenado ---");
        if (produtos.isEmpty()) {
            System.out.println("Estoque vazio.");
        } else {
            for (Produto p : produtos) {
                System.out.println(p);
            }
        }
        System.out.println("------------------------\n");
    }
}