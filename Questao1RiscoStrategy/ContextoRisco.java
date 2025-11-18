// Contexto
/**
 * [Design Pattern: Strategy - Context]
 * Mantém uma referência para a Estratégia e o Contexto Complexo (ParametrosFinanceiros).
 * Permite a troca da estratégia em tempo de execução.
 */
public class ContextoRisco {
    private EstrategiaRisco estrategia;
    private final ParametrosFinanceiros parametros;

    /**
     * Construtor inicializa com o contexto e uma estratégia padrão.
     */
    public ContextoRisco(EstrategiaRisco estrategiaInicial, ParametrosFinanceiros parametros) {
        this.estrategia = estrategiaInicial;
        this.parametros = parametros;
    }

    /**
     * Permite a troca do algoritmo (Estratégia) em tempo de execução.
     * [Princípio SOLID: Aberto/Fechado (OCP)]
     */
    public void setEstrategia(EstrategiaRisco novaEstrategia) {
        this.estrategia = novaEstrategia;
    }

    /**
     * Executa o cálculo usando a estratégia atualmente configurada.
     */
    public String executarCalculo() {
        System.out.println("--- Executando Cálculo de Risco ---");
        return estrategia.calcular(parametros);
    }
}