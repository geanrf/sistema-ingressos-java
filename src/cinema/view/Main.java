package cinema.view;

import cinema.controller.IngressoController;
import cinema.model.Ingresso;

import java.util.Scanner;


// ENTRADA OU SAÍDA DE DADOS
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        IngressoController controller = new IngressoController();

        System.out.println("===== SISTEMA DE INGRESSOS =====");

        System.out.println("Digite o nome do filme:");
        String nomeFilme = scanner.nextLine();

        float valorBase;

        do {
            System.out.println("Digite o valor base do ingresso:");
            valorBase = scanner.nextFloat();

            if (valorBase <= 0) {
                System.out.println("O valor deve ser maior que zero.");
            }

        } while (valorBase <= 0);

        int opcaoDublado;

        do {
            System.out.println("Filme é dublado?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");

            opcaoDublado = scanner.nextInt();

            if (opcaoDublado != 1 && opcaoDublado != 2) {
                System.out.println("Opção inválida. Escolha 1 ou 2.");
            }

        } while (opcaoDublado != 1 && opcaoDublado != 2);

        boolean dublado = opcaoDublado == 1;

        int opcaoLegendado;

        do {
            System.out.println("Filme é legendado?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");

            opcaoLegendado = scanner.nextInt();

            if (opcaoLegendado != 1 && opcaoLegendado != 2) {
                System.out.println("Opção inválida. Escolha 1 ou 2.");
            }

        } while (opcaoLegendado != 1 && opcaoLegendado != 2);

        boolean legendado = opcaoLegendado == 1;

        int tipo;

        do {
            System.out.println("Escolha o tipo de ingresso:");
            System.out.println("1 - Inteira");
            System.out.println("2 - Meia");
            System.out.println("3 - Família");

            tipo = scanner.nextInt();

            if (tipo < 1 || tipo > 3) {
                System.out.println("Opção inválida. Escolha 1, 2 ou 3.");
            }

        } while (tipo < 1 || tipo > 3);

        int qtdPessoas = 0;

        if (tipo == 3) {
            do {
                System.out.println("Digite a quantidade de pessoas:");
                qtdPessoas = scanner.nextInt();

                if (qtdPessoas < 1) {
                    System.out.println("A quantidade deve ser pelo menos 1.");
                }

            } while (qtdPessoas < 1);
        }

        Ingresso ingresso = controller.criarIngresso(tipo, valorBase, nomeFilme, dublado, legendado, qtdPessoas);

        if (ingresso == null) {
            System.out.println("Opção inválida.");
        } else {
            float valorFinal = controller.calcularValor(ingresso);
            System.out.println("Valor final do ingresso: " + valorFinal);
        }

        scanner.close();
    }

}

