package main;

/**
 * A classe {@code ElementoEstatico} estende {@link Elemento} e representa um elemento
 * estático no sistema. Este elemento possui uma posição, mas seu símbolo é fixo.
 * 
 */
public class ElementoEstatico extends Elemento {

    /**
     * Construtor que inicializa o elemento estático com a posição fornecida.
     * 
     * @param posicao A posição inicial do elemento estático.
     */
    public ElementoEstatico(Posicao posicao) {
        super(posicao); 
    }

    /**
     * {@inheritDoc}
     * 
     * Retorna o símbolo que representa o elemento estático. 
     * Neste caso, o símbolo é sempre 'E'.
     * 
     * @return O símbolo do elemento estático, que é 'E'.
     */
    @Override
    public char getSimbolo() {
        return 'E';
    }
}
