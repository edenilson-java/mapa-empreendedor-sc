package sc.senai.mapaempreendedor.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de saída com dados completos de um empreendimento.
 *
 * Utilizado nas respostas da API para representar
 * empreendimentos cadastrados no sistema.
 *
 * @author Edenilson Alves Gonçalves
 */
@Schema(description = "Dados completos de um empreendimento cadastrado")
public class EmpreendimentoResponseDTO {

    @Schema(description = "ID único do empreendimento", example = "1")
    private Long id;

    @Schema(description = "Nome do empreendimento", example = "Tech Solutions SC")
    private String nomeEmpreendimento;

    @Schema(description = "Nome do empreendedor responsável", example = "João Silva")
    private String nomeEmpreendedorResponsavel;

    @Schema(description = "Município de Santa Catarina", example = "Florianópolis")
    private String municipio;

    @Schema(description = "Segmento de atuação", example = "TECNOLOGIA")
    private String segmento;

    @Schema(description = "Contato do empreendedor", example = "contato@techsolutions.com.br")
    private String contato;

    @Schema(description = "Status do empreendimento", example = "ATIVO")
    private String status;

    @Schema(description = "Latitude geográfica", example = "-27.5954")
    private BigDecimal latitude;

    @Schema(description = "Longitude geográfica", example = "-48.5480")
    private BigDecimal longitude;

    @Schema(description = "Data e hora do cadastro")
    private LocalDateTime dataCadastro;

    @Schema(description = "Data e hora da última atualização")
    private LocalDateTime dataAtualizacao;

    // Getters e Setters

    /**
     * @return ID do empreendimento
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id ID do empreendimento
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return nome do empreendimento
     */
    public String getNomeEmpreendimento() {
        return nomeEmpreendimento;
    }

    /**
     * @param nomeEmpreendimento nome do empreendimento
     */
    public void setNomeEmpreendimento(String nomeEmpreendimento) {
        this.nomeEmpreendimento = nomeEmpreendimento;
    }

    /**
     * @return nome do empreendedor responsável
     */
    public String getNomeEmpreendedorResponsavel() {
        return nomeEmpreendedorResponsavel;
    }

    /**
     * @param nomeEmpreendedorResponsavel nome do empreendedor responsável
     */
    public void setNomeEmpreendedorResponsavel(String nomeEmpreendedorResponsavel) {
        this.nomeEmpreendedorResponsavel = nomeEmpreendedorResponsavel;
    }

    /**
     * @return município
     */
    public String getMunicipio() {
        return municipio;
    }

    /**
     * @param municipio município
     */
    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    /**
     * @return segmento de atuação
     */
    public String getSegmento() {
        return segmento;
    }

    /**
     * @param segmento segmento de atuação
     */
    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }

    /**
     * @return informação de contato
     */
    public String getContato() {
        return contato;
    }

    /**
     * @param contato informação de contato
     */
    public void setContato(String contato) {
        this.contato = contato;
    }

    /**
     * @return status do empreendimento
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status status do empreendimento
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return latitude geográfica ou null
     */
    public BigDecimal getLatitude() {
        return latitude;
    }

    /**
     * @param latitude latitude geográfica
     */
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    /**
     * @return longitude geográfica ou null
     */
    public BigDecimal getLongitude() {
        return longitude;
    }

    /**
     * @param longitude longitude geográfica
     */
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    /**
     * @return data de cadastro
     */
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    /**
     * @param dataCadastro data de cadastro
     */
    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    /**
     * @return data da última atualização
     */
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    /**
     * @param dataAtualizacao data da última atualização
     */
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
}
