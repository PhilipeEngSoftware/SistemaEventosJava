package ui;

import service.GerenciadorEventos;

import java.util.Scanner;

public class Menu {
    public void iniciar() {
        GerenciadorEventos gerenciador = new GerenciadorEventos();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {

            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("\n1- Cadastrar participante");
            System.out.println("\n2- Criar evento");
            System.out.println("\n3- Inscrever participante");
            System.out.println("\n4- Cancelar inscrição");
            System.out.println("\n5- Listar todos eventos");
            System.out.println("\n6- Buscar evento");
            System.out.println("\n7- Ver fila");
            System.out.println("\n8- Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:

                    System.out.println("Cadastrar participante");
                    break;
                case 2:
                    System.out.println("Criar evento");
                    break;
                case 3:
                    System.out.println("Inscrever participante");
                    break;
                case 4:
                    System.out.println("Cancelar inscrição");
                    break;
                case 5:
                    System.out.println("Listar todos eventos");
                    break;
                case 6:
                    System.out.println("Buscar evento");
                    break;
                case 7:
                    System.out.println("Ver fila");
                    break;
                case 8:
                    System.out.println("Sair");
                    break;
                default:
                    System.out.println("Opção Invalida");
                    break;
            }

        } while (opcao != 0);

    }
}