/**
 * Factory: Centraliza a lógica de criação dos objetos.
 * O método `criarProcessador` encapsula a decisão de qual classe instanciar.
 * O código cliente não precisa saber como os objetos são criados.
 */
public class PagamentoFactory {
    public ProcessadorPagamento criarProcessador(String tipoDePagamento) {
        if (tipoDePagamento == null || tipoDePagamento.isEmpty()) {
            return null;
        }

        // A lógica de decisão para a criação do objeto está isolada aqui.
        if ("PIX".equalsIgnoreCase(tipoDePagamento)) {
            return new ProcessadorPix();
        } else if ("BOLETO".equalsIgnoreCase(tipoDePagamento)) {
            return new ProcessadorBoleto();
        } else if ("CARTAO_CREDITO".equalsIgnoreCase(tipoDePagamento)) {
            return new ProcessadorCartaoCredito();
        }

        throw new IllegalArgumentException("Tipo de pagamento desconhecido: " + tipoDePagamento);
    }
}