package br.com.gustavokenzo.literAlura.repository;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByName(String name);

    @Query("SELECT DISTINCT a FROM Author a LEFT JOIN FETCH a.books")
    List<Author> findAuthorsWithBooks();

    @Query("SELECT DISTINCT a FROM Author a LEFT JOIN FETCH a.books WHERE :year BETWEEN a.birthYear AND a.deathYear")
    List<Author> findAuthorsByYear(Integer year);
}
