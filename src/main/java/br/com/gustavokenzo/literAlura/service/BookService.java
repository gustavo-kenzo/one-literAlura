package br.com.gustavokenzo.literAlura.service;

import br.com.gustavokenzo.literAlura.domain.model.Book;
import br.com.gustavokenzo.literAlura.infra.client.GutendexClient;
import br.com.gustavokenzo.literAlura.infra.dto.BookApiDTO;
import br.com.gustavokenzo.literAlura.infra.mapper.AuthorMapper;
import br.com.gustavokenzo.literAlura.infra.mapper.BookMapper;

import java.io.IOException;

public class BookService {
    GutendexClient client = new GutendexClient();
    BookMapper bookMapper = new BookMapper();
    AuthorMapper authorMapper = new AuthorMapper();

    public Book searchBook(String bookTitle) throws IOException {
        BookApiDTO bookApiDTO = client.search(bookTitle).results().get(0);
        return bookMapper.toDomain(bookApiDTO);
    }
}
