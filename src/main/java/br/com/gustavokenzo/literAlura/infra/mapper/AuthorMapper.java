package br.com.gustavokenzo.literAlura.infra.mapper;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import br.com.gustavokenzo.literAlura.infra.dto.AuthorApiDTO;

public class AuthorMapper implements Mapper<AuthorApiDTO, Author> {

    @Override
    public Author toDomain(AuthorApiDTO dto) {
        return new Author(dto.name(), dto.birthYear(), dto.deathYear());
    }
}
