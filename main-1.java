package app;

import java.util.Scanner;
import model.Trabalho;
import model.FilaImpressao;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FilaImpressao fila = new FilaImpressao();
        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n1 - Adicionar trabalho");
            System.out.println("2 - Imprimir proximo");
            System.out.println("3 - Exibir fila");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("ID do aluno: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Nome do arquivo: ");
                String nome = sc.nextLine();

                System.out.print("Numero de paginas: ");
                int paginas = sc.nextInt();

                Trabalho t = new Trabalho(id, nome, paginas);
                fila.adicionarTrabalho(t);

                System.out.println("Trabalho adicionado.");
            }

            else if (opcao == 2) {
                if (fila.estaVazia()) {
                    System.out.println("Nao ha trabalhos na fila.");
                } else {
                    Trabalho t = fila.imprimirProximo();
                    System.out.println("Imprimindo: " + t);
                }
            }

            else if (opcao == 3) {
                fila.exibirFila();
            }

            else if (opcao == 4) {
                System.out.println("Encerrando...");
            }

            else {
                System.out.println("Opcao invalida.");
            }
        }

        sc.close();
    }
}