/**
 * Produto Concreto: Implementação específica para pagamento via Boleto.
 */
public class ProcessadorBoleto implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.printf("Processando pagamento de R$ %.2f com Boleto Bancário. Gerando código de barras...\n", valor);
    }
}