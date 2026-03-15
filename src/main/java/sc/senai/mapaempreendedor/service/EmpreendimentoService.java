package sc.senai.mapaempreendedor.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sc.senai.mapaempreendedor.domain.model.Empreendimento;
import sc.senai.mapaempreendedor.domain.model.Segmento;
import sc.senai.mapaempreendedor.domain.model.Status;
import sc.senai.mapaempreendedor.domain.repository.EmpreendimentoRepository;
import sc.senai.mapaempreendedor.exception.DuplicateResourceException;
import sc.senai.mapaempreendedor.exception.ResourceNotFoundException;
import sc.senai.mapaempreendedor.service.dto.EmpreendimentoRequestDTO;
import sc.senai.mapaempreendedor.service.dto.EmpreendimentoResponseDTO;
import sc.senai.mapaempreendedor.service.dto.EstatisticasDTO;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Serviço responsável pela lógica de negócio
 * relacionada aos empreendimentos.
 *
 * Implementa regras de validação, verificação de duplicidade,
 * conversão entre DTOs e entidades, e geração de estatísticas.
 *
 * @author Edenilson Alves Gonçalves
 */
@Service
@Transactional
public class EmpreendimentoService {

    private static final Logger logger = LoggerFactory.getLogger(EmpreendimentoService.class);

    private final EmpreendimentoRepository repository;

    /**
     * Construtor com injeção de dependência.
     *
     * @param repository repositório de empreendimentos
     */
    public EmpreendimentoService(EmpreendimentoRepository repository) {
        this.repository = repository;
    }

    /**
     * Cadastra um novo empreendimento no sistema.
     *
     * @param requestDTO dados do empreendimento a ser cadastrado
     * @return dados do empreendimento cadastrado
     */
    public EmpreendimentoResponseDTO criar(EmpreendimentoRequestDTO requestDTO) {
        logger.info("Cadastrando novo empreendimento: {}", requestDTO.getNomeEmpreendimento());

        Empreendimento entidade = toEntity(requestDTO);

        verificarDuplicidade(entidade.getNomeEmpreendimento(),
                entidade.getNomeEmpreendedorResponsavel(),
                entidade.getMunicipio(), null);

        Empreendimento salvo = repository.save(entidade);
        logger.info("Empreendimento cadastrado com sucesso. ID: {}", salvo.getId());

        return toDTO(salvo);
    }

    /**
     * Atualiza um empreendimento existente.
     *
     * @param id ID do empreendimento a ser atualizado
     * @param requestDTO novos dados do empreendimento
     * @return dados atualizados do empreendimento
     */
    public EmpreendimentoResponseDTO atualizar(Long id, EmpreendimentoRequestDTO requestDTO) {
        logger.info("Atualizando empreendimento ID: {}", id);

        Empreendimento existente = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Empreendimento não encontrado com ID: " + id));

        String nome = requestDTO.getNomeEmpreendimento().trim();
        String responsavel = requestDTO.getNomeEmpreendedorResponsavel().trim();
        String municipio = requestDTO.getMunicipio().trim();

        verificarDuplicidade(nome, responsavel, municipio, id);

        existente.setNomeEmpreendimento(nome);
        existente.setNomeEmpreendedorResponsavel(responsavel);
        existente.setMunicipio(municipio);
        existente.setSegmento(parseSegmento(requestDTO.getSegmento()));
        existente.setContato(requestDTO.getContato().trim());
        existente.setStatus(parseStatus(requestDTO.getStatus()));
        existente.setLatitude(requestDTO.getLatitude());
        existente.setLongitude(requestDTO.getLongitude());

        Empreendimento atualizado = repository.save(existente);
        logger.info("Empreendimento ID: {} atualizado com sucesso", id);

        return toDTO(atualizado);
    }

    /**
     * Busca um empreendimento por ID.
     *
     * @param id ID do empreendimento
     * @return dados do empreendimento encontrado
     */
    @Transactional(readOnly = true)
    public EmpreendimentoResponseDTO buscarPorId(Long id) {
        logger.info("Buscando empreendimento ID: {}", id);

        Empreendimento entidade = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Empreendimento não encontrado com ID: " + id));

        return toDTO(entidade);
    }

    /**
     * Lista empreendimentos com filtros combinados e paginação.
     *
     * @param termo texto para busca parcial em nome ou responsável
     * @param municipio filtro por município
     * @param segmento filtro por segmento
     * @param status filtro por status
     * @param pageable configuração de paginação
     * @return página de empreendimentos filtrados
     */
    @Transactional(readOnly = true)
    public Page<EmpreendimentoResponseDTO> listar(String termo, String municipio,
                                                   String segmento, String status,
                                                   Pageable pageable) {
        logger.info("Listando empreendimentos - termo: {}, município: {}, segmento: {}, status: {}",
                termo, municipio, segmento, status);

        Segmento segmentoEnum = segmento != null && !segmento.isBlank()
                ? parseSegmento(segmento) : null;
        Status statusEnum = status != null && !status.isBlank()
                ? parseStatus(status) : null;
        String municipioFiltro = municipio != null && !municipio.isBlank()
                ? municipio.trim() : null;
        String termoFiltro = termo != null && !termo.isBlank()
                ? termo.trim() : null;

        Page<Empreendimento> pagina = repository.buscarComFiltros(
                termoFiltro, municipioFiltro, segmentoEnum, statusEnum, pageable);

        return pagina.map(this::toDTO);
    }

