package Questao3UsinaState;

// Interface de Estado
/**
 * [Design Pattern: State - Interface]
 * Define a interface comum para todos os estados.
 */
public interface EstadoUsina {
    void setContexto(UsinaNuclear usina);
    void operar();
    void verificarTransicoes(DadosOperacionais dados);
}