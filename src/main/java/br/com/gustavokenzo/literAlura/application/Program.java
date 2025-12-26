package br.com.gustavokenzo.literAlura.application;

import br.com.gustavokenzo.literAlura.domain.model.Book;
import br.com.gustavokenzo.literAlura.service.BookService;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Program {

    private final Scanner sc = new Scanner(System.in);
    private BookService service;

    public Program(BookService service) {
        this.service = service;
    }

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
                sc.nextLine();

                switch (choice) {
                    case 1 -> searchBookByTitle();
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
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida!\n");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + "\n");
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage() + "\n");
            } catch (IOException e) {
                System.out.println(e.getMessage() + "\n");
            } catch (RuntimeException e) {
                System.out.println("Erro inesperado: " + e.getMessage() + "\n");
            }
        }
    }

    private void searchBookByTitle() throws IOException {
        System.out.print("Insira o nome do livro que você deseja procurar: ");
        String bookName = sc.nextLine();
        System.out.println(service.searchBookByTitle(bookName));
    }

    private void getBooksRegistered() {
        service.getBooksRegistered().forEach(System.out::println);
    }

    private void getAuthorsRegistered() {
        service.getAuthorsRegistered().forEach(System.out::println);
    }

    private void getAliveAuthorsByYear() {
        System.out.print("Insira o ano que deseja pesquisar: ");
        int year = sc.nextInt();
        sc.nextLine();
        service.getAliveAuthorsByYear(year).forEach(System.out::println);
    }

    private void getBooksByLanguage() {
        System.out.println("Insira o idioma para realizar a busca: ");
        System.out.println("""
                EXEMPLOS:
                en - inglês
                es - espanhol
                pt - português
                fr - francês
                """);
        String language = sc.nextLine();
        List<Book> books = service.getBooksByLanguage(language);
        if (books.isEmpty())
            System.out.println("Não existem livros nesse idioma no banco de dados");
        books.forEach(System.out::println);
    }
}
