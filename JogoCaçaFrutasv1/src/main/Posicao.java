package main;

/**
 * Representa uma posição em um plano bidimensional, definida por coordenadas x e y.
 * A classe permite acessar e modificar essas coordenadas, além de verificar a
 * adjacência entre duas posições.
 * 
 */
public class Posicao {
    private int x;
    private int y;

    /**
     * Construtor da classe Posicao.
     *
     * @param x A coordenada x da posição.
     * @param y A coordenada y da posição.
     */
    public Posicao(int x, int y) {
        this.x = x; 
        this.y = y; 
    }

    /**
     * Retorna a coordenada x da posição.
     * 
     * @return A coordenada x.
     */
    public int getX() {
        return x;
    }

    /**
     * Retorna a coordenada y da posição.
     * 
     * @return A coordenada y.
     */
    public int getY() {
        return y; 
    }

    /**
     * Define a coordenada x da posição.
     * 
     * @param x A nova coordenada x.
     */
    public void setX(int x) {
        this.x = x; 
    }

    /**
     * Define a coordenada y da posição.
     * 
     * @param y A nova coordenada y.
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Compara esta posição com outra para verificar se são iguais.
     * 
     * @param obj O objeto a ser comparado.
     * @return true se as posições forem iguais, false caso contrário.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; 
        if (obj == null || getClass() != obj.getClass()) return false; 

        Posicao outro = (Posicao) obj;
        return x == outro.x && y == outro.y;
    }

    /**
     * Verifica se esta posição é adjacente a outra.
     * 
     * @param outro A outra posição.
     * @return true se as posições forem adjacentes, false caso contrário.
     */
    public boolean adjacente(Posicao outro) {
        return (Math.abs(this.x - outro.x) == 1 && this.y == outro.y) ||
               (Math.abs(this.y - outro.y) == 1 && this.x == outro.x);
    }
}
