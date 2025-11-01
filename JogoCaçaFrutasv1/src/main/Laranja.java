package main;

/**
 * Representa uma fruta do tipo Laranja, que é uma subclasse de Fruta.
 * A Laranja possui características específicas definidas no seu construtor.
 * 
 */
public class Laranja extends Fruta {
    
    /**
     * Construtor da classe Laranja. Inicializa a fruta com
     * nome "Laranja", um valor de 5 e a propriedade de 
     * ser comestível como falsa.
     */
    public Laranja() {
        super("Laranja", 5, false);
    }

}
