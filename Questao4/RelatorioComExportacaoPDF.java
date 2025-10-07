/**
 * Decorator Concreto: Adiciona a funcionalidade de exportação em PDF.
 */
public class RelatorioComExportacaoPDF extends RelatorioDecorator {
    public RelatorioComExportacaoPDF(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        String relatorioOriginal = super.gerar();
        String funcionalidadePDF = adicionarExportacaoPDF();
        return relatorioOriginal + funcionalidadePDF;
    }

    private String adicionarExportacaoPDF() {
        // Lógica para adicionar a menção à exportação.
        return "\n+ [Exportação] Conteúdo pronto para ser exportado para PDF.";
    }
}