package Questao4ValidacaoChain;
// Implementação Concreta 4 (Transacional)
public class ValidadorBD extends ValidadorNF implements IValidadorTransacional {
    public ValidadorBD() { super("4. Banco de Dados"); }
    
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacaoNF contexto) {
        simularTimeout(150);
        // Simulação de inserção no DB (modificação)
        if (doc.statusDB.equals("PENDENTE")) {
            doc.statusDB = "INSERIDO";
            doc.modificado = true;
            System.out.println("DB: Documento " + doc.numeroNF + " INSERIDO.");
            
            // [Requisito: Rollback da inserção se validações subsequentes falharem]
            // Registra a ação de compensação no contexto, que só será chamada se houver falha posterior
            contexto.registrarRollback(() -> fazerRollback(doc));
            return true;
        }
        return false; // Simulação de duplicidade
    }
    
    @Override
    public void fazerRollback(DocumentoFiscal doc) {
        // Ação de compensação: Excluir o que foi inserido
        if (doc.modificado) {
            doc.statusDB = "EXCLUIDO";
            doc.modificado = false;
            System.out.println("DB: Documento " + doc.numeroNF + " EXCLUÍDO (ROLLBACK).");
        }
    }
}