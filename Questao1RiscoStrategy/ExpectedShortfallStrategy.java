// Implementação Concreta 2
/**
 * [Design Pattern: Strategy - Concreta]
 * Implementa o algoritmo Expected Shortfall (ES).
 */
public class ExpectedShortfallStrategy implements EstrategiaRisco {
    @Override
    public String calcular(ParametrosFinanceiros params) {
        // Simulação de um cálculo ES (mais conservador que o VaR)
        double risco = params.getValorInvestimento() * (1 - params.getNivelConfianca()) * 1.5;
        return " Expected Shortfall Calculado: Perda esperada além do VaR: " + String.format("%.2f", risco) + 
               " em " + params.getHorizonteTempo() + " dias.";
    }
}