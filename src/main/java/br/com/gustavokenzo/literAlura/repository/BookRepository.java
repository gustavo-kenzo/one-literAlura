package br.com.gustavokenzo.literAlura.repository;

import br.com.gustavokenzo.literAlura.domain.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
