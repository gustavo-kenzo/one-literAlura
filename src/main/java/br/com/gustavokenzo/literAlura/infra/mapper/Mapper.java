package br.com.gustavokenzo.literAlura.infra.mapper;

public interface Mapper<D, T> {
    T toDomain(D dto);
}
