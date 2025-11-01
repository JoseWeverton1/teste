package main;

/**
 * A classe {@code ElementoDinamico} estende {@link Elemento} e representa um elemento
 * dinâmico com energia. Além de possuir uma posição e um símbolo, este elemento também 
 * possui um valor de energia, que pode ser acessado e modificado.
 * 
 */
public class ElementoDinamico extends Elemento {

    /** A energia associada ao elemento dinâmico. */
    private int energia;

    /**
     * Construtor que inicializa o elemento dinâmico com o símbolo, posição e energia fornecidos.
     * 
     * @param simbolo O símbolo que representa o elemento dinâmico.
     * @param posicao A posição inicial do elemento dinâmico.
     * @param energia A quantidade inicial de energia do elemento dinâmico.
     */
    public ElementoDinamico(char simbolo, Posicao posicao, int energia) {
        super(posicao); 
        this.energia = energia;
    }

    /**
     * Retorna a quantidade atual de energia do elemento dinâmico.
     * 
     * @return A energia atual do elemento.
     */
    public int getEnergia() {
        return energia;
    }

    /**
     * Define uma nova quantidade de energia para o elemento dinâmico.
     * 
     * @param energia A nova quantidade de energia.
     */
    public void setEnergia(int energia) {
        this.energia = energia;
    }

    /**
     * {@inheritDoc}
     * 
     * Retorna o símbolo que representa o elemento dinâmico. 
     * Este método sobrescreve o método da classe {@link Elemento}.
     * 
     * @return O símbolo do elemento dinâmico.
     */
    @Override
    public char getSimbolo() {
        return super.simbolo;
    }
}
