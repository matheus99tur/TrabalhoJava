package Questao4ValidacaoChain;

// Validador com Rollback (Transacional)
/**
 * Interface de marcação para validadores que modificam o documento e precisam de rollback.
 */
public interface IValidadorTransacional {
    void fazerRollback(DocumentoFiscal doc);
}