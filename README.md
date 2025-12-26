# 📚 LiterAlura

Aplicação Java desenvolvida com **Spring Boot** para consumo de API externa e persistência de dados em banco relacional, com foco em boas práticas de arquitetura, organização em camadas e uso do **Spring Data JPA**.

O projeto consome dados da **API Gutendex** (Project Gutenberg) e permite consultas posteriores exclusivamente via banco de dados **PostgreSQL**, através de uma aplicação **console interativa**.

---

## 🚀 Tecnologias utilizadas

- Java  
- Spring Boot  
- Spring Data JPA  
- PostgreSQL  
- Maven  
- API Gutendex  

---

## 🎯 Objetivo do projeto

O objetivo do LiterAlura é praticar:

- Consumo de API REST externa  
- Mapeamento de entidades com JPA/Hibernate  
- Persistência de dados em banco relacional  
- Organização de código em camadas bem definidas  
- Separação entre regras de negócio, infraestrutura e domínio  

A API externa é utilizada **apenas no momento da busca do livro**.  
Todas as demais operações são realizadas diretamente no banco de dados.

---

## 🖥️ Funcionalidades (menu interativo)

A aplicação é executada no **console** e oferece as seguintes opções:

1. **Buscar livro pelo título**
   - Consulta a API Gutendex
   - Extrai título, autor, idioma e número de downloads
   - Persiste os dados no banco de dados

2. **Listar livros registrados**
   - Lista todos os livros salvos no banco

3. **Listar autores**
   - Exibe autores cadastrados
   - Mostra nome, ano de nascimento, ano de falecimento e livros associados

4. **Listar autores vivos em determinado ano**
   - Filtra autores que estavam vivos no ano informado

5. **Listar livros por idioma**
   - Permite busca por:
     - PT (Português)
     - EN (Inglês)
     - ES (Espanhol)
     - FR (Francês)
   - Caso não existam livros no idioma informado, retorna uma mensagem adequada

---


## 🗂️ Estrutura do projeto

```text
src/main/java/br/com/gustavokenzo/literAlura
├── application
│   └── Program.java
│
├── domain.model
│   ├── Author.java
│   └── Book.java
│
├── infra
│   ├── client
│   │   └── GutendexClient.java
│   │
│   ├── dto
│   │   ├── AuthorApiDTO.java
│   │   ├── BookApiDTO.java
│   │   └── GutendexApiDTO.java
│   │
│   ├── http
│   │   └── HttpClientAdapter.java
│   │
│   ├── mapper
│   │   ├── AuthorMapper.java
│   │   ├── BookMapper.java
│   │   └── Mapper.java
│   │
│   ├── repository
│   │   ├── AuthorRepository.java
│   │   └── BookRepository.java
│   │
│   └── service
│       └── BookService.java
│
└── LiterAluraApplication.java

```

## 🧠 Autor

Projeto desenvolvido por **Gustavo Kenzo** como challenge da Alura, com foco no aprendizado prático de **Java**, **Spring Boot** e **persistência de dados em banco relacional**, aplicando boas práticas de arquitetura, organização em camadas e consumo de APIs REST.
