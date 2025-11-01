package main;

/**
 * A classe Amora representa uma fruta específica no jogo, herdando da classe {@link Fruta}.
 * A amora possui um valor nutricional de 7 e não contém bicho.
 * 
 * @see Fruta
 */
public class Amora extends Fruta {
    
    /**
     * Construtor da classe Amora.
     * Inicializa a fruta com o nome "Amora", valor nutricional de 7, e indica que não possui bicho.
     */
    public Amora() {
        super("Amora", 7, false);
    }

}
