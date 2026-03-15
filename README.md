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
| Leaflet.js | 1.9.4 | Mapa interativo |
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
│   ├── dto/
│   │   ├── EmpreendimentoRequestDTO.java  # DTO de entrada com validações
│   │   ├── EmpreendimentoResponseDTO.java # DTO de saída
│   │   └── EstatisticasDTO.java           # DTO de estatísticas
│   └── validation/
│       ├── MunicipioSantaCatarina.java    # Anotação customizada de validação
│       └── MunicipioSantaCatarinaValidator.java # Validador de municípios de SC
├── controller/
│   └── EmpreendimentoController.java      # REST Controller com Swagger
├── exception/
│   ├── GlobalExceptionHandler.java        # Handler centralizado de exceções
│   ├── ResourceNotFoundException.java     # Exceção 404
│   ├── DuplicateResourceException.java    # Exceção 409
│   └── ErrorResponse.java                # Modelo padronizado de erro
└── seed/
    └── DataSeeder.java                    # Seed com 15 empreendimentos de SC

src/main/resources/
├── application.properties
├── municipios-sc.txt                      # Lista oficial dos 295 municípios de SC
└── static/
    ├── index.html                         # Página principal SPA-like
    ├── css/style.css                      # Design system completo
    └── js/
        ├── app.js                         # Roteamento e inicialização
        ├── api.js                         # Cliente HTTP para a API
        ├── utils.js                       # Utilitários (formatação, validação)
        └── components/
            ├── list.js                    # Listagem com paginação e filtros
            ├── form.js                    # Formulário com validação visual
            ├── detail.js                  # Visualização detalhada
            ├── map.js                     # Mapa interativo Leaflet
            ├── dashboard.js               # Dashboard com estatísticas
            └── notification.js            # Sistema de toasts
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

## Validação de Municípios

Validação customizada com Bean Validation para garantir que apenas municípios válidos de Santa Catarina sejam aceitos:

- **`municipios-sc.txt`** — Lista oficial dos 295 municípios catarinenses.
- **`MunicipioSantaCatarina.java`** — Anotação customizada de validação.
- **`MunicipioSantaCatarinaValidator.java`** — Validador com comparação case-insensitive e normalização de acentos.

O **`DataSeeder.java`** popula o banco automaticamente com 15 empreendimentos fictícios de municípios reais de SC.

---

## Mapa Interativo

O componente **`map.js`** implementa um mapa interativo utilizando a biblioteca **Leaflet.js** (via CDN), permitindo a visualização geográfica dos empreendimentos cadastrados no estado de Santa Catarina.

- **Marcadores coloridos por segmento** — cada segmento econômico possui uma cor distinta para fácil identificação visual.
- **Popups informativos** — ao clicar em um marcador, são exibidas informações resumidas do empreendimento.
- **Centralização automática** — o mapa é centralizado na região de Santa Catarina com zoom adequado.
- **Integração com a API** — os dados dos empreendimentos são carregados dinamicamente da API REST.

---

## Dashboard

O componente **`dashboard.js`** implementa um painel de estatísticas que consome o endpoint `/api/empreendimentos/estatisticas` e apresenta dados agregados de forma visual:

- **Cards de totais** — exibe o total de empreendimentos cadastrados, quantidade de ativos e inativos.
- **Distribuição por segmento** — apresenta a contagem de empreendimentos por segmento econômico.
- **Top 10 municípios** — lista os municípios com maior número de empreendimentos cadastrados.

O dashboard é alimentado pelo **`EstatisticasDTO`** que agrega os dados no backend, garantindo performance e consistência.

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

A interface web foi implementada como uma aplicação SPA-like servida diretamente pelo Spring Boot:

- **`index.html`** — Página principal que serve como ponto de entrada da aplicação.
- **`css/style.css`** — Design system completo com variáveis CSS, layout responsivo e identidade visual coerente.
- **`js/app.js`** — Roteamento por hash e inicialização da aplicação.
- **`js/api.js`** — Cliente HTTP para comunicação com a API REST.
- **`js/utils.js`** — Utilitários de formatação e validação.
- **`js/components/list.js`** — Componente de listagem com paginação, busca textual e filtros.
- **`js/components/form.js`** — Formulário de cadastro e edição com validação visual.
- **`js/components/detail.js`** — Visualização detalhada de um empreendimento.
- **`js/components/map.js`** — Mapa interativo com Leaflet.js.
- **`js/components/dashboard.js`** — Dashboard com estatísticas.
- **`js/components/notification.js`** — Sistema de notificações toast.

---

## Funcionalidades

- **CRUD completo** de empreendimentos com validação robusta
- **Busca textual** por nome do empreendimento e responsável (parcial, case-insensitive)
- **Filtros combinados** por município, segmento e status
- **Paginação e ordenação** na listagem
- **Mapa interativo** com Leaflet.js, marcadores coloridos por segmento e popups informativos
- **Dashboard** com cards de totais, distribuição por segmento e top 10 municípios
- **Validação de municípios** contra lista oficial de SC
- **Validação de duplicidade** (nome + responsável + município) com retorno 409
- **Tratamento centralizado de exceções** com respostas JSON padronizadas
- **Exportação CSV** da listagem de empreendimentos
- **Swagger UI** com documentação completa da API
- **Seed automático** com 15 empreendimentos fictícios de SC
- **Interface responsiva** com identidade visual coerente com a proposta do projeto
- **Notificações toast** para feedback visual de operações

---

## Decisões Técnicas

| Decisão | Justificativa |
|---|---|
| **H2 em memória** | Zero configuração — basta `mvn spring-boot:run` para avaliar |
| **Spring Data JPA** | Queries JPQL customizadas para filtros combinados eficientes |
| **SpringDoc 2.8.x** | Compatível com Spring Boot 3.x, Swagger UI automático |
| **Bean Validation** | Validação declarativa nos DTOs, integrada com Spring MVC |
| **SPA-like com JS puro** | Sem frameworks pesados; navegação por hash; servido pelo Spring |
| **Leaflet.js via CDN** | Leve, sem dependências, excelente para mapas interativos |
| **@RestControllerAdvice** | Tratamento centralizado e padronizado de todas as exceções |
| **Verificação de duplicidade no Service** | Evita constraints no banco; controle preciso na lógica de negócio |
| **CommandLineRunner para seed** | Dados programáticos com coordenadas reais de municípios de SC |
| **CSS puro com variáveis** | Controle total do design system, sem dependências externas |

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
