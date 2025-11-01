package main;

/**
 * A classe {@code Fruta} representa uma fruta com um tipo, valor nutricional e uma 
 * indicação de presença de bichos. Ela fornece métodos para acessar suas propriedades.
 * 
 * <p>Esta classe é útil para representar diferentes tipos de frutas em um jogo ou sistema
 * que envolve coleta e alimentação.</p>
 */
public class Fruta {
    
    /** O tipo da fruta (ex.: maçã, banana). */
    private String tipo;

    /** O valor nutricional da fruta. */
    private int valorNutricional;

    /** Indica se a fruta possui bicho. */
    private boolean temBicho;

    /**
     * Construtor que inicializa a fruta com o tipo, valor nutricional e presença de bichos.
     * 
     * @param tipo O tipo da fruta.
     * @param valorNutricional O valor nutricional da fruta.
     * @param temBicho {@code true} se a fruta tem bicho, {@code false} caso contrário.
     */
    public Fruta(String tipo, int valorNutricional, boolean temBicho) {
        this.tipo = tipo;                 
        this.valorNutricional = valorNutricional;
        this.temBicho = temBicho;       
    }

    /**
     * Retorna o tipo da fruta.
     * 
     * @return O tipo da fruta.
     */
    public String getTipo() {
        return tipo; 
    }

    /**
     * Retorna o valor nutricional da fruta.
     * 
     * @return O valor nutricional da fruta.
     */
    public int getValorNutricional() {
        return valorNutricional;
    }

    /**
     * Indica se a fruta tem bicho.
     * 
     * @return {@code true} se a fruta tem bicho, {@code false} caso contrário.
     */
    public boolean isTemBicho() {
        return temBicho;
    }
}
