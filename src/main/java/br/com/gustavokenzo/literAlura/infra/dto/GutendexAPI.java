package br.com.gustavokenzo.literAlura.infra.dto;

import java.util.List;

public record GutendexAPI(Integer count, List<BookApiDTO> results) {
}
