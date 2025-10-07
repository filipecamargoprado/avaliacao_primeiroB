public class Main {
    public static void main(String[] args) {
        System.out.println("--- Simulação da Plataforma de Pagamentos ---");
        
        PagamentoFactory fabrica = new PagamentoFactory();

        // O código principal não conhece as classes concretas, apenas a fábrica.
        String tipoPagamentoConfigurado = "PIX";
        ProcessadorPagamento processador = fabrica.criarProcessador(tipoPagamentoConfigurado);
        processador.processar(150.75);

        tipoPagamentoConfigurado = "CARTAO_CREDITO";
        processador = fabrica.criarProcessador(tipoPagamentoConfigurado);
        processador.processar(320.50);
        
        tipoPagamentoConfigurado = "BOLETO";
        processador = fabrica.criarProcessador(tipoPagamentoConfigurado);
        processador.processar(99.90);
    }
}