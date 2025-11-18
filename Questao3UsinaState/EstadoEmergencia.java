package Questao3UsinaState;

// Implementação Concreta 5
public class EstadoEmergencia implements EstadoUsina {
    private UsinaNuclear usina;
    @Override
    public void setContexto(UsinaNuclear usina) { this.usina = usina; }
    @Override
    public void operar() { System.out.println("🚨 EMERGÊNCIA TOTAL! Acionamento de protocolos de segurança crítica."); }
    @Override
    public void verificarTransicoes(DadosOperacionais dados) {
        // Prevenção de transições circulares perigosas: EMERGENCIA só pode ir para DESLIGADA
        if (dados.temperatura < 100 && !dados.falhaResfriamento) {
            System.out.println("✅ Condições de EMERGÊNCIA resolvidas. Iniciando desligamento seguro.");
            usina.setEstado(new EstadoDesligada());
        } else {
             System.out.println("🚨 Manter EMERGÊNCIA. Condições ainda críticas.");
        }
    }
}