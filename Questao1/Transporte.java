/**
 * Contexto: A classe Transporte mantém uma referência a um objeto Strategy
 * (CalculadoraTarifa). Ela não conhece a implementação concreta da estratégia,
 * apenas a interface.
 */
public class Transporte {
    private CalculadoraTarifa calculadora;
    private double pesoCarga;
    private double distanciaEntrega;

    // A estratégia de cálculo é injetada no construtor.
    public Transporte(CalculadoraTarifa calculadora, double pesoCarga, double distanciaEntrega) {
        this.calculadora = calculadora;
        this.pesoCarga = pesoCarga;
        this.distanciaEntrega = distanciaEntrega;
    }

    // Método para executar o cálculo, que delega a chamada para o objeto strategy.
    public double executarCalculoDeTarifa() {
        return calculadora.calcular(this.pesoCarga, this.distanciaEntrega);
    }
}