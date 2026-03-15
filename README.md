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
| Spring Web | 3.4.3 | API REST |
| Spring Data JPA | 3.4.3 | Persistência de dados |
| Spring Validation | 3.4.3 | Validação de entrada |
| Hibernate | 6.6.x | ORM |
| H2 Database | 2.x | Banco de dados em memória |
| SpringDoc OpenAPI | 2.8.4 | Documentação Swagger |
| HTML5 + CSS3 + JS | — | Frontend SPA-like |
| Maven | 3.9+ | Build e gerenciamento de dependências |

---

## Estrutura do Projeto

```
src/main/java/sc/senai/mapaempreendedor/
├── MapaEmpreendedorApplication.java       # Classe principal Spring Boot
├── config/
│   ├── OpenApiConfig.java                 # Configuração Swagger/OpenAPI
│   └── WebConfig.java                     # Configuração CORS
├── domain/
│   ├── model/
│   │   ├── Empreendimento.java            # Entidade JPA principal
│   │   ├── Segmento.java                  # Enum de segmentos econômicos
│   │   └── Status.java                    # Enum de status (ATIVO/INATIVO)
│   └── repository/
│       └── EmpreendimentoRepository.java  # Repository com queries customizadas
├── service/
│   ├── EmpreendimentoService.java         # Lógica de negócio
│   └── dto/
│       ├── EmpreendimentoRequestDTO.java  # DTO de entrada com validações
│       ├── EmpreendimentoResponseDTO.java # DTO de saída
│       └── EstatisticasDTO.java           # DTO de estatísticas
├── controller/
│   └── EmpreendimentoController.java      # REST Controller com Swagger
└── exception/
    ├── GlobalExceptionHandler.java        # Handler centralizado de exceções
    ├── ResourceNotFoundException.java     # Exceção 404
    ├── DuplicateResourceException.java    # Exceção 409
    └── ErrorResponse.java                # Modelo padronizado de erro

src/main/resources/static/
├── index.html                             # Página principal SPA-like
├── css/style.css                          # Design system completo
└── js/
    ├── app.js                             # Roteamento e inicialização
    ├── api.js                             # Cliente HTTP para a API
    ├── utils.js                           # Utilitários (formatação, validação)
    └── components/
        ├── list.js                        # Listagem com paginação e filtros
        ├── form.js                        # Formulário com validação visual
        ├── detail.js                      # Visualização detalhada
        └── notification.js                # Sistema de toasts
```

---

## Camada de Serviço

A classe **`EmpreendimentoService.java`** implementa toda a lógica de negócio da aplicação, incluindo:

- **CRUD completo** — criação, leitura, atualização e exclusão de empreendimentos.
- **Busca com filtros combinados** — pesquisa textual por nome do empreendimento e responsável, filtros por município, segmento e status.
- **Paginação e ordenação** — suporte a consultas paginadas via Spring Data.
- **Validação de duplicidade** — verificação de unicidade por nome + responsável + município antes de cadastrar ou atualizar.
- **Estatísticas** — dados agregados via `EstatisticasDTO`.

---

## Endpoints da API

| Método | Endpoint | Descrição | Status |
|---|---|---|---|
| `POST` | `/api/empreendimentos` | Cadastrar empreendimento | 201 |
| `GET` | `/api/empreendimentos` | Listar (paginado + filtros) | 200 |
| `GET` | `/api/empreendimentos/{id}` | Buscar por ID | 200/404 |
| `PUT` | `/api/empreendimentos/{id}` | Atualizar empreendimento | 200/404/400 |
| `DELETE` | `/api/empreendimentos/{id}` | Excluir empreendimento | 204/404 |
| `GET` | `/api/empreendimentos/estatisticas` | Estatísticas | 200 |

### Filtros e Paginação

```
GET /api/empreendimentos?termo=tech&municipio=Florianópolis&segmento=TECNOLOGIA&status=ATIVO&page=0&size=10&sort=nomeEmpreendimento,asc
```

### Exemplo de Payload — Cadastro (POST)

```json
{
  "nomeEmpreendimento": "Tech Solutions SC",
  "nomeEmpreendedorResponsavel": "João Silva",
  "municipio": "Florianópolis",
  "segmento": "TECNOLOGIA",
  "contato": "joao@techsolutions.com.br",
  "status": "ATIVO",
  "latitude": -27.5954,
  "longitude": -48.5480
}
```

---

## Interface Web

A interface web foi implementada como uma aplicação SPA-like (Single Page Application) servida diretamente pelo Spring Boot, sem necessidade de frameworks JavaScript externos.

- **`index.html`** — Página principal que serve como ponto de entrada da aplicação.
- **`css/style.css`** — Design system completo com variáveis CSS, layout responsivo e identidade visual coerente.
- **`js/app.js`** — Roteamento por hash e inicialização da aplicação.
- **`js/api.js`** — Cliente HTTP para comunicação com a API REST.
- **`js/utils.js`** — Utilitários de formatação e validação.
- **`js/components/list.js`** — Componente de listagem com paginação, busca textual e filtros.
- **`js/components/form.js`** — Formulário de cadastro e edição com validação visual.
- **`js/components/detail.js`** — Visualização detalhada de um empreendimento.
- **`js/components/notification.js`** — Sistema de notificações toast para feedback visual de operações.

---

## Funcionalidades

- **CRUD completo** de empreendimentos com validação robusta
- **Busca textual** por nome do empreendimento e responsável (parcial, case-insensitive)
- **Filtros combinados** por município, segmento e status
- **Paginação e ordenação** na listagem
- **Validação de duplicidade** (nome + responsável + município) com retorno 409
- **Tratamento centralizado de exceções** com respostas JSON padronizadas
- **Exportação CSV** da listagem de empreendimentos
- **Swagger UI** com documentação completa da API
- **Interface responsiva** com identidade visual coerente com a proposta do projeto
- **Notificações toast** para feedback visual de operações

---

## Pré-requisitos

- **Java 21+** (JDK — ex.: Amazon Corretto 21, OpenJDK 21)
- **Maven 3.9+**
- Navegador moderno (Chrome, Firefox, Edge)

---

## Como Executar

```bash
# 1. Clonar o repositório
git clone https://github.com/edenilson-java/mapa-empreendedor-sc.git
cd mapa-empreendedor-sc

# 2. Compilar e instalar
mvn clean install

# 3. Iniciar a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

---

## Acessando a Aplicação

| Recurso | URL |
|---|---|
| **Interface Web** | [http://localhost:8080](http://localhost:8080) |
| **Swagger UI** | [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) |
| **H2 Console** | [http://localhost:8080/h2-console](http://localhost:8080/h2-console) |
| **API Base** | [http://localhost:8080/api/empreendimentos](http://localhost:8080/api/empreendimentos) |

> **H2 Console:** JDBC URL: `jdbc:h2:mem:mapaempreendedor`, User: `sa`, Password: (vazio)

---

## Autor

**Edenilson Alves Gonçalves**

Projeto desenvolvido para o desafio prático de software conforme Edital SCTEC / SENAI LAB365 — Trilha IA para DEVs.
