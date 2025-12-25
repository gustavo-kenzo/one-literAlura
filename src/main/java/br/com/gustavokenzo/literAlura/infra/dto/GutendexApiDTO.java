package br.com.gustavokenzo.literAlura.infra.dto;

import java.util.List;

public record GutendexApiDTO(Integer count, List<BookApiDTO> results) {
}
