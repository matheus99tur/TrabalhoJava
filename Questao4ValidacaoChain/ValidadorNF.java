package Questao4ValidacaoChain;

// Interface do Handler (Validador)
/**
 * [Design Pattern: Chain of Responsibility - Handler Abstrato]
 * Define a interface e a estrutura para encadeamento.
 */
public abstract class ValidadorNF {
    private ValidadorNF proximoValidador;
    private final String nome;
    
    public ValidadorNF(String nome) { this.nome = nome; }

    public ValidadorNF setProximoValidador(ValidadorNF proximo) {
        this.proximoValidador = proximo;
        return proximo;
    }

    public ValidadorNF getProximoValidador() {
        return proximoValidador;
    }

    public String getNome() { return nome; }

    /**
     * Template Method (padrão implícito) para o fluxo de validação.
     */
    public boolean validar(DocumentoFiscal doc, ContextoValidacaoNF contexto) {
        if (contexto.isCircuitBreakerAtivo()) {
            System.out.println("❌ [" + nome + "] - Ignorado. Circuit Breaker ativo.");
            return false;
        }

        long inicio = System.currentTimeMillis();
        boolean resultado = executarValidacao(doc, contexto);
        long duracao = System.currentTimeMillis() - inicio;

        if (!resultado) {
            contexto.registrarFalha();
            System.out.println("❌ [" + nome + "] - FALHOU. Duração: " + duracao + "ms.");
            return false;
        } else {
            System.out.println("✅ [" + nome + "] - SUCESSO. Duração: " + duracao + "ms.");
            
            // Continua na cadeia (Validação Condicional)
            if (proximoValidador != null) {
                return proximoValidador.validar(doc, contexto);
            }
            return true;
        }
    }

    // Método a ser implementado por cada validador concreto
    protected abstract boolean executarValidacao(DocumentoFiscal doc, ContextoValidacaoNF contexto);
    
    // Simula um timeout individual
    protected void simularTimeout(long maxMs) {
        try {
            // Tempo de execução varia de 100ms a 1000ms
            long tempoExecucao = (long) (Math.random() * 900) + 100; 
            if (tempoExecucao > maxMs) {
                // Não lançamos exceção, apenas registramos no log que foi lento (para simular a restrição)
                System.out.println("⚠️ Timeout em " + nome + " (limite: " + maxMs + "ms). Executou em " + tempoExecucao + "ms.");
            }
            Thread.sleep(tempoExecucao);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
