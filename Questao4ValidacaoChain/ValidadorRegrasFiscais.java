package Questao4ValidacaoChain;

// Implementação Concreta 3 (Condicional)
public class ValidadorRegrasFiscais extends ValidadorNF {
    public ValidadorRegrasFiscais() { super("3. Regras Fiscais"); }
    
    // [Restrição: Deve ser executado apenas se os anteriores passarem]
    // A lógica de encadeamento no ValidadorNF.validar já garante isso.
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacaoNF contexto) {
        simularTimeout(350);
        // Simulação de cálculo de imposto
        doc.impostoCalculado = 1500;
        return true; 
    }
}
