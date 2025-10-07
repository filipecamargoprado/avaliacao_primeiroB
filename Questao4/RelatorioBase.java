/**
 * Componente Concreto: O objeto inicial ao qual funcionalidades
 * adicionais podem ser anexadas.
 */
public class RelatorioBase implements Relatorio {
    @Override
    public String gerar() {
        return "Relatório Básico: Lista de Pedidos [Pedido 1, Pedido 2, Pedido 3]";
    }
}