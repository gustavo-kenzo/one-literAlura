package br.com.gustavokenzo.literAlura.infra.mapper;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import br.com.gustavokenzo.literAlura.domain.model.Book;
import br.com.gustavokenzo.literAlura.infra.dto.BookApiDTO;

public class BookMapper implements Mapper<BookApiDTO, Book> {

    AuthorMapper authorMapper = new AuthorMapper();

    @Override
    public Book toDomain(BookApiDTO dto) {
        if (dto.authors().isEmpty())
            throw new IllegalArgumentException("No registered authors");
        if (dto.plot().isEmpty())
            throw new IllegalArgumentException("Plot is empty");
        if (dto.downloadCount() == null)
            throw new IllegalArgumentException("No downloads");

        Author author = authorMapper.toDomain(dto.authors().get(0));
        String plot = dto.plot().get(0);

        return new Book(dto.id(), dto.title(), author, plot, dto.languages(), dto.downloadCount());
    }
}