    /**
     * Remove um empreendimento do sistema.
     *
     * @param id ID do empreendimento a ser removido
     */
    public void excluir(Long id) {
        logger.info("Excluindo empreendimento ID: {}", id);

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Empreendimento não encontrado com ID: " + id);
        }

        repository.deleteById(id);
        logger.info("Empreendimento ID: {} excluído com sucesso", id);
    }

    /**
     * Gera estatísticas gerais dos empreendimentos cadastrados.
     *
     * @return DTO com totais, contagens por status, segmento e município
     */
    @Transactional(readOnly = true)
    public EstatisticasDTO gerarEstatisticas() {
        logger.info("Gerando estatísticas dos empreendimentos");

        EstatisticasDTO dto = new EstatisticasDTO();
        dto.setTotal(repository.count());

        // Contagem por status
        Map<String, Long> porStatus = new LinkedHashMap<>();
        for (Object[] row : repository.contarPorStatus()) {
            porStatus.put(row[0].toString(), (Long) row[1]);
        }
        dto.setPorStatus(porStatus);

        // Contagem por segmento
        Map<String, Long> porSegmento = new LinkedHashMap<>();
        for (Object[] row : repository.contarPorSegmento()) {
            porSegmento.put(row[0].toString(), (Long) row[1]);
        }
        dto.setPorSegmento(porSegmento);

        // Top 10 municípios
        Map<String, Long> porMunicipio = new LinkedHashMap<>();
        List<Object[]> municipios = repository.contarPorMunicipioTop10();
        int limite = Math.min(municipios.size(), 10);
        for (int i = 0; i < limite; i++) {
            Object[] row = municipios.get(i);
            porMunicipio.put((String) row[0], (Long) row[1]);
        }
        dto.setPorMunicipio(porMunicipio);

        return dto;
    }

    // --- Métodos auxiliares privados ---

    /**
     * Verifica duplicidade de empreendimento na camada de serviço.
     *
     * @param nome nome do empreendimento
     * @param responsavel nome do responsável
     * @param municipio município
     * @param idExcluir ID a excluir da verificação (null para criação)
     */
    private void verificarDuplicidade(String nome, String responsavel,
                                       String municipio, Long idExcluir) {
        boolean duplicado;

        if (idExcluir == null) {
            duplicado = repository
                    .existsByNomeEmpreendimentoIgnoreCaseAndNomeEmpreendedorResponsavelIgnoreCaseAndMunicipioIgnoreCase(
                            nome, responsavel, municipio);
        } else {
            duplicado = repository.existsDuplicadaExcluindoId(
                    nome, responsavel, municipio, idExcluir);
        }

        if (duplicado) {
            throw new DuplicateResourceException(
                    "Já existe um empreendimento com o mesmo nome, responsável e município");
        }
    }

    /**
     * Converte RequestDTO em entidade, aplicando trim() nos campos textuais.
     *
     * @param dto dados de entrada
     * @return entidade pronta para persistência
     */
    private Empreendimento toEntity(EmpreendimentoRequestDTO dto) {
        Empreendimento entidade = new Empreendimento();
        entidade.setNomeEmpreendimento(dto.getNomeEmpreendimento().trim());
        entidade.setNomeEmpreendedorResponsavel(dto.getNomeEmpreendedorResponsavel().trim());
        entidade.setMunicipio(dto.getMunicipio().trim());
        entidade.setSegmento(parseSegmento(dto.getSegmento()));
        entidade.setContato(dto.getContato().trim());
        entidade.setStatus(parseStatus(dto.getStatus()));
        entidade.setLatitude(dto.getLatitude());
        entidade.setLongitude(dto.getLongitude());
        return entidade;
    }

    /**
     * Converte entidade em ResponseDTO.
     *
     * @param entidade entidade persistida
     * @return DTO de resposta
     */
    private EmpreendimentoResponseDTO toDTO(Empreendimento entidade) {
        EmpreendimentoResponseDTO dto = new EmpreendimentoResponseDTO();
        dto.setId(entidade.getId());
        dto.setNomeEmpreendimento(entidade.getNomeEmpreendimento());
        dto.setNomeEmpreendedorResponsavel(entidade.getNomeEmpreendedorResponsavel());
        dto.setMunicipio(entidade.getMunicipio());
        dto.setSegmento(entidade.getSegmento().name());
        dto.setContato(entidade.getContato());
        dto.setStatus(entidade.getStatus().name());
        dto.setLatitude(entidade.getLatitude());
        dto.setLongitude(entidade.getLongitude());
        dto.setDataCadastro(entidade.getDataCadastro());
        dto.setDataAtualizacao(entidade.getDataAtualizacao());
        return dto;
    }

    /**
     * Converte string para enum Segmento com tratamento de erro.
     *
     * @param valor string representando o segmento
     * @return enum Segmento correspondente
     */
    private Segmento parseSegmento(String valor) {
        try {
            return Segmento.valueOf(valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Segmento inválido: '" + valor + "'. Valores aceitos: TECNOLOGIA, COMERCIO, INDUSTRIA, SERVICOS, AGRONEGOCIO");
        }
    }

    /**
     * Converte string para enum Status com tratamento de erro.
     *
     * @param valor string representando o status
     * @return enum Status correspondente
     */
    private Status parseStatus(String valor) {
        try {
            return Status.valueOf(valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Status inválido: '" + valor + "'. Valores aceitos: ATIVO, INATIVO");
        }
    }
}
