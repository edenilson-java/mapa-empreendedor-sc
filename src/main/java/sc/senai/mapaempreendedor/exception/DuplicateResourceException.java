package sc.senai.mapaempreendedor.exception;

/**
 * Exceção lançada quando há tentativa de cadastro
 * com dados duplicados no sistema.
 *
 * Resulta em resposta HTTP 409 Conflict.
 *
 * @author Edenilson Alves Gonçalves
 */
public class DuplicateResourceException extends RuntimeException {

    /**
     * Cria exceção com mensagem descritiva.
     *
     * @param mensagem descrição da duplicidade encontrada
     */
    public DuplicateResourceException(String mensagem) {
        super(mensagem);
    }
}
