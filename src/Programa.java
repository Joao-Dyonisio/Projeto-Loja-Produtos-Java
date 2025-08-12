import Entities.Produto;
import Exception.EstoqueInsuficienteException;
import Exception.OpcaoInvalidaException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Produto produto = new Produto();

        System.out.println("**** LOJA DE PRODUTOS ****");
        System.out.println();

        while (true) {
                System.out.println("1 - Cadastrar um novo produto \n" +
                        "2 - Fazer uma nova compra \n" +
                        "3 - Adicionar um novo produto \n" +
                        "4 - Exibir informações do produto \n" +
                        "5 - Sair da LOJA DE PRODUTOS \n");

                int opcao = validarEntrada(sc, "Escolha uma das opções: ");

            try {
                validarOpcao(opcao);
                if(opcao == 1) {
                    System.out.println();
                    System.out.println("Informe o novo produto para cadastro: ");
                    String nome = sc.next();
                    System.out.println("Informe a quantidade para o Estoque: ");
                    int qtdEstoque = sc.nextInt();
                    System.out.println("informe o preço do produto: ");
                    double preco = sc.nextDouble();
                    produto = new Produto(nome, preco, qtdEstoque);
                    System.out.println("Produto adicionado com sucesso!!");
                    System.out.println();
                }
                else if(opcao == 2) {
                    System.out.println();
                    System.out.print("Infome a quantidade: ");
                    int quantidade = sc.nextInt();

                    try {
                        produto.compraDoProduto(quantidade);
                    } catch (EstoqueInsuficienteException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    System.out.println();

                } else if (opcao == 3) {
                    System.out.println();
                    System.out.print("Informe a quantidade que deseja comprar: ");
                    int adicionarEstoque = sc.nextInt();
                    produto.addProdutoEstoque(adicionarEstoque);
                    System.out.println("Adicionado ao estoque com sucesso!!");
                    System.out.println();
                }
                else if (opcao == 4) {
                    System.out.println();
                    produto.exibirInformacoes();
                } else if (opcao == 5) {
                    System.out.println();
                    System.out.println("SAINDO DO PROGRAMA...");
                    break;
                } else {
                    System.out.println();
                    System.out.println("Opção inválida. Digite corretamente, por favor!!");
                    break;
                }
            }
            catch (OpcaoInvalidaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    public static void validarOpcao(int opcao) throws OpcaoInvalidaException {
        if (opcao < 1 || opcao > 5) {
            throw new OpcaoInvalidaException("Opção inválida! Escolha entre 1 e 5.");
        }
    }

    public static int validarEntrada(Scanner sc, String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite apenas números inteiros.");
                sc.nextLine();
            }
        }
    }
}
