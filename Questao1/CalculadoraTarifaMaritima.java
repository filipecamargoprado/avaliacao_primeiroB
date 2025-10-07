/**
 * Strategy Concreta: Implementa o algoritmo de cálculo para transporte
 * marítimo.
 * A regra (custo baseado em peso e distância com fator de ajuste) está aqui.
 */
public class CalculadoraTarifaMaritima implements CalculadoraTarifa {
    private static final double CUSTO_BASE = 100.0;
    private static final double FATOR_DISTANCIA_PESO = 0.1;

    @Override
    public double calcular(double peso, double distancia) {
        // Transporte marítimo pode ter uma lógica mais complexa envolvendo ambos.
        System.out.println("Calculando tarifa marítima...");
        return CUSTO_BASE + (peso * distancia * FATOR_DISTANCIA_PESO);
    }
}