/**
 * Decorator Abstrato: Mantém uma referência ao objeto Componente e define uma
 * interface que se conforma à interface do Componente.
 * Ele delega o trabalho para o objeto Componente que ele envolve.
 */
public abstract class RelatorioDecorator implements Relatorio {
    protected Relatorio relatorioDecorado;

    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorioDecorado = relatorio;
    }

    // A chamada é delegada para o objeto "embrulhado".
    public String gerar() {
        return relatorioDecorado.gerar();
    }
}