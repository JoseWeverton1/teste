package main;

/**
 * Representa uma pedra com um peso específico.
 * A classe permite acessar o peso da pedra.
 * 
 */
public class Pedra {
    private int peso;

    /**
     * Construtor da classe Pedra.
     *
     * @param peso O peso da pedra.
     */
    public Pedra(int peso) {
        this.peso = peso; 
    }

    /**
     * Retorna o peso da pedra.
     * 
     * @return O peso da pedra.
     */
    public int getPeso() {
        return peso;
    }
}
