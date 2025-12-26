package br.com.gustavokenzo.literAlura.repository;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.expression.spel.ast.OpAnd;

import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByName(String name);
}
