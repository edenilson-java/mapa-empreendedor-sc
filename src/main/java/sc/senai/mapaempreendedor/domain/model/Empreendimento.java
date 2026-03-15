package sc.senai.mapaempreendedor.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidade que representa um empreendimento
 * cadastrado no sistema Mapa Empreendedor SC.
 *
 * Armazena informações completas sobre empreendimentos
 * localizados no estado de Santa Catarina, incluindo
 * dados de contato e coordenadas geográficas opcionais.
 *
 * @author Edenilson Alves Gonçalves
 */
@Entity
@Table(name = "empreendimentos")
public class Empreendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do empreendimento é obrigatório")
    @Size(max = 150, message = "Nome do empreendimento deve ter no máximo 150 caracteres")
    @Column(name = "nome_empreendimento", nullable = false, length = 150)
    private String nomeEmpreendimento;

    @NotBlank(message = "Nome do empreendedor responsável é obrigatório")
    @Size(max = 150, message = "Nome do empreendedor deve ter no máximo 150 caracteres")
    @Column(name = "nome_empreendedor_responsavel", nullable = false, length = 150)
    private String nomeEmpreendedorResponsavel;

    @NotBlank(message = "Município é obrigatório")
    @Size(max = 100, message = "Município deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String municipio;

    @NotNull(message = "Segmento é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Segmento segmento;

    @NotBlank(message = "Contato é obrigatório")
    @Size(max = 150, message = "Contato deve ter no máximo 150 caracteres")
    @Column(nullable = false, length = 150)
    private String contato;

    @NotNull(message = "Status é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Status status;

    @Column(precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private LocalDateTime dataCadastro;

    @Column(name = "data_atualizacao", nullable = false)
    private LocalDateTime dataAtualizacao;

    /**
     * Define automaticamente as datas de cadastro e atualização
     * antes da primeira persistência.
     */
    @PrePersist
    protected void onCreate() {
        LocalDateTime agora = LocalDateTime.now();
        this.dataCadastro = agora;
        this.dataAtualizacao = agora;
    }

    /**
     * Atualiza a data de atualização antes de cada modificação.
     */
    @PreUpdate
    protected void onUpdate() {
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Construtores

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Empreendimento() {
    }

    // Getters e Setters

    /**
     * @return identificador único do empreendimento
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id identificador único do empreendimento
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
     * @return segmento de atuação do empreendimento
     */
    public Segmento getSegmento() {
        return segmento;
    }

    /**
     * @param segmento segmento de atuação do empreendimento
     */
    public void setSegmento(Segmento segmento) {
        this.segmento = segmento;
    }

    /**
     * @return informação de contato (e-mail ou telefone)
     */
    public String getContato() {
        return contato;
    }

    /**
     * @param contato informação de contato (e-mail ou telefone)
     */
    public void setContato(String contato) {
        this.contato = contato;
    }

    /**
     * @return status atual do empreendimento
     */
    public Status getStatus() {
        return status;
    }

    /**
     * @param status status atual do empreendimento
     */
    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * @return latitude geográfica ou null se não informada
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
     * @return longitude geográfica ou null se não informada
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
     * @return data e hora do cadastro
     */
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    /**
     * @param dataCadastro data e hora do cadastro
     */
    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    /**
     * @return data e hora da última atualização
     */
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    /**
     * @param dataAtualizacao data e hora da última atualização
     */
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
}
