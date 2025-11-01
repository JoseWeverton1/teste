package main;

/**
 * A classe Acerola representa uma fruta específica no jogo, herdando da classe {@link Fruta}.
 * Uma acerola possui o valor nutricional de 10 e não contém bicho.
 * 
 * @see Fruta
 */
public class Acerola extends Fruta {
    
    /**
     * Construtor da classe Acerola.
     * Inicializa a fruta com o nome "Acerola", valor nutricional de 10, e indica que não possui bicho.
     */
    public Acerola() {
        super("Acerola", 10, false);
    }

}
