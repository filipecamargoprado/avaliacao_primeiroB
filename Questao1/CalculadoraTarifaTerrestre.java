/**
 * Strategy Concreta: Implementa o algoritmo de cálculo para transporte
 * terrestre.
 * A regra específica (custo por quilômetro) está encapsulada aqui.
 */
public class CalculadoraTarifaTerrestre implements CalculadoraTarifa {
    private static final double CUSTO_POR_KM = 2.5;

    @Override
    public double calcular(double peso, double distancia) {
        // Para o transporte terrestre, o cálculo é baseado principalmente na distância.
        System.out.println("Calculando tarifa terrestre...");
        return distancia * CUSTO_POR_KM;
    }
}