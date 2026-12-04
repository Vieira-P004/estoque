package app;

import java.util.Scanner;
import entidades.Produto;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Produto novoProduto = null;

        System.out.println("======================");
        System.out.println("Cadastre um Produto");
        System.out.println("======================");
        int op = 1;

        do {
            System.out.println("1 - Adicionar Produto no estoque");
            System.out.println("2 - Exibir dados");
            System.out.println("0 - Finalizar sistema");
            op = input.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Código do produto: ");
                    int codigo = input.nextInt();
                    System.out.println("Nome do produto: ");
                    String nome = input.next();
                    System.out.println("Preço: ");
                    double preco = input.nextDouble();
                    System.out.println("Quantidade no estoque: ");
                    int quantEstoque = input.nextInt();

                    novoProduto = new Produto(codigo, nome, preco, quantEstoque);
                    break;

                case 2:
                     novoProduto.exibirDados();
                    break;
            }
        } while (op != 0);

    }
}
