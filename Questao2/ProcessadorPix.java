/**
 * Produto Concreto: Implementação específica para pagamento via PIX.
 */
public class ProcessadorPix implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.printf("Processando pagamento de R$ %.2f com PIX. Gerando QR Code...\n", valor);
    }
}