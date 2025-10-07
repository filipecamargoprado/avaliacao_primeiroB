/**
 * Interface do Produto: Define a interface para os objetos que a fábrica cria.
 * Todos os processadores de pagamento devem implementar esta interface.
 */
public interface ProcessadorPagamento {
    void processar(double valor);
}