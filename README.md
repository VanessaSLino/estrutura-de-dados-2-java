# Meus Estudos de Estrutura de Dados II

Este repositório reúne os exercícios práticos que desenvolvi durante a disciplina de Estrutura de Dados II.

A ideia aqui foi implementar as árvores do zero, usando Java puro, para entender de verdade como funcionam os ponteiros, as rotações e o balanceamento de memória, sem depender de bibliotecas prontas.

## O que eu implementei

Aqui você vai encontrar 4 algoritmos principais:

* **Árvore AVL (`QUESTAO2AVL.java`):** Aqui o desafio foi implementar as rotações (simples e duplas) para manter a árvore sempre equilibrada.
* **Árvore Rubro-Negra (`QUESTAO3RB.java`):** A famosa *Red-Black Tree*. Implementei a lógica de coloração e rotação para garantir as propriedades da árvore.
* **Árvore B (`QUESTAO4BTree.java`):** Uma estrutura mais robusta (Ordem 3), focada em como grandes volumes de dados são organizados com splits de nós.

## Como rodar os códigos

Para testar, é só clonar o repositório e compilar o arquivo que você quer ver rodando.

Exemplo no terminal:

```bash
# Compilando a Árvore AVL
javac QUESTAO2AVL.java

# Executando
java QUESTAO2AVL