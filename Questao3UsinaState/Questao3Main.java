package Questao3UsinaState;

// Exemplo de Uso (Main)
public class Questao3Main {
    public static void main(String[] args) throws InterruptedException {
        // Inicia no estado DESLIGADA
        UsinaNuclear usina = new UsinaNuclear(new EstadoDesligada());
        
        usina.verificarCondicoes(); // DESLIGADA -> OPERACAO_NORMAL

        System.out.println("\n--- Cenário 1: Aumento de Temperatura para ALERTA AMARELO ---");
        usina.getDados().setTemperatura(320.0);
        usina.verificarCondicoes(); // OPERACAO_NORMAL -> ALERTA_AMARELO
        usina.operar();
        
        System.out.println("\n--- Cenário 2: Ativação do modo MANUTENÇÃO ---");
        usina.setEmManutencao(true);
        usina.getDados().setTemperatura(500.0); // O aumento de temperatura é ignorado
        usina.verificarCondicoes();
        usina.operar();
        usina.setEmManutencao(false); // Sai do modo manutenção

        System.out.println("\n--- Cenário 3: Transição para ALERTA VERMELHO (Requisito 30s) ---");
        usina.getDados().setTemperatura(450.0);
        usina.verificarCondicoes();
        usina.operar();
        
        System.out.println("\n...Esperando 31 segundos para a transição temporizada...");
        // A Thread.sleep() simula a passagem do tempo necessária para o requisito de 30 segundos
        Thread.sleep(31000); 

        usina.verificarCondicoes(); // ALERTA_AMARELO -> ALERTA_VERMELHO (após 30s)
        usina.operar();
        
        System.out.println("\n--- Cenário 4: Falha no Resfriamento para EMERGÊNCIA ---");
        usina.getDados().setFalhaResfriamento(true);
        usina.verificarCondicoes(); // ALERTA_VERMELHO -> EMERGENCIA (o único caminho permitido)
        usina.operar();
    }
}