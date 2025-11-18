// Exemplo de Uso (Main)
public class Questao1Main {
    public static void main(String[] args) {
        // 1. Contexto Complexo
        ParametrosFinanceiros params = new ParametrosFinanceiros(100000.0, 0.95, 10);
        
        // 2. Inicializa o Contexto com a primeira Estratégia (VaR)
        ContextoRisco contexto = new ContextoRisco(new VaRStrategy(), params);
        
        System.out.println("Cenário 1: Uso da Estratégia VaR.");
        System.out.println(contexto.executarCalculo());

        // 3. Troca do Algoritmo em tempo de execução (Expected Shortfall)
        System.out.println("\nCenário 2: Trocando para Expected Shortfall (ES).");
        contexto.setEstrategia(new ExpectedShortfallStrategy());
        System.out.println(contexto.executarCalculo());

        // 4. Troca do Algoritmo em tempo de execução (Stress Testing)
        System.out.println("\nCenário 3: Trocando para Stress Testing.");
        contexto.setEstrategia(new StressTestingStrategy());
        System.out.println(contexto.executarCalculo());
    }
}