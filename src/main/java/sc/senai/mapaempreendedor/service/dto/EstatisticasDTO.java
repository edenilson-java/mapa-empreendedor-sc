package sc.senai.mapaempreendedor.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Map;

/**
 * DTO para resposta do endpoint de estatísticas.
 *
 * Agrupa totais gerais, contagens por status, por segmento
 * e ranking dos municípios com mais empreendimentos.
 *
 * @author Edenilson Alves Gonçalves
 */
@Schema(description = "Estatísticas gerais dos empreendimentos cadastrados")
public class EstatisticasDTO {

    @Schema(description = "Total de empreendimentos cadastrados", example = "15")
    private long total;

    @Schema(description = "Contagem por status (ATIVO, INATIVO)")
    private Map<String, Long> porStatus;

    @Schema(description = "Contagem por segmento")
    private Map<String, Long> porSegmento;

    @Schema(description = "Top 10 municípios com mais empreendimentos")
    private Map<String, Long> porMunicipio;

    // Getters e Setters

    /**
     * @return total de empreendimentos
     */
    public long getTotal() {
        return total;
    }

    /**
     * @param total total de empreendimentos
     */
    public void setTotal(long total) {
        this.total = total;
    }

    /**
     * @return mapa de contagem por status
     */
    public Map<String, Long> getPorStatus() {
        return porStatus;
    }

    /**
     * @param porStatus mapa de contagem por status
     */
    public void setPorStatus(Map<String, Long> porStatus) {
        this.porStatus = porStatus;
    }

    /**
     * @return mapa de contagem por segmento
     */
    public Map<String, Long> getPorSegmento() {
        return porSegmento;
    }

    /**
     * @param porSegmento mapa de contagem por segmento
     */
    public void setPorSegmento(Map<String, Long> porSegmento) {
        this.porSegmento = porSegmento;
    }

    /**
     * @return mapa dos top municípios e suas contagens
     */
    public Map<String, Long> getPorMunicipio() {
        return porMunicipio;
    }

    /**
     * @param porMunicipio mapa dos top municípios e suas contagens
     */
    public void setPorMunicipio(Map<String, Long> porMunicipio) {
        this.porMunicipio = porMunicipio;
    }
}
