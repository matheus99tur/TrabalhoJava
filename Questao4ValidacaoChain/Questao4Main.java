package Questao4ValidacaoChain;

// Exemplo de Uso (Main)
public class Questao4Main {
    public static void main(String[] args) {
        // Criação dos validadores
        ValidadorNF v1 = new ValidadorSchemaXML();
        ValidadorNF v2 = new ValidadorCertificadoDigital();
        ValidadorNF v4 = new ValidadorBD(); // Colocado antes do 3 e 5, como faz modificação
        ValidadorNF v3 = new ValidadorRegrasFiscais();
        ValidadorNF v5 = new ValidadorServicoSEFAZ();
        
        // Montagem da Cadeia de Responsabilidade: 1 -> 2 -> 4 (transacional) -> 3 (condicional) -> 5 (condicional)
        v1.setProximoValidador(v2)
          .setProximoValidador(v4)
          .setProximoValidador(v3)
          .setProximoValidador(v5);

        // Cenário 1: Falha no final da cadeia (Rollback Esperado)
        DocumentoFiscal doc1 = new DocumentoFiscal();
        ContextoValidacaoNF contexto1 = new ContextoValidacaoNF();
        
        System.out.println("--- Cenário 1: Falha no final da cadeia (Rollback Esperado) ---");
        boolean sucesso = v1.validar(doc1, contexto1);
        
        if (!sucesso) {
            System.out.println("\n--- Validação Final: FALHA (Total de Falhas: " + contexto1.getFalhas() + ") ---");
            // Se a validação final falhou e houve modificação (doc1.modificado), fazer rollback
            if (doc1.modificado) {
                contexto1.executarRollback();
            }
        }
        System.out.println("Status final do DB: " + doc1.statusDB);


        // Cenário 2: Ativação do Circuit Breaker
        System.out.println("\n\n--- Cenário 2: Ativação do Circuit Breaker (3 Falhas) ---");
        DocumentoFiscal doc2 = new DocumentoFiscal();
        doc2.schemaValido = false; // Falha 1 (V1)
        doc2.certificadoValido = false; // Falha 2 (V2)
        doc2.statusDB = "DUPLICIDADE"; // Simula falha/duplicidade no V4 (Falha 3)
        
        ContextoValidacaoNF contexto2 = new ContextoValidacaoNF();
        v1.validar(doc2, contexto2);
        
        System.out.println("\nStatus final do CB: " + (contexto2.isCircuitBreakerAtivo() ? "ATIVADO" : "DESATIVADO"));
        System.out.println("Total de Falhas no Contexto: " + contexto2.getFalhas());
        // Note que o validador 3 e 5 não serão executados após 3 falhas.
    }
}
