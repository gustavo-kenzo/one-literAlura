package br.com.gustavokenzo.literAlura.infra.mapper;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import br.com.gustavokenzo.literAlura.infra.dto.AuthorApiDTO;

import java.util.ArrayList;
import java.util.List;

public class AuthorMapper implements Mapper<List<AuthorApiDTO>, List<Author>> {

    @Override
    public List<Author> toDomain(List<AuthorApiDTO> dto) {
        var list = new ArrayList<Author>();
        for (AuthorApiDTO authorApiDTO : dto) {
            list.add(new Author(authorApiDTO.name(),authorApiDTO.birthYear(),authorApiDTO.deathYear()));
        }
        return list;
    }
}
