package Questao3UsinaState;

import java.util.Timer;
import java.util.TimerTask;

// Implementação Concreta 3
public class EstadoAlertaAmarelo implements EstadoUsina {
    private UsinaNuclear usina;
    private Timer timer; // Para o requisito de 30 segundos
    
    @Override
    public void setContexto(UsinaNuclear usina) { 
        this.usina = usina;
        // Inicia contagem para transição temporizada
        usina.getDados().tempoAlertaAmareloInicio = System.currentTimeMillis();
        System.out.println("Alerta Amarelo ativado. Tempo limite para 400°C: 30 segundos.");
        
        // Inicia o Timer Task
        if (timer != null) timer.cancel();
        timer = new Timer(true);
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                // Checa se o estado ainda é AlertaAmarelo antes de tentar transição
                if (usina.getEstadoAtual().getClass() == EstadoAlertaAmarelo.class) {
                    usina.getEstadoAtual().verificarTransicoes(usina.getDados());
                }
            }
        }, 31000); // 31 segundos de espera (após 30s)
    }
    
    @Override
    public void operar() { System.out.println("🟡 ALERTA AMARELO. Reduzindo potência e verificando."); }
    
    @Override
    public void verificarTransicoes(DadosOperacionais dados) {
        // Regra: ALERTA_AMARELO → ALERTA_VERMELHO: se temperatura > 400°C por mais de 30s
        long tempoDecorrido = System.currentTimeMillis() - dados.tempoAlertaAmareloInicio;
        
        if (dados.temperatura > 400.0 && tempoDecorrido > 30000) {
            if (timer != null) timer.cancel();
            usina.setEstado(new EstadoAlertaVermelho());
        } else if (dados.temperatura <= 300.0) {
            // Transição Bidirecional (retorno ao normal se o parâmetro melhorar)
            if (timer != null) timer.cancel();
            usina.setEstado(new EstadoOperacaoNormal());
        } else if (dados.temperatura > 400.0 && tempoDecorrido <= 30000) {
             System.out.println("⚠️ 400°C atingido, mas ainda não decorreu 30s. Mantendo ALERTA AMARELO.");
        }
    }
}