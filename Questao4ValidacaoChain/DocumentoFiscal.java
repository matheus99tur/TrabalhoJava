package Questao4ValidacaoChain;

// DTO para o Documento
public class DocumentoFiscal {
    public boolean schemaValido = true;
    public boolean certificadoValido = true;
    public String statusDB = "PENDENTE";
    public int impostoCalculado = 0;
    public boolean modificado = false; // Indica se o validador 4 modificou o documento
    public String numeroNF = "NF-001";
}