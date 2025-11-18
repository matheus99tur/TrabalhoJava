package Questao2TransacaoAdapter;

// Exemplo de Uso (Main)
public class Questao2Main {
    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        // O cliente usa apenas a interface moderna, sem saber do Legado
        ProcessadorTransacoes processador = new AdapterTransacoes(legado);

        System.out.println("--- Transação 1: Valor Baixo (Sucesso Esperado) ---");
        RespostaTransacao resposta1 = processador.autorizar("1234...", 500.0, "BRL");
        System.out.println("Resultado Moderno: " + resposta1);

        System.out.println("\n--- Transação 2: Valor Alto (Rejeição Legada Esperada) ---");
        RespostaTransacao resposta2 = processador.autorizar("5678...", 6000.0, "EUR");
        System.out.println("Resultado Moderno: " + resposta2);
    }
}