package Questao4ValidacaoChain;
// Implementação Concreta 2
public class ValidadorCertificadoDigital extends ValidadorNF {
    public ValidadorCertificadoDigital() { super("2. Certificado Digital"); }
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacaoNF contexto) {
        simularTimeout(400); // Exemplo de timeout para 400ms
        return doc.certificadoValido;
    }
}
