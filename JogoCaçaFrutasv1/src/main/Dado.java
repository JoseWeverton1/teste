package main;

import java.util.Random;

/**
 * A classe Dado representa um dado de N faces que pode ser lançado para gerar
 * um número aleatório entre 1 e o número de faces.
 */
public class Dado {
    private int faces;
    private int resultado;

    /**
     * Construtor da classe Dado.
     * 
     * @param faces O número de faces do dado.
     */
    public Dado(int faces) {
        this.faces = faces;
        this.resultado = 0;
    }

    /**
     * Retorna o número de faces do dado.
     * 
     * @return O número de faces do dado.
     */
    public int getFaces() {
        return faces;
    }

    /**
     * Retorna o resultado do último lançamento do dado.
     * 
     * @return O valor gerado no último lançamento do dado.
     */
    public int getResultado() {
        return resultado;
    }

    /**
     * Realiza o lançamento do dado, gerando um número aleatório entre 1 e o 
     * número de faces.
     */
    public void lancar() {
        Random random = new Random();
        this.resultado = random.nextInt(faces) + 1;
    }
}
