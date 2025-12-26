package br.com.gustavokenzo.literAlura.domain.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "authors")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    private Integer birthYear;
    private Integer deathYear;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Book> books;

    public Author() {
    }

    public Author(String name, int birthYear, int deathYear) {
        this.name = name;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public int getDeathYear() {
        return deathYear;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        books.stream().forEach(b -> b.setAuthor(this));
        this.books = books;
    }

    @Override
    public String toString() {
        return """
                Autor: %s
                Ano de nascimento: %s
                Ano de falecimento: %s
                Livros: %s
                """.formatted(
                name,
                birthYear == null ? " -- " : birthYear.toString(),
                deathYear == null ? " -- " : deathYear.toString(),
                books.stream().map(Book::getTitle).collect(Collectors.joining(" | "))
        );
    }
}
