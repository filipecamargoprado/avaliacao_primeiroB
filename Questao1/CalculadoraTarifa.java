/**
 * Interface Strategy: Define o método que todos os algoritmos de cálculo de
 * tarifa
 * devem implementar. Isso permite que o contexto (Transporte) trate todas as
 * estratégias de forma uniforme.
 */
public interface CalculadoraTarifa {
    double calcular(double peso, double distancia);
}