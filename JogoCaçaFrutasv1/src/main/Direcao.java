package main;

/**
 * A classe Direcao define as direções possíveis (CIMA, BAIXO, ESQUERDA, DIREITA)
 * para movimento no jogo.
 */
public class Direcao {
    
    /**
     * Enumeração que define as quatro direções possíveis.
     */
    public enum DirecaoEnum {
        CIMA, BAIXO, ESQUERDA, DIREITA
    }

    private DirecaoEnum direcao;

    /**
     * Construtor da classe Direcao.
     * 
     * @param direcao A direção inicial.
     */
    public Direcao(DirecaoEnum direcao) {
        this.direcao = direcao;
    }

    /**
     * Retorna a direção atual.
     * 
     * @return A direção atual.
     */
    public DirecaoEnum getDirecao() {
        return direcao;
    }

    /**
     * Define a direção.
     * 
     * @param direcao A nova direção.
     */
    public void setDirecao(DirecaoEnum direcao) {
        this.direcao = direcao;
    }

    /**
     * Retorna uma representação em string da direção.
     * 
     * @return Uma string com a direção atual.
     */
    @Override
    public String toString() {
        return "Direção: " + direcao.name();
    }
}
