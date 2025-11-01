package main;

/**
 * A classe {@code Elemento} representa um elemento com um símbolo e uma posição.
 * Esta classe contém métodos para obter e definir a posição e o símbolo do elemento.
 * 
 */
public class Elemento {

    /** O símbolo que representa o elemento. */
    protected char simbolo;

    /** A posição do elemento. */
    protected Posicao posicao;

    /**
     * Construtor que inicializa o elemento com a posição fornecida.
     * 
     * @param posicao A posição inicial do elemento.
     */
    public Elemento(Posicao posicao) {
        this.posicao = posicao;
    }

    /**
     * Retorna a posição atual do elemento.
     * 
     * @return A posição atual do elemento.
     */
    public Posicao getPosicao() {
        return posicao;
    }

    /**
     * Define uma nova posição para o elemento.
     * 
     * @param posicao A nova posição do elemento.
     */
    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    /**
     * Retorna o símbolo que representa o elemento.
     * 
     * @return O símbolo do elemento.
     */
    public char getSimbolo() {
        return simbolo; 
    }
}
