package Questao3UsinaState;

// Contexto
/**
 * O Contexto no Padrão State. É a Usina Nuclear cujo estado interno muda.
 */
public class UsinaNuclear {
    private EstadoUsina estadoAtual;
    private final DadosOperacionais dados = new DadosOperacionais();
    private boolean emManutencao = false; // Modo que sobreescreve temporariamente

    public UsinaNuclear(EstadoUsina estadoInicial) {
        this.estadoAtual = estadoInicial;
        this.estadoAtual.setContexto(this);
    }

    // [Design Pattern: State - Context Setter]
    public void setEstado(EstadoUsina novoEstado) {
        System.out.println("🔔 Transição: " + estadoAtual.getClass().getSimpleName() + 
                           " -> " + novoEstado.getClass().getSimpleName());
        this.estadoAtual = novoEstado;
        this.estadoAtual.setContexto(this);
    }

    public EstadoUsina getEstadoAtual() {
        return estadoAtual;
    }
    
    // Método de operação que é delegado ao estado atual
    public void operar() {
        if (emManutencao) {
            System.out.println("⚙️ [MANUTENÇÃO] Operação em modo de segurança. Transições normais suspensas.");
            return;
        }
        estadoAtual.operar();
    }
    
    // Gatilho para iniciar/parar Manutenção
    public void setEmManutencao(boolean emManutencao) {
        this.emManutencao = emManutencao;
        if (emManutencao) {
            System.out.println("🚨 MODO MANUTENÇÃO ATIVADO. Parâmetros normais de segurança ignorados.");
        } else {
             System.out.println("✅ MODO MANUTENÇÃO DESATIVADO.");
        }
    }

    public void verificarCondicoes() {
        if (emManutencao) return;
        estadoAtual.verificarTransicoes(dados);
    }

    public DadosOperacionais getDados() {
        return dados;
    }
}