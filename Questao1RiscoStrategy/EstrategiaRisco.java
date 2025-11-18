// Interface da Estratégia
/**
 * [Design Pattern: Strategy - Interface]
 * Define a interface comum para todos os algoritmos (Estratégias) de cálculo de risco.
 * Garante que todos os algoritmos são intercambiáveis.
 */
public interface EstrategiaRisco {
    String calcular(ParametrosFinanceiros params);
}