package Questao3UsinaState;

// Dados de Contexto (Simulação de Sensores)
public class DadosOperacionais {
    public double temperatura = 250.0; // Inicial
    public double pressao = 100.0;
    public double radiacao = 0.5;
    public boolean falhaResfriamento = false;
    public long tempoAlertaAmareloInicio = 0; // Para o requisito de 30s

    public void setTemperatura(double temp) { 
        System.out.println("🌡️ Temperatura atualizada: " + temp + "°C");
        this.temperatura = temp; 
    }
    
    public void setFalhaResfriamento(boolean falha) {
        this.falhaResfriamento = falha;
        if (falha) System.out.println("Falha no Sistema de Resfriamento detectada!");
    }
}