package Questao2TransacaoAdapter;

// Interface Moderna (Target)
/**
 * Interface moderna desejada (Target no padrão Adapter).
 */
public interface ProcessadorTransacoes {
    /**
     * Autoriza uma transação com a interface moderna e simplificada.
     */
    RespostaTransacao autorizar(String cartao, double valor, String moeda);
}