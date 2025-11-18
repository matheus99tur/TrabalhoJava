package Questao3UsinaState;

// Implementação Concreta 1
public class EstadoDesligada implements EstadoUsina {
    private UsinaNuclear usina;
    @Override
    public void setContexto(UsinaNuclear usina) { this.usina = usina; }
    @Override
    public void operar() { System.out.println("Usina está DESLIGADA. Iniciando..."); }
    @Override
    public void verificarTransicoes(DadosOperacionais dados) {
        // Exemplo: Desligada -> Operacao Normal (se tudo estiver OK)
        if (dados.temperatura < 280) {
             usina.setEstado(new EstadoOperacaoNormal());
        }
    }
}