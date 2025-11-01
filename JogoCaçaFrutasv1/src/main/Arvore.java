package main;

/**
 * A classe Arvore representa um elemento estático do tipo árvore no jogo.
 * Uma árvore possui um tipo e um tempo para frutificar, além de ocupar uma posição específica no mapa.
 * Esta classe herda de {@link ElementoEstatico}.
 * 
 * @see ElementoEstatico
 */
public class Arvore extends ElementoEstatico {
    private String tipo;
    private int tempoParaFrutificar;

    /**
     * Construtor da classe Arvore.
     * Inicializa a árvore com a posição, o tipo e o tempo para frutificação.
     * 
     * @param posicao a posição da árvore no mapa.
     * @param tipo o tipo da árvore (ex.: "Manga", "Laranja").
     * @param tempoParaFrutificar o tempo que a árvore leva para começar a frutificar.
     */
    public Arvore(Posicao posicao, String tipo, int tempoParaFrutificar) {
        super(posicao);
        this.tipo = tipo;
        this.tempoParaFrutificar = tempoParaFrutificar;
    }

    /**
     * Retorna o tipo da árvore.
     * 
     * @return o tipo da árvore.
     */
    public String getTipo() {
        return this.tipo;
    }

    /**
     * Retorna o tempo restante para a árvore começar a frutificar.
     * 
     * @return o tempo para frutificação.
     */
    public int getTempoParaFrutificar() {
        return this.tempoParaFrutificar;
    }

    /**
     * Retorna o símbolo que representa a árvore no mapa.
     * Neste caso, o símbolo é 'A'.
     * 
     * @return o caractere 'A' que representa a árvore.
     */
    @Override
    public char getSimbolo() {
        return 'A'; 
    }
}
