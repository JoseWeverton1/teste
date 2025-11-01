package main;

/**
 * A classe {@code Grama} representa um tipo de grama em um ambiente. 
 * Ela contém informações sobre o tipo de grama.
 */
public class Grama {
    
    /** O tipo da grama. */
    private String tipo;

    /**
     * Construtor que inicializa a grama com um tipo específico.
     * 
     * @param tipo O tipo de grama.
     */
    public Grama(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Retorna o tipo da grama.
     * 
     * @return O tipo da grama.
     */
    public String getTipo() {
        return tipo;
    }
}
