package br.com.gustavokenzo.literAlura.service;

import br.com.gustavokenzo.literAlura.domain.model.Book;
import br.com.gustavokenzo.literAlura.infra.client.GutendexClient;
import br.com.gustavokenzo.literAlura.infra.dto.BookApiDTO;
import br.com.gustavokenzo.literAlura.infra.mapper.AuthorMapper;
import br.com.gustavokenzo.literAlura.infra.mapper.BookMapper;
import br.com.gustavokenzo.literAlura.repository.AuthorRepository;
import br.com.gustavokenzo.literAlura.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class BookService {
    private final GutendexClient client = new GutendexClient();
    private final BookMapper bookMapper = new BookMapper();
    private final AuthorMapper authorMapper= new AuthorMapper();

    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private BookRepository bookRepository;

    public Book searchBook(String bookTitle) throws IOException {
        BookApiDTO bookApiDTO = client.search(bookTitle).results().get(0);
        return bookMapper.toDomain(bookApiDTO);
    }

}
