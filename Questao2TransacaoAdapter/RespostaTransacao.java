package Questao2TransacaoAdapter;

// DTO para Resposta Moderna (Bidirecionalidade)
public class RespostaTransacao {
    private final boolean sucesso;
    private final String mensagem;

    public RespostaTransacao(boolean sucesso, String mensagem) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
    }

    @Override
    public String toString() {
        return "Resumo Moderno: " + (sucesso ? "SUCESSO" : "FALHA") + " | Mensagem: " + mensagem;
    }
}