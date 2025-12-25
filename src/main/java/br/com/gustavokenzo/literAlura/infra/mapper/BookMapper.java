package br.com.gustavokenzo.literAlura.infra.mapper;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import br.com.gustavokenzo.literAlura.domain.model.Book;
import br.com.gustavokenzo.literAlura.infra.dto.AuthorApiDTO;
import br.com.gustavokenzo.literAlura.infra.dto.BookApiDTO;

import java.util.List;
import java.util.stream.Collectors;

public class BookMapper implements Mapper<BookApiDTO, Book> {

    @Override
    public Book toDomain(BookApiDTO dto) {

        if (dto.authors().isEmpty())
            throw new IllegalArgumentException("No registered authors");
        if (dto.plot().isEmpty())
            throw new IllegalArgumentException("Plot is empty");
        if (dto.downloadCount() == null)
            throw new IllegalArgumentException("No downloads");

        List<Author> authors = dto.authors().stream()
                .map(a -> new Author(a.name(), a.birthYear(), a.deathYear()))
                .collect(Collectors.toList());

        String plot = dto.plot().get(0);

        return new Book(dto.title(), authors, plot, dto.languages(), dto.downloadCount());
    }
}
