package br.com.gustavokenzo.literAlura.service;

import br.com.gustavokenzo.literAlura.domain.model.Author;
import br.com.gustavokenzo.literAlura.domain.model.Book;
import br.com.gustavokenzo.literAlura.infra.client.GutendexClient;
import br.com.gustavokenzo.literAlura.infra.dto.BookApiDTO;
import br.com.gustavokenzo.literAlura.infra.dto.GutendexApiDTO;
import br.com.gustavokenzo.literAlura.infra.mapper.BookMapper;
import br.com.gustavokenzo.literAlura.repository.AuthorRepository;
import br.com.gustavokenzo.literAlura.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class BookService {
    private final GutendexClient client = new GutendexClient();
    private final BookMapper bookMapper = new BookMapper();

    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private BookRepository bookRepository;

    public Book searchBookByTitle(String bookTitle) throws IOException {
        GutendexApiDTO gutendex = client.search(bookTitle);
        BookApiDTO bookApiDTO = gutendex.results().get(0);

        Book book = bookMapper.toDomain(bookApiDTO);
        Author author = book.getAuthor();

        Author authorPersisted = authorRepository.findByName(author.getName()).orElseGet(() -> authorRepository.save(author));

        book.setAuthor(authorPersisted);
        bookRepository.save(book);
        return book;
    }

    public List<Book> getBooksRegistered() {
        return bookRepository.findAll();
    }

    public List<Author> getAuthorsRegistered() {
        return authorRepository.findAuthorsWithBooks();
    }

    public List<Author> getAliveAuthorsByYear(Integer year) {
        return authorRepository.findAuthorsByYear(year);
    }

    public List<Book> getBooksByLanguage(String language) {
        return bookRepository.findBooksByLanguage(language);
    }
}
