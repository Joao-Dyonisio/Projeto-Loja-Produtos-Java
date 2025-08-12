package Entities;

import Exception.EstoqueInsuficienteException;

public class Produto {

    private String nome;
    private Integer quantidade;
    private Double preco;

    public Produto(){}

    public Produto(String nome, Double preco, Integer quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void compraDoProduto(int qtd) {
        if (qtd <= quantidade) {
            quantidade = quantidade - qtd;
            System.out.println("Compra foi realizado com sucesso!!");
            System.out.println("Estoque restante é: " + qtd);
        } else {
            throw new EstoqueInsuficienteException("Estoque insuficiente! Quantidade disponível: " + quantidade);
        }
    }

    public void addProdutoEstoque(int estoque) {
        quantidade = quantidade + estoque;
        System.out.println("Produto adicionado com sucesso no estoque!!");
    }

    public void exibirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço do produto: " + String.format("%.2f", preco));
        System.out.println("Quantidade: " + quantidade);
    }
}
