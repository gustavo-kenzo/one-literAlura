package br.com.gustavokenzo.literAlura;

import br.com.gustavokenzo.literAlura.application.Program;
import br.com.gustavokenzo.literAlura.domain.model.Book;
import br.com.gustavokenzo.literAlura.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

    @Autowired
    private BookService service;

	public static void main(String[] args) {
		SpringApplication.run(LiterAluraApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var program = new Program(service);
        program.main();
    }
}
