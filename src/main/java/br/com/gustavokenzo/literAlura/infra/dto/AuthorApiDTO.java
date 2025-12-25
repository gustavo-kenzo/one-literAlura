package br.com.gustavokenzo.literAlura.infra.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public record AuthorApiDTO (String name,
                            @JsonAlias("birth_year")
                            Integer birthYear,
                            @JsonAlias("death_year")
                            Integer deathYear){
}
