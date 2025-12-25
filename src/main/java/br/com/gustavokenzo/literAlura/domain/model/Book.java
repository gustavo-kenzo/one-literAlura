package br.com.gustavokenzo.literAlura.domain.model;

import java.util.List;

public class Book {
    private String title;
    private List<Author> authors;
    private String plot;
    private List<String> languages;
    private Integer downloadCount;

    public Book() {
    }

    public Book(String title, List<Author> authors, String plot, List<String> languages, int downloadCount) {
        this.title = title;
        this.authors = authors;
        this.plot = plot;
        this.languages = languages;
        this.downloadCount = downloadCount;
    }





    public String getTitle() {
        return title;
    }

    public List<Author> getAuthors() {
        return authors;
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
                ", authors=" + authors +
                ", plot='" + plot + '\'' +
                ", languages=" + languages +
                ", downloadCount=" + downloadCount +
                '}';
    }
}
