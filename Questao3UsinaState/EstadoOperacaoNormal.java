package Questao3UsinaState;

// Implementação Concreta 2
public class EstadoOperacaoNormal implements EstadoUsina {
    private UsinaNuclear usina;
    @Override
    public void setContexto(UsinaNuclear usina) { this.usina = usina; }
    @Override
    public void operar() { System.out.println("OPERAÇÃO NORMAL. Parâmetros estáveis."); }
    @Override
    public void verificarTransicoes(DadosOperacionais dados) {
        // Regra: OPERACAO_NORMAL → ALERTA_AMARELO: se temperatura > 300°C
        if (dados.temperatura > 300.0) {
            usina.setEstado(new EstadoAlertaAmarelo());
        }
    }
}