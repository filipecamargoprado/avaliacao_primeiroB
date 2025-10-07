/**
 * Strategy Concreta: Implementa o algoritmo de cálculo para transporte aéreo.
 * A regra (custo por peso + taxa base) está encapsulada nesta classe.
 */
public class CalculadoraTarifaAerea implements CalculadoraTarifa {
    private static final double CUSTO_POR_KG = 15.0;
    private static final double TAXA_BASE = 50.0;

    @Override
    public double calcular(double peso, double distancia) {
        // Para o transporte aéreo, o peso da carga é o fator principal.
        System.out.println("Calculando tarifa aérea...");
        return (peso * CUSTO_POR_KG) + TAXA_BASE;
    }
}