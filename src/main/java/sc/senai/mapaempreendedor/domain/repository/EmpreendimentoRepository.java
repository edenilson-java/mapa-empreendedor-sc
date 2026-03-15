package sc.senai.mapaempreendedor.domain.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sc.senai.mapaempreendedor.domain.model.Empreendimento;
import sc.senai.mapaempreendedor.domain.model.Segmento;
import sc.senai.mapaempreendedor.domain.model.Status;

import java.util.List;

/**
 * Repositório de acesso a dados para a entidade Empreendimento.
 *
 * Fornece queries customizadas para busca textual, filtros
 * combinados, verificação de duplicidade e estatísticas.
 *
 * @author Edenilson Alves Gonçalves
 */
@Repository
public interface EmpreendimentoRepository extends JpaRepository<Empreendimento, Long> {

    /**
     * Busca empreendimentos com filtros combinados opcionais e busca textual.
     *
     * @param termo texto para busca parcial em nome do empreendimento ou responsável
     * @param municipio filtro por município (exato, case-insensitive)
     * @param segmento filtro por segmento
     * @param status filtro por status
     * @param pageable configuração de paginação e ordenação
     * @return página de empreendimentos que atendem aos filtros
     */
    @Query("SELECT e FROM Empreendimento e WHERE " +
           "(:termo IS NULL OR LOWER(e.nomeEmpreendimento) LIKE LOWER(CONCAT('%', :termo, '%')) " +
           "OR LOWER(e.nomeEmpreendedorResponsavel) LIKE LOWER(CONCAT('%', :termo, '%'))) " +
           "AND (:municipio IS NULL OR LOWER(e.municipio) = LOWER(:municipio)) " +
           "AND (:segmento IS NULL OR e.segmento = :segmento) " +
           "AND (:status IS NULL OR e.status = :status)")
    Page<Empreendimento> buscarComFiltros(
            @Param("termo") String termo,
            @Param("municipio") String municipio,
            @Param("segmento") Segmento segmento,
            @Param("status") Status status,
            Pageable pageable);

    /**
     * Verifica se existe empreendimento com a mesma combinação de campos únicos.
     *
     * @param nomeEmpreendimento nome do empreendimento
     * @param nomeEmpreendedorResponsavel nome do responsável
     * @param municipio município
     * @return true se já existe registro com esta combinação
     */
    boolean existsByNomeEmpreendimentoIgnoreCaseAndNomeEmpreendedorResponsavelIgnoreCaseAndMunicipioIgnoreCase(
            String nomeEmpreendimento, String nomeEmpreendedorResponsavel, String municipio);

    /**
     * Verifica duplicidade excluindo um registro específico (para updates).
     *
     * @param nomeEmpreendimento nome do empreendimento
     * @param nomeEmpreendedorResponsavel nome do responsável
     * @param municipio município
     * @param id ID a excluir da verificação
     * @return true se existe outro registro com esta combinação
     */
    @Query("SELECT COUNT(e) > 0 FROM Empreendimento e WHERE " +
           "LOWER(e.nomeEmpreendimento) = LOWER(:nome) " +
           "AND LOWER(e.nomeEmpreendedorResponsavel) = LOWER(:responsavel) " +
           "AND LOWER(e.municipio) = LOWER(:municipio) " +
           "AND e.id <> :id")
    boolean existsDuplicadaExcluindoId(
            @Param("nome") String nomeEmpreendimento,
            @Param("responsavel") String nomeEmpreendedorResponsavel,
            @Param("municipio") String municipio,
            @Param("id") Long id);

    /**
     * Conta empreendimentos agrupados por segmento.
     *
     * @return lista de arrays [segmento, contagem]
     */
    @Query("SELECT e.segmento, COUNT(e) FROM Empreendimento e GROUP BY e.segmento")
    List<Object[]> contarPorSegmento();

    /**
     * Conta empreendimentos agrupados por status.
     *
     * @return lista de arrays [status, contagem]
     */
    @Query("SELECT e.status, COUNT(e) FROM Empreendimento e GROUP BY e.status")
    List<Object[]> contarPorStatus();

    /**
     * Retorna os top 10 municípios com mais empreendimentos.
     *
     * @return lista de arrays [município, contagem] ordenada por contagem decrescente
     */
    @Query("SELECT e.municipio, COUNT(e) FROM Empreendimento e GROUP BY e.municipio ORDER BY COUNT(e) DESC")
    List<Object[]> contarPorMunicipioTop10();
}
