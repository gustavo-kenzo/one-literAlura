package br.com.gustavokenzo.literAlura.repository;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
