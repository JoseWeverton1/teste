package main;

/**
 * A classe Coco representa uma fruta do tipo coco no jogo.
 * Esta fruta tem um valor nutricional de 8 e não está bichada.
 * Esta classe herda de {@link Fruta}.
 * 
 * @see Fruta
 */
public class Coco extends Fruta {
    
    /**
     * Construtor da classe Coco.
     * Inicializa a fruta do tipo coco com valor nutricional 8 e sem bicho.
     */
    public Coco() {
        super("Coco", 8, false);
    }
}