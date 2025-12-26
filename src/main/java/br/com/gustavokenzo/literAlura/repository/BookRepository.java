package br.com.gustavokenzo.literAlura.repository;

import br.com.gustavokenzo.literAlura.domain.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    @Query("SELECT DISTINCT b FROM Book b JOIN FETCH b.languages WHERE :language MEMBER OF b.languages")
    List<Book> findBooksByLanguage(String language);
}
