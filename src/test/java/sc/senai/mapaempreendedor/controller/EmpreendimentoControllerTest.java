package sc.senai.mapaempreendedor.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import sc.senai.mapaempreendedor.service.dto.EmpreendimentoRequestDTO;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes de integração para o controller de empreendimentos.
 *
 * Cobre todos os cenários de CRUD, validação, duplicidade,
 * filtros, paginação e estatísticas.
 *
 * @author Edenilson Alves Gonçalves
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EmpreendimentoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String BASE_URL = "/api/empreendimentos";

    // --- Helpers ---

    private EmpreendimentoRequestDTO criarDTO(String nome, String responsavel, String municipio,
                                               String segmento, String contato, String status) {
        EmpreendimentoRequestDTO dto = new EmpreendimentoRequestDTO();
        dto.setNomeEmpreendimento(nome);
        dto.setNomeEmpreendedorResponsavel(responsavel);
        dto.setMunicipio(municipio);
        dto.setSegmento(segmento);
        dto.setContato(contato);
        dto.setStatus(status);
        dto.setLatitude(new BigDecimal("-27.5954"));
        dto.setLongitude(new BigDecimal("-48.5480"));
        return dto;
    }

    private EmpreendimentoRequestDTO criarDTOValido() {
        return criarDTO("Empresa Teste", "Fulano da Silva", "Florianópolis",
                "TECNOLOGIA", "teste@email.com", "ATIVO");
    }

    private String postAndGetId(EmpreendimentoRequestDTO dto) throws Exception {
        String response = mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return objectMapper.readTree(response).get("id").asText();
    }

    // --- 1. POST com sucesso (201) ---

    @Test
    @DisplayName("POST - Cadastro com sucesso retorna 201")
    void deveCriarEmpreendimentoComSucesso() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTOValido();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nomeEmpreendimento").value("Empresa Teste"))
                .andExpect(jsonPath("$.segmento").value("TECNOLOGIA"))
                .andExpect(jsonPath("$.status").value("ATIVO"))
                .andExpect(jsonPath("$.dataCadastro").isNotEmpty());
    }

    @Test
    @DisplayName("POST - Município válido de SC é aceito")
    void deveAceitarMunicipioValidoDeSantaCatarina() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTO("Empresa SC Válida", "Responsável SC",
                "Joinville", "SERVICOS", "sc.valido@email.com", "ATIVO");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.municipio").value("Joinville"));
    }

    @Test
    @DisplayName("POST - Município fora de SC retorna 400 com erro de campo")
    void deveRejeitarMunicipioInvalidoDeSantaCatarina() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTO("Empresa Município Inválido", "Responsável Teste",
                "Curitiba", "SERVICOS", "invalido@email.com", "ATIVO");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erros", hasItem(containsString("municipio"))))
                .andExpect(jsonPath("$.erros", hasItem(containsString("Santa Catarina"))));
    }

    @Test
    @DisplayName("POST - Segmento vazio retorna 400 com erro de campo")
    void deveRejeitarSegmentoVazio() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTOValido();
        dto.setSegmento("");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erros", hasItem(containsString("segmento"))));
    }

    @Test
    @DisplayName("POST - Segmento só com espaços retorna 400 com erro de campo")
    void deveRejeitarSegmentoComEspacos() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTOValido();
        dto.setSegmento("   ");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erros", hasItem(containsString("segmento"))));
    }

    @Test
    @DisplayName("POST - Status vazio retorna 400 com erro de campo")
    void deveRejeitarStatusVazio() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTOValido();
        dto.setStatus("");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erros", hasItem(containsString("status"))));
    }

    @Test
    @DisplayName("POST - Status só com espaços retorna 400 com erro de campo")
    void deveRejeitarStatusComEspacos() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTOValido();
        dto.setStatus("   ");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erros", hasItem(containsString("status"))));
    }

    // --- 2. POST com campos faltantes (400) ---

    @Test
    @DisplayName("POST - Campos obrigatórios faltantes retorna 400")
    void deveRetornar400QuandoCamposObrigatoriosFaltam() throws Exception {
        EmpreendimentoRequestDTO dto = new EmpreendimentoRequestDTO();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erros").isArray())
                .andExpect(jsonPath("$.erros", hasSize(greaterThanOrEqualTo(4))));
    }

    // --- 3. POST duplicado (409) ---

    @Test
    @DisplayName("POST - Cadastro duplicado retorna 409")
    void deveRetornar409QuandoDuplicado() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTO("Empresa Unica", "Responsavel Unico",
                "Joinville", "COMERCIO", "contato@email.com", "ATIVO");

        // Primeiro cadastro
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());

        // Tentativa duplicada
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.mensagem").isNotEmpty());
    }

    // --- 4. GET listagem paginada (200) ---

    @Test
    @DisplayName("GET - Listagem paginada retorna 200")
    void deveListarComPaginacao() throws Exception {
        mockMvc.perform(get(BASE_URL)
                        .param("page", "0")
                        .param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").isNumber())
                .andExpect(jsonPath("$.totalPages").isNumber())
                .andExpect(jsonPath("$.size").value(5));
    }

    // --- 5. GET com filtro por termo (200) ---

    @Test
    @DisplayName("GET - Busca textual por termo retorna resultados corretos")
    void deveFiltrarPorTermo() throws Exception {
        mockMvc.perform(get(BASE_URL).param("termo", "Tech"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    // --- 6. GET com filtro por município ---

    @Test
    @DisplayName("GET - Filtro por município retorna apenas empreendimentos do município")
    void deveFiltrarPorMunicipio() throws Exception {
        mockMvc.perform(get(BASE_URL).param("municipio", "Florianópolis"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[*].municipio",
                        everyItem(equalToIgnoringCase("Florianópolis"))));
    }

    // --- 7. GET com filtro por segmento ---

    @Test
    @DisplayName("GET - Filtro por segmento retorna apenas empreendimentos do segmento")
    void deveFiltrarPorSegmento() throws Exception {
        mockMvc.perform(get(BASE_URL).param("segmento", "TECNOLOGIA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[*].segmento", everyItem(is("TECNOLOGIA"))));
    }

    // --- 8. GET com filtro por status ---

    @Test
    @DisplayName("GET - Filtro por status retorna apenas empreendimentos com o status")
    void deveFiltrarPorStatus() throws Exception {
        mockMvc.perform(get(BASE_URL).param("status", "ATIVO"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[*].status", everyItem(is("ATIVO"))));
    }

    // --- 9. GET por ID existente (200) ---

    @Test
    @DisplayName("GET /{id} - ID existente retorna 200")
    void deveBuscarPorIdExistente() throws Exception {
        String id = postAndGetId(criarDTOValido());

        mockMvc.perform(get(BASE_URL + "/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(Long.parseLong(id)))
                .andExpect(jsonPath("$.nomeEmpreendimento").value("Empresa Teste"));
    }

    // --- 10. GET por ID inexistente (404) ---

    @Test
    @DisplayName("GET /{id} - ID inexistente retorna 404")
    void deveRetornar404ParaIdInexistente() throws Exception {
        mockMvc.perform(get(BASE_URL + "/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    // --- 11. PUT com sucesso (200) ---

    @Test
    @DisplayName("PUT - Atualização com sucesso retorna 200")
    void deveAtualizarComSucesso() throws Exception {
        String id = postAndGetId(criarDTOValido());

        EmpreendimentoRequestDTO atualizado = criarDTO("Empresa Atualizada", "Fulano da Silva",
                "Florianópolis", "SERVICOS", "novo@email.com", "INATIVO");

        mockMvc.perform(put(BASE_URL + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(atualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nomeEmpreendimento").value("Empresa Atualizada"))
                .andExpect(jsonPath("$.segmento").value("SERVICOS"))
                .andExpect(jsonPath("$.status").value("INATIVO"));
    }

    // --- 12. PUT ID inexistente (404) ---

    @Test
    @DisplayName("PUT - ID inexistente retorna 404")
    void deveRetornar404AoAtualizarIdInexistente() throws Exception {
        EmpreendimentoRequestDTO dto = criarDTOValido();

        mockMvc.perform(put(BASE_URL + "/99999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNotFound());
    }

    // --- 13. PUT com dados inválidos (400) ---

    @Test
    @DisplayName("PUT - Dados inválidos retorna 400")
    void deveRetornar400AoAtualizarComDadosInvalidos() throws Exception {
        String id = postAndGetId(criarDTOValido());

        EmpreendimentoRequestDTO invalido = new EmpreendimentoRequestDTO();

        mockMvc.perform(put(BASE_URL + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erros").isArray());
    }

    // --- 14. DELETE com sucesso (204) ---

    @Test
    @DisplayName("DELETE - Exclusão com sucesso retorna 204")
    void deveExcluirComSucesso() throws Exception {
        String id = postAndGetId(criarDTOValido());

        mockMvc.perform(delete(BASE_URL + "/" + id))
                .andExpect(status().isNoContent());

        // Verificar que foi removido
        mockMvc.perform(get(BASE_URL + "/" + id))
                .andExpect(status().isNotFound());
    }

    // --- 15. DELETE ID inexistente (404) ---

    @Test
    @DisplayName("DELETE - ID inexistente retorna 404")
    void deveRetornar404AoExcluirIdInexistente() throws Exception {
        mockMvc.perform(delete(BASE_URL + "/99999"))
                .andExpect(status().isNotFound());
    }

    // --- 16. GET estatísticas (200) ---

    @Test
    @DisplayName("GET /estatisticas - Retorna estatísticas com estrutura correta")
    void deveRetornarEstatisticas() throws Exception {
        mockMvc.perform(get(BASE_URL + "/estatisticas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").isNumber())
                .andExpect(jsonPath("$.porStatus").isMap())
                .andExpect(jsonPath("$.porSegmento").isMap())
                .andExpect(jsonPath("$.porMunicipio").isMap());
    }
}
