// Implementação Concreta 3
/**
 * [Design Pattern: Strategy - Concreta]
 * Implementa o algoritmo Stress Testing.
 */
public class StressTestingStrategy implements EstrategiaRisco {
    @Override
    public String calcular(ParametrosFinanceiros params) {
        // Simulação de um Stress Test (cenário extremo)
        double perda = params.getValorInvestimento() * 0.25; // Perda de 25% no cenário
        return "Stress Test: Simulação de perda extrema (25%): " + String.format("%.2f", perda) + ". A empresa resiste.";
    }
}