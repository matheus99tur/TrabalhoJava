package Questao3UsinaState;

// Implementação Concreta 4
public class EstadoAlertaVermelho implements EstadoUsina {
    private UsinaNuclear usina;
    @Override
    public void setContexto(UsinaNuclear usina) { this.usina = usina; }
    @Override
    public void operar() { System.out.println("🔴 ALERTA VERMELHO. Desligamento manual ou automático iminente."); }
    @Override
    public void verificarTransicoes(DadosOperacionais dados) {
        // Regra: ALERTA_VERMELHO → EMERGENCIA: se sistema de resfriamento falhar
        if (dados.falhaResfriamento) {
            usina.setEstado(new EstadoEmergencia());
        } else if (dados.temperatura <= 350.0) {
            // Transição Bidirecional (retorno se o parâmetro melhorar)
            usina.setEstado(new EstadoAlertaAmarelo());
        }
    }
}