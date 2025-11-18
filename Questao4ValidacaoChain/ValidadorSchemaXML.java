package Questao4ValidacaoChain;

// Implementação Concreta 1
public class ValidadorSchemaXML extends ValidadorNF {
    public ValidadorSchemaXML() { super("1. Schema XML"); }
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacaoNF contexto) {
        simularTimeout(300); // Exemplo de timeout para 300ms
        return doc.schemaValido; 
    }
}