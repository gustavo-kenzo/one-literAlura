package br.com.gustavokenzo.literAlura.domain.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "books")
public class Book {
    @Id
    private Long id;
    @Column(nullable = false)
    private String title;
    private String plot;
    @Column(nullable = false)
    private List<String> languages;
    private Integer downloadCount;

    @ManyToOne
    private Author author;

    public Book() {
    }

    public Book(Long id, String title, Author author, String plot, List<String> languages, int downloadCount) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.plot = plot;
        this.languages = languages;
        this.downloadCount = downloadCount;
    }


    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public String getPlot() {
        return plot;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public int getDownloadCount() {
        return downloadCount;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", authors=" + author +
                ", plot='" + plot + '\'' +
                ", languages=" + languages +
                ", downloadCount=" + downloadCount +
                '}';
    }
}
