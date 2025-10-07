/**
 * Decorator Concreto: Adiciona a funcionalidade de estatísticas ao relatório.
 * Ele executa seu comportamento adicional e depois chama o método da classe
 * pai,
 * que por sua vez chama o método do objeto embrulhado.
 */
public class RelatorioComEstatisticas extends RelatorioDecorator {
    public RelatorioComEstatisticas(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        // Adiciona a nova funcionalidade ANTES de chamar o método original.
        String relatorioOriginal = super.gerar();
        String estatisticas = adicionarEstatisticas();
        return relatorioOriginal + estatisticas;
    }

    private String adicionarEstatisticas() {
        // Lógica para gerar as estatísticas.
        return "\n+ [Estatísticas] Faturamento Total: R$ 1.250,00 | Pedidos: 3";
    }
}