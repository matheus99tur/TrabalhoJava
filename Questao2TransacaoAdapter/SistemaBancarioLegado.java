package Questao2TransacaoAdapter;

import java.util.HashMap;

// Sistema Legado (Adaptee)
/**
 * Sistema legado com interface complexa e incompatível (Adaptee no padrão Adapter).
 */
public class SistemaBancarioLegado {
    // Note a assinatura incompatível: HashMap<String, Object>
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("-> [LEGADO] Recebido para processamento: " + parametros);

        String status;
        // Simulação de validação de campo obrigatório (Ex: 'canal_origem')
        if (!parametros.containsKey("canal_origem") || parametros.get("canal_origem") == null) {
             status = "FALHA - Campo 'canal_origem' obrigatório não fornecido.";
        } else {
            // Simulação de processamento
            if (parametros.get("valor") instanceof Double && (double) parametros.get("valor") > 5000) {
                status = "REJEITADA - Valor alto demais no legado.";
            } else {
                status = "APROVADA";
            }
        }
        
        // Simulação de resposta legada (bidirecionalidade)
        HashMap<String, Object> respostaLegada = new HashMap<>();
        respostaLegada.put("codigo_retorno", status.equals("APROVADA") ? 1 : 0);
        respostaLegada.put("mensagem_legado", status);
        respostaLegada.put("data_processamento", new java.util.Date().toString());
        return respostaLegada;
    }
}