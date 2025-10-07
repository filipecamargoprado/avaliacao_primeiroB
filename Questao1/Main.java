public class Main {
    public static void main(String[] args) {
        System.out.println("--- Simulação de Cálculo de Tarifas ---");

        // Cenário 1: Transporte Terrestre para uma distância de 150 km.
        Transporte transporteTerrestre = new Transporte(new CalculadoraTarifaTerrestre(), 500, 150);
        double tarifaTerrestre = transporteTerrestre.executarCalculoDeTarifa();
        System.out.printf("Tarifa do transporte terrestre: R$ %.2f\n\n", tarifaTerrestre);

        // Cenário 2: Transporte Aéreo para uma carga de 80 kg.
        Transporte transporteAereo = new Transporte(new CalculadoraTarifaAerea(), 80, 1000);
        double tarifaAerea = transporteAereo.executarCalculoDeTarifa();
        System.out.printf("Tarifa do transporte aéreo: R$ %.2f\n\n", tarifaAerea);

        // Cenário 3: Transporte Marítimo para uma carga de 2000 kg por 5000 km.
        Transporte transporteMaritimo = new Transporte(new CalculadoraTarifaMaritima(), 2000, 5000);
        double tarifaMaritima = transporteMaritimo.executarCalculoDeTarifa();
        System.out.printf("Tarifa do transporte marítimo: R$ %.2f\n\n", tarifaMaritima);
    }
}