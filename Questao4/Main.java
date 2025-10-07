public class Main {
    public static void main(String[] args) {
        System.out.println("--- Geração de Relatórios ---");

        // 1. Gerando um relatório básico
        Relatorio relatorioSimples = new RelatorioBase();
        System.out.println("### Relatório Simples ###");
        System.out.println(relatorioSimples.gerar());
        System.out.println("----------------------------------------\n");

        // 2. Gerando um relatório com estatísticas
        // "Embrulhamos" o relatório base com o decorador de estatísticas.
        Relatorio relatorioComEstatisticas = new RelatorioComEstatisticas(new RelatorioBase());
        System.out.println("### Relatório Com Estatísticas ###");
        System.out.println(relatorioComEstatisticas.gerar());
        System.out.println("----------------------------------------\n");

        // 3. Gerando um relatório completo: com estatísticas e exportação para PDF
        // Encadeamos os decoradores. O decorator de PDF embrulha o de estatísticas,
        // que por sua vez embrulha o relatório base.
        Relatorio relatorioCompleto = new RelatorioComExportacaoPDF(
                                          new RelatorioComEstatisticas(
                                              new RelatorioBase()
                                          )
                                      );
        System.out.println("### Relatório Completo (Estatísticas + PDF) ###");
        System.out.println(relatorioCompleto.gerar());
        System.out.println("----------------------------------------\n");
    }
}