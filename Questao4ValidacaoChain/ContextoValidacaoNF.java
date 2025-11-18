package Questao4ValidacaoChain;
import java.util.ArrayList;
import java.util.List;

/**
 * Contexto de Falhas e Rollback. Inclui o Circuit Breaker.
 */
public class ContextoValidacaoNF {
    private int falhas = 0;
    private final List<Runnable> acoesRollback = new ArrayList<>();
    private final int MAX_FALHAS = 3;

    public void registrarFalha() {
        falhas++;
    }

    public boolean isCircuitBreakerAtivo() {
        return falhas >= MAX_FALHAS;
    }
    
    // O validador transacional registra sua ação de compensação
    public void registrarRollback(Runnable acao) {
        acoesRollback.add(acao);
    }
    
    // Executa as ações de Rollback na ordem inversa (LIFO)
    public void executarRollback() {
        System.out.println("↩️ [ROLLBACK] Executando ações de compensação...");
        // Ação de compensação deve ser executada na ordem inversa de execução (último a modificar, primeiro a reverter)
        for (int i = acoesRollback.size() - 1; i >= 0; i--) {
            acoesRollback.get(i).run();
        }
    }

    // Apenas para visualização no main
    public int getFalhas() {
        return falhas;
    }
}
