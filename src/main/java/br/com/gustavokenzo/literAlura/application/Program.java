package br.com.gustavokenzo.literAlura.application;

import java.util.Scanner;

public class Program {
    private final Scanner sc = new Scanner(System.in);

    public void main() {
        while (true) {
            System.out.println("-------------------------");
            System.out.println("1 - buscar livro pelo nome");
            System.out.println("2 - listar livros registrados");
            System.out.println("3 - listar autores registrados");
            System.out.println("4 - listar autores vivos em dado ano");
            System.out.println("5 - listar livros em determinado idioma");
            System.out.println("0 - SAIR");

            System.out.print("\nEscolha uma opção: ");
            try {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> searchBooksByTitle();
                    case 2 -> getBooksRegistered();
                    case 3 -> getAuthorsRegistered();
                    case 4 -> getAliveAuthorsByYear();
                    case 5 -> getBooksByLanguage();
                    default -> System.out.println("Opção inválida!");
                    case 0 -> {
                        System.out.println("Saindo...");
                        sc.close();
                        return;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + "\n");
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage() + "\n");
            } catch (RuntimeException e) {
                System.out.println("Erro inesperado: " + e.getMessage() + "\n");
            }

        }
    }

    private void searchBooksByTitle() {
    }

    private void getBooksRegistered() {
    }

    private void getAuthorsRegistered() {
    }

    private void getAliveAuthorsByYear() {
    }

    private void getBooksByLanguage() {
    }
}
