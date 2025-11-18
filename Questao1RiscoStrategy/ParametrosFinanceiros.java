// DTO para o Contexto Complexo
/**
 * Representa os parâmetros financeiros complexos (o 'Contexto' compartilhado).
 */
public class ParametrosFinanceiros {
    private final double valorInvestimento;
    private final double nivelConfianca;
    private final int horizonteTempo;

    public ParametrosFinanceiros(double valorInvestimento, double nivelConfianca, int horizonteTempo) {
        this.valorInvestimento = valorInvestimento;
        this.nivelConfianca = nivelConfianca;
        this.horizonteTempo = horizonteTempo;
    }

    // Getters para os parâmetros
    public double getValorInvestimento() { return valorInvestimento; }
    public double getNivelConfianca() { return nivelConfianca; }
    public int getHorizonteTempo() { return horizonteTempo; }
}