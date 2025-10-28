# Sistema de Busca de Produtos (Busca Binária)

Este projeto demonstra a implementação do algoritmo de **Busca Binária** (Binary Search) em Java. O sistema gerencia um estoque de produtos e utiliza a busca binária para encontrar itens de forma eficiente.

## Conceitos Aplicados

* **Busca Binária:** O método `Estoque.buscarProduto(String nome)` implementa a busca binária. Este algoritmo só funciona em listas **ordenadas** e tem uma complexidade de tempo de $O(\log n)$, sendo muito mais rápido que a busca linear ($O(n)$) para grandes conjuntos de dados.

* **`Comparable` e `Collections.sort`:**
    * A classe `Produto` implementa `Comparable<Produto>`, definindo a ordem natural dos objetos (neste caso, alfabética pelo `nome`).
    * O método `Estoque.adicionarProduto()` garante que a lista permaneça ordenada. Após adicionar um novo item ao `ArrayList`, ele chama `Collections.sort()`, que usa a implementação `compareTo` do `Produto` para reordenar a lista. Isso é essencial para que a busca binária funcione corretamente.

## Funcionalidades

* Adicionar novos produtos (a lista é reordenada automaticamente).
* Listar todos os produtos (mostrando a ordem alfabética).
* Buscar por um produto pelo nome usando a busca binária e retornar seu índice.

## Como Executar

Você precisará do **JDK (Java Development Kit)** instalado em sua máquina.

1.  Clone ou baixe este repositório.

2.  Abra seu terminal e navegue até a pasta raiz do projeto (`ProjetoBuscaBinaria/`).

3.  Crie um diretório para os arquivos compilados (ex: `bin`):
    ```sh
    mkdir bin
    ```

4.  Compile todos os arquivos `.java` e direcione a saída para o diretório `bin`:
    ```sh
    javac -d bin src/main/java/com/loja/model/*.java src/main/java/com/loja/service/*.java src/main/java/com/loja/Main.java
    ```

5.  Execute a classe `Main` principal, informando ao Java onde encontrar as classes compiladas (usando a flag `-cp` para *classpath*):
    ```sh
    java -cp bin com.loja.Main
    ```