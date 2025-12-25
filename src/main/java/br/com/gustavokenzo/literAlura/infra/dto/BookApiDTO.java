package br.com.gustavokenzo.literAlura.infra.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.List;

public record BookApiDTO(Long id,
                         String title,
                         List<AuthorApiDTO> authors,
                         @JsonAlias("summaries")
                         List<String> plot,
                         @JsonAlias("bookshelves")
                         List<String> categories,
                         List<String> languages,
                         @JsonAlias("download_count")
                         Double downloadCount) {
}
