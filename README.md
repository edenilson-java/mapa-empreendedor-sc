# Mapa Empreendedor SC

## Descrição

O **Mapa Empreendedor SC** é uma plataforma web para cadastro, consulta, visualização e exploração de empreendimentos localizados no estado de Santa Catarina.

A aplicação permite gerenciar informações de empresas e iniciativas empreendedoras catarinenses, oferecendo visualização em mapa interativo, dashboard com estatísticas, busca textual, filtros avançados e exportação de dados em CSV.

Projeto desenvolvido no contexto da trilha IA para DEVs — SCTEC / SENAI LAB365, com foco em uma aplicação web moderna construída com Java 21, Spring Boot 3 e boas práticas de arquitetura e desenvolvimento.

---

## Estrutura do Projeto

```
src/main/java/sc/senai/mapaempreendedor/
├── MapaEmpreendedorApplication.java       # Classe principal Spring Boot
└── domain/
    ├── model/
    │   ├── Empreendimento.java            # Entidade JPA principal
    │   ├── Segmento.java                  # Enum de segmentos econômicos
    │   └── Status.java                    # Enum de status (ATIVO/INATIVO)
    └── repository/
        └── EmpreendimentoRepository.java  # Repository com queries customizadas
```

A camada de domínio foi implementada com os seguintes componentes:

- **`Empreendimento.java`** — Entidade JPA principal que representa um empreendimento catarinense, contendo campos como nome, responsável, município, segmento, contato, status, latitude e longitude.
- **`Segmento.java`** — Enum que define os segmentos econômicos disponíveis (TECNOLOGIA, ALIMENTACAO, SERVICOS, entre outros).
- **`Status.java`** — Enum que define os estados possíveis de um empreendimento (ATIVO, INATIVO).
- **`EmpreendimentoRepository.java`** — Interface Spring Data JPA que fornece operações de persistência e consultas customizadas para a entidade Empreendimento.

---

## Autor

**Edenilson Alves Gonçalves**

Projeto desenvolvido para o desafio prático de software conforme Edital SCTEC / SENAI LAB365 — Trilha IA para DEVs.
