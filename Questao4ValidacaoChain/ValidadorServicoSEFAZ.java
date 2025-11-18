package Questao4ValidacaoChain;

// Implementação Concreta 5 (Condicional)
public class ValidadorServicoSEFAZ extends ValidadorNF {
    public ValidadorServicoSEFAZ() { super("5. Serviço SEFAZ"); }
    
    // [Restrição: Deve ser executado apenas se os anteriores passarem]
    // A lógica de encadeamento no ValidadorNF.validar já garante isso.
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacaoNF contexto) {
        simularTimeout(800);
        // Simulação de chamada externa
        return false; // Simula FALHA na SEFAZ para forçar o rollback no Cenário 1
    }
}
