package sc.senai.mapaempreendedor.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sc.senai.mapaempreendedor.exception.ErrorResponse;
import sc.senai.mapaempreendedor.service.EmpreendimentoService;
import sc.senai.mapaempreendedor.service.dto.EmpreendimentoRequestDTO;
import sc.senai.mapaempreendedor.service.dto.EmpreendimentoResponseDTO;
import sc.senai.mapaempreendedor.service.dto.EstatisticasDTO;

/**
 * Controller REST para operações com empreendimentos.
 *
 * Expõe endpoints CRUD, busca com filtros, e estatísticas
 * para consumo pela interface web e clientes externos.
 *
 * @author Edenilson Alves Gonçalves
 */
@RestController
@RequestMapping("/api/empreendimentos")
@Tag(name = "Empreendimentos", description = "Operações de cadastro, consulta e gestão de empreendimentos catarinenses")
public class EmpreendimentoController {

    private static final Logger logger = LoggerFactory.getLogger(EmpreendimentoController.class);

    private final EmpreendimentoService service;

    /**
     * Construtor com injeção de dependência.
     *
     * @param service serviço de empreendimentos
     */
    public EmpreendimentoController(EmpreendimentoService service) {
        this.service = service;
    }

    /**
     * Cadastra um novo empreendimento.
     *
     * @param requestDTO dados do empreendimento
     * @return empreendimento cadastrado com status 201
     */
    @PostMapping
    @Operation(summary = "Cadastrar empreendimento", description = "Cadastra um novo empreendimento no sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Empreendimento cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Empreendimento duplicado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EmpreendimentoResponseDTO> criar(
            @Valid @RequestBody EmpreendimentoRequestDTO requestDTO) {
        logger.info("POST /api/empreendimentos");
        EmpreendimentoResponseDTO response = service.criar(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Lista empreendimentos com filtros e paginação.
     *
     * @param termo texto para busca parcial
     * @param municipio filtro por município
     * @param segmento filtro por segmento
     * @param status filtro por status
     * @param pageable configuração de paginação
     * @return página de empreendimentos
     */
    @GetMapping
    @Operation(summary = "Listar empreendimentos", description = "Lista empreendimentos com filtros opcionais e paginação")
    @ApiResponse(responseCode = "200", description = "Lista de empreendimentos retornada com sucesso")
    public ResponseEntity<Page<EmpreendimentoResponseDTO>> listar(
            @Parameter(description = "Texto para busca por nome ou responsável")
            @RequestParam(required = false) String termo,
            @Parameter(description = "Filtrar por município")
            @RequestParam(required = false) String municipio,
            @Parameter(description = "Filtrar por segmento")
            @RequestParam(required = false) String segmento,
            @Parameter(description = "Filtrar por status")
            @RequestParam(required = false) String status,
            @PageableDefault(size = 10, sort = "nomeEmpreendimento") Pageable pageable) {
        logger.info("GET /api/empreendimentos");
        Page<EmpreendimentoResponseDTO> pagina = service.listar(termo, municipio, segmento, status, pageable);
        return ResponseEntity.ok(pagina);
    }

    /**
     * Busca um empreendimento por ID.
     *
     * @param id ID do empreendimento
     * @return dados do empreendimento
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", description = "Retorna os dados de um empreendimento específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Empreendimento encontrado"),
            @ApiResponse(responseCode = "404", description = "Empreendimento não encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EmpreendimentoResponseDTO> buscarPorId(
            @Parameter(description = "ID do empreendimento") @PathVariable Long id) {
        logger.info("GET /api/empreendimentos/{}", id);
        EmpreendimentoResponseDTO response = service.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Atualiza um empreendimento existente.
     *
     * @param id ID do empreendimento
     * @param requestDTO novos dados
     * @return empreendimento atualizado
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar empreendimento", description = "Atualiza os dados de um empreendimento existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Empreendimento atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Empreendimento não encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Duplicidade detectada",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EmpreendimentoResponseDTO> atualizar(
            @Parameter(description = "ID do empreendimento") @PathVariable Long id,
            @Valid @RequestBody EmpreendimentoRequestDTO requestDTO) {
        logger.info("PUT /api/empreendimentos/{}", id);
        EmpreendimentoResponseDTO response = service.atualizar(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    /**
     * Exclui um empreendimento.
     *
     * @param id ID do empreendimento a ser excluído
     * @return resposta 204 sem conteúdo
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir empreendimento", description = "Remove um empreendimento do sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Empreendimento excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Empreendimento não encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> excluir(
            @Parameter(description = "ID do empreendimento") @PathVariable Long id) {
        logger.info("DELETE /api/empreendimentos/{}", id);
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Retorna estatísticas gerais dos empreendimentos.
     *
     * @return DTO com totais e distribuições
     */
    @GetMapping("/estatisticas")
    @Operation(summary = "Estatísticas", description = "Retorna estatísticas gerais dos empreendimentos cadastrados")
    @ApiResponse(responseCode = "200", description = "Estatísticas retornadas com sucesso")
    public ResponseEntity<EstatisticasDTO> estatisticas() {
        logger.info("GET /api/empreendimentos/estatisticas");
        EstatisticasDTO stats = service.gerarEstatisticas();
        return ResponseEntity.ok(stats);
    }
}
