# Mapa Empreendedor SC

## Descrição

O **Mapa Empreendedor SC** é uma plataforma web para cadastro, consulta, visualização e exploração de empreendimentos localizados no estado de Santa Catarina.

A aplicação permite gerenciar informações de empresas e iniciativas empreendedoras catarinenses, oferecendo visualização em mapa interativo, dashboard com estatísticas, busca textual, filtros avançados e exportação de dados em CSV.

Projeto desenvolvido no contexto da trilha IA para DEVs — SCTEC / SENAI LAB365, com foco em uma aplicação web moderna construída com Java 21, Spring Boot 3 e boas práticas de arquitetura e desenvolvimento.

---

## Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 21 | Linguagem principal |
| Spring Boot | 3.4.3 | Framework backend |
| Spring Data JPA | 3.4.3 | Persistência de dados |
| Spring Validation | 3.4.3 | Validação de entrada |
| Hibernate | 6.6.x | ORM |
| H2 Database | 2.x | Banco de dados em memória |
| Maven | 3.9+ | Build e gerenciamento de dependências |

---

## Estrutura do Projeto

```
src/main/java/sc/senai/mapaempreendedor/
├── MapaEmpreendedorApplication.java       # Classe principal Spring Boot
├── domain/
│   ├── model/
│   │   ├── Empreendimento.java            # Entidade JPA principal
│   │   ├── Segmento.java                  # Enum de segmentos econômicos
│   │   └── Status.java                    # Enum de status (ATIVO/INATIVO)
│   └── repository/
│       └── EmpreendimentoRepository.java  # Repository com queries customizadas
├── service/
│   └── dto/
│       ├── EmpreendimentoRequestDTO.java  # DTO de entrada com validações
│       └── EmpreendimentoResponseDTO.java # DTO de saída
└── exception/
    ├── GlobalExceptionHandler.java        # Handler centralizado de exceções
    ├── ResourceNotFoundException.java     # Exceção 404
    ├── DuplicateResourceException.java    # Exceção 409
    └── ErrorResponse.java                # Modelo padronizado de erro
```

Os DTOs (Data Transfer Objects) foram criados para separar a representação de entrada e saída:

- **`EmpreendimentoRequestDTO.java`** — DTO de entrada com validações via Bean Validation.
- **`EmpreendimentoResponseDTO.java`** — DTO de saída para respostas da API.

O tratamento de exceções foi centralizado com as seguintes classes:

- **`GlobalExceptionHandler.java`** — Handler centralizado de exceções com `@RestControllerAdvice`.
- **`ResourceNotFoundException.java`** — Exceção para recursos não encontrados (HTTP 404).
- **`DuplicateResourceException.java`** — Exceção para recursos duplicados (HTTP 409).
- **`ErrorResponse.java`** — Modelo padronizado de resposta de erro.

---

## Autor

**Edenilson Alves Gonçalves**

Projeto desenvolvido para o desafio prático de software conforme Edital SCTEC / SENAI LAB365 — Trilha IA para DEVs.
