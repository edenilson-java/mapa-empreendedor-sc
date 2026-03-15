package sc.senai.mapaempreendedor.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import sc.senai.mapaempreendedor.service.validation.MunicipioSantaCatarina;

import java.math.BigDecimal;

/**
 * DTO de entrada para criação e atualização de empreendimentos.
 *
 * Contém validações Bean Validation aplicadas antes
 * do processamento na camada de serviço.
 *
 * @author Edenilson Alves Gonçalves
 */
@Schema(description = "Dados para cadastro ou atualização de um empreendimento")
public class EmpreendimentoRequestDTO {

    @NotBlank(message = "Nome do empreendimento é obrigatório")
    @Size(max = 150, message = "Nome do empreendimento deve ter no máximo 150 caracteres")
    @Schema(description = "Nome do empreendimento", example = "Tech Solutions SC", maxLength = 150)
    private String nomeEmpreendimento;

    @NotBlank(message = "Nome do empreendedor responsável é obrigatório")
    @Size(max = 150, message = "Nome do empreendedor deve ter no máximo 150 caracteres")
    @Schema(description = "Nome do empreendedor responsável", example = "João Silva", maxLength = 150)
    private String nomeEmpreendedorResponsavel;

    @NotBlank(message = "Município é obrigatório")
    @Size(max = 100, message = "Município deve ter no máximo 100 caracteres")
    @MunicipioSantaCatarina
    @Schema(description = "Município de Santa Catarina", example = "Florianópolis", maxLength = 100)
    private String municipio;

    @NotBlank(message = "Segmento é obrigatório")
    @Schema(description = "Segmento de atuação", example = "TECNOLOGIA")
    private String segmento;

    @NotBlank(message = "Contato é obrigatório")
    @Size(max = 150, message = "Contato deve ter no máximo 150 caracteres")
    @Schema(description = "E-mail ou telefone de contato", example = "contato@techsolutions.com.br", maxLength = 150)
    private String contato;

    @NotBlank(message = "Status é obrigatório")
    @Schema(description = "Status do empreendimento", example = "ATIVO")
    private String status;

    @Schema(description = "Latitude geográfica", example = "-27.5954")
    private BigDecimal latitude;

    @Schema(description = "Longitude geográfica", example = "-48.5480")
    private BigDecimal longitude;

    // Getters e Setters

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
     * @return município de Santa Catarina
     */
    public String getMunicipio() {
        return municipio;
    }

    /**
     * @param municipio município de Santa Catarina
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
}
