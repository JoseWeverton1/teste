package main;

/**
 * A classe Abacate representa uma fruta específica no jogo, herdando da classe {@link Fruta}.
 * Um abacate possui o valor nutricional de 15 e não contém bicho.
 * 
 * @see Fruta
 */
public class Abacate extends Fruta {
    
    /**
     * Construtor da classe Abacate.
     * Inicializa a fruta com o nome "Abacate", valor nutricional de 15, e indica que não possui bicho.
     */
    public Abacate() {
        super("Abacate", 15, false);
        System.out.println("JDK Version: " + System.getProperty("java.version"));
    }

}
