package main;

/**
 * A classe {@code Goiaba} representa uma fruta específica, que é uma goiaba.
 * Esta classe estende {@link Fruta} e inicializa a goiaba com valores específicos
 * para o tipo, valor nutricional e presença de bichos.
 */
public class Goiaba extends Fruta {

    /**
     * Construtor que inicializa uma instância de Goiaba com valores fixos:
     * tipo "Goiaba", valor nutricional 5 e sem bicho.
     */
    public Goiaba() {
        super("Goiaba", 5, false);
    }
}
