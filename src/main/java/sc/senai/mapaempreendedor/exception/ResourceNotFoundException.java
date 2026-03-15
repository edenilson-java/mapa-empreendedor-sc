package sc.senai.mapaempreendedor.exception;

/**
 * Exceção lançada quando um recurso solicitado
 * não é encontrado no sistema.
 *
 * Resulta em resposta HTTP 404 Not Found.
 *
 * @author Edenilson Alves Gonçalves
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Cria exceção com mensagem descritiva.
     *
     * @param mensagem descrição do recurso não encontrado
     */
    public ResourceNotFoundException(String mensagem) {
        super(mensagem);
    }
}
