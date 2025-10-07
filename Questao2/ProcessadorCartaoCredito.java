/**
 * Produto Concreto: Implementação específica para pagamento via Cartão de
 * Crédito.
 */
public class ProcessadorCartaoCredito implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.printf("Processando pagamento de R$ %.2f com Cartão de Crédito. Conectando à operadora...\n", valor);
    }
}