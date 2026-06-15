package ui;

import model.Categoria;
import model.Evento;
import model.Participante;
import service.GerenciadorEventos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
            System.out.println("\nDigite uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: {
                    System.out.println("Digite seu Nome: ");
                    String nome = scanner.nextLine();
                    System.out.println("\nDigite seu Email: ");
                    String email = scanner.nextLine();
                    gerenciador.cadastrarParticipante(nome, email);
                    System.out.println("Participante cadastrado com sucesso!");
                    break;
                }
                case 2: {
                    System.out.println("Cadastrar Evento");
                    System.out.println("\nDigite o Nome do Evento ");
                    String nome = scanner.nextLine();
                    System.out.println("\nDigite a Data do Evento ");
                    System.out.println("\nDigite a Data do Evento (dd/MM/yyyy HH:mm): ");
                    String dataStr = scanner.nextLine();
                    LocalDateTime data = LocalDateTime.parse(dataStr, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
                    System.out.println("\nDigite o local do Evento ");
                    String local = scanner.nextLine();
                    System.out.println("\nDigite a Capacidade do Evento");
                    int capacidade = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("\nDigite a Categoria (TECNOLOGIA, MUSICA, ESPORTE, GASTRONOMIA, NEGOCIOS, ARTE):");
                    String categoriaStr = scanner.nextLine();
                    Categoria categoria = Categoria.valueOf(categoriaStr.toUpperCase());
                    gerenciador.criarEvento(nome, data, local, capacidade, categoria);
                    break;
                }
                case 3: {
                    System.out.println("Inscrever participante no evento");
                    System.out.println("\nDigite Id do Evento: ");
                    String idEvento = scanner.nextLine();
                    System.out.println("\nDigite Id do Participante: ");
                    String idParticipante = scanner.nextLine();
                    gerenciador.inscreverParticipante(idEvento, idParticipante);
                    break;
                }
                case 4: {
                    System.out.println("Cancelar inscrição");
                    System.out.println("\nDigite Id do Evento: ");
                    String idEvento = scanner.nextLine();
                    System.out.println("\nDigite Id do Participante: ");
                    String idParticipante = scanner.nextLine();
                    gerenciador.cancelarInscricao(idEvento, idParticipante);
                    break;
                }
                case 5: {
                    System.out.println("Listar de todos eventos\n");
                    gerenciador.listarTodos();
                    break;
                }
                case 6: {
                    System.out.println("Buscar evento");
                    System.out.println("Digite seu Id \n");
                    String id = scanner.nextLine();
                    Evento evento = gerenciador.buscarEvento(id);
                    System.out.println("\nNome: " + evento.getNome());
                    System.out.println("\nLocal: " + evento.getLocal());
                    System.out.println("\nVaga: " + evento.getVagasDisponiveis());
                    break;
                }
                case 7: {
                    System.out.println("Ver fila");
                    System.out.println("\nDigite o Id");
                    String id = scanner.nextLine();
                    Evento evento = gerenciador.buscarEvento(id);
                    for (Participante participante : evento.getFilaEspera()) {
                        System.out.println("\nNome: " + participante.getNome());
                        System.out.println("\nEmail:" + participante.getEmail());
                    }
                    break;
                }
                case 8: {
                    System.out.println("Sair");
                    System.out.println("Encerrando o sistema... Até logo!");
                    break;
                }
                default: {
                    System.out.println("Opção Invalida");
                    break;
                }
            }

        } while (opcao != 8);

    }
}