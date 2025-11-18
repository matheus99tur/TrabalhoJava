// Implementação Concreta 1
/**
 * [Design Pattern: Strategy - Concreta]
 * Implementa o algoritmo Value at Risk (VaR).
 */
public class VaRStrategy implements EstrategiaRisco {
    @Override
    public String calcular(ParametrosFinanceiros params) {
        // Simulação de um cálculo VaR
        double risco = params.getValorInvestimento() * (1 - params.getNivelConfianca());
        return "VaR Calculado: Risco simulado de " + String.format("%.2f", risco) + 
               " com " + params.getNivelConfianca() + " de confiança.";
    }
}