package sc.senai.mapaempreendedor.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Modelo padronizado para respostas de erro da API.
 *
 * Garante formato JSON consistente em todas as
 * respostas de erro do sistema.
 *
 * @author Edenilson Alves Gonçalves
 */
@Schema(description = "Resposta padronizada de erro")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    @Schema(description = "Código HTTP do erro", example = "400")
    private int status;

    @Schema(description = "Mensagem principal do erro", example = "Erro de validação")
    private String mensagem;

    @Schema(description = "Data e hora do erro")
    private LocalDateTime timestamp;

    @Schema(description = "Lista de erros detalhados por campo")
    private List<String> erros;

    /**
     * Cria resposta de erro com mensagem única.
     *
     * @param status código HTTP
     * @param mensagem mensagem principal
     */
    public ErrorResponse(int status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Cria resposta de erro com lista de detalhes.
     *
     * @param status código HTTP
     * @param mensagem mensagem principal
     * @param erros lista de erros detalhados
     */
    public ErrorResponse(int status, String mensagem, List<String> erros) {
        this.status = status;
        this.mensagem = mensagem;
        this.timestamp = LocalDateTime.now();
        this.erros = erros;
    }

    /**
     * @return código HTTP do erro
     */
    public int getStatus() {
        return status;
    }

    /**
     * @return mensagem principal
     */
    public String getMensagem() {
        return mensagem;
    }

    /**
     * @return data e hora do erro
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * @return lista de erros detalhados ou null
     */
    public List<String> getErros() {
        return erros;
    }
}
