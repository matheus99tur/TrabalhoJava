package Questao2TransacaoAdapter;

import java.util.HashMap;
import java.util.Map;

// Códigos de Moeda (Constante)
class CodigosMoedaLegado {
    public static final Map<String, Integer> CODIGOS = Map.of(
        "USD", 1,
        "EUR", 2,
        "BRL", 3
    );

    public static int getCodigo(String moeda) {
        return CODIGOS.getOrDefault(moeda.toUpperCase(), 0); // 0 ou exceção para moeda desconhecida
    }
}

// Adaptador Concreto
/**
 * [Design Pattern: Adapter]
 * Adapta a interface moderna (ProcessadorTransacoes) para a interface legada 
 * (SistemaBancarioLegado), lidando com a conversão de tipos, validações e codificações.
 */
public class AdapterTransacoes implements ProcessadorTransacoes {
    private final SistemaBancarioLegado legado;

    public AdapterTransacoes(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public RespostaTransacao autorizar(String cartao, double valor, String moeda) {
        // 1. Construção do mapa de parâmetros para o Legado (Injeção de Dados)
        HashMap<String, Object> parametrosLegado = new HashMap<>();
        parametrosLegado.put("numero_cartao", cartao);
        parametrosLegado.put("valor", valor);
        parametrosLegado.put("cod_moeda", CodigosMoedaLegado.getCodigo(moeda));
        
        // Tratamento de campo obrigatório ausente na interface moderna
        // [Requisito: Adicionar tratamento para campos obrigatórios do legado]
        parametrosLegado.put("canal_origem", "WEB_API"); // Injetando valor padrão

        // 2. Chamada ao Sistema Legado
        HashMap<String, Object> respostaLegada = legado.processarTransacao(parametrosLegado);

        // 3. Conversão da Resposta Legada para o Formato Moderno (Bidirecionalidade)
        // [Requisito: Permitir converter respostas do legado para o formato atualizado]
        int codigoRetorno = (int) respostaLegada.getOrDefault("codigo_retorno", 0);
        String mensagemLegada = (String) respostaLegada.getOrDefault("mensagem_legado", "Erro Desconhecido");
        
        boolean sucesso = codigoRetorno == 1;

        return new RespostaTransacao(sucesso, mensagemLegada);
    }
}