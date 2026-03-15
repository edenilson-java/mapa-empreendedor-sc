# Mapa Empreendedor SC

## Descrição

O **Mapa Empreendedor SC** é uma plataforma web para cadastro, consulta,
visualização e exploração de empreendimentos localizados no estado de
Santa Catarina.

A aplicação permite gerenciar informações de empresas e iniciativas
empreendedoras catarinenses, oferecendo visualização em mapa interativo,
dashboard com estatísticas, busca textual, filtros avançados e exportação
de dados em CSV.

Projeto desenvolvido no contexto da trilha IA para DEVs — SCTEC / SENAI
LAB365, com foco em uma aplicação web moderna construída com Java 21,
Spring Boot 3 e boas práticas de arquitetura e desenvolvimento.

---

## Tecnologias Utilizadas

O projeto utiliza as seguintes tecnologias e práticas:
- **Java 21**: Linguagem de programação principal.
- **Spring Boot**: Framework base para a aplicação.
- **JPA / Hibernate**: Para mapeamento objeto-relacional e persistência de dados.
- **DTOs (Data Transfer Objects)**: Utilizados para transferir dados entre as camadas da aplicação, separando a representação da API da entidade de domínio.
- **Tratamento de Exceções**: Implementação de um `GlobalExceptionHandler` com `@RestControllerAdvice` para capturar e padronizar as respostas de erro da API (ex: `ResourceNotFoundException`, `DuplicateResourceException`).

---

## Estrutura do Projeto

A estrutura do domínio da aplicação foi definida com os seguintes componentes:

- **Entidade `Empreendimento`**: Representa a entidade principal do sistema, mapeada para o banco de dados com JPA. Contém informações como nome, responsável, município, contato, coordenadas geográficas (latitude e longitude) e datas de auditoria (cadastro e atualização).
- **Enums `Segmento` e `Status`**: Definem os domínios de valores restritos para a atuação do empreendimento (Tecnologia, Comércio, Indústria, Serviços, Agronegócio) e seu status operacional (Ativo, Inativo).
- **Repository `EmpreendimentoRepository`**: Interface Spring Data JPA que fornece métodos padrão de persistência e queries customizadas para busca textual, filtros combinados, verificação de duplicidade e geração de estatísticas.

---

## Camada de Serviço

A lógica de negócio da aplicação está centralizada na camada de serviço:

- **Regras de Negócio**: O `EmpreendimentoService` é responsável por orquestrar as operações de CRUD, garantindo a integridade dos dados antes da persistência. Ele realiza a conversão entre DTOs e entidades, além de aplicar regras específicas, como a verificação de duplicidade (mesmo nome, responsável e município).
- **Service**: A classe `EmpreendimentoService` encapsula a lógica de negócio, isolando o repositório dos controladores e facilitando a manutenção e testes.
- **`EstatisticasDTO`**: Um DTO específico foi criado para agregar e retornar dados estatísticos do sistema, como o total de empreendimentos, contagem por status, por segmento e o ranking dos municípios com mais registros.

---

## Endpoints da API

A aplicação expõe uma API RESTful completa para o gerenciamento de empreendimentos, documentada com OpenAPI/Swagger. A configuração de CORS (`WebConfig`) permite o acesso a partir da interface web.

| Método | Endpoint | Descrição | Status de Sucesso |
|---|---|---|---|
| `POST` | `/api/empreendimentos` | Cadastra um novo empreendimento | 201 Created |
| `GET` | `/api/empreendimentos` | Lista empreendimentos com suporte a paginação e filtros (termo, município, segmento, status) | 200 OK |
| `GET` | `/api/empreendimentos/{id}` | Busca os detalhes de um empreendimento específico pelo seu ID | 200 OK |
| `PUT` | `/api/empreendimentos/{id}` | Atualiza os dados de um empreendimento existente | 200 OK |
| `DELETE` | `/api/empreendimentos/{id}` | Exclui um empreendimento do sistema | 204 No Content |
| `GET` | `/api/empreendimentos/estatisticas` | Retorna estatísticas gerais dos empreendimentos cadastrados | 200 OK |

---

## Autor

**Edenilson Alves Gonçalves**

Projeto desenvolvido para o desafio prático de software conforme
Edital SCTEC / SENAI LAB365 — Trilha IA para DEVs.
