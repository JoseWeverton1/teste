package main;

/**
 * Representa um movimento no jogo, incluindo pontos, direção e custo.
 * A classe armazena informações sobre o movimento realizado pelo jogador.
 * 
 */
public class Movimento {
    private int pontos;
    private int custo;
    private Direcao direcao;

    /**
     * Construtor da classe Movimento.
     *
     * @param pontos O número de pontos associados a este movimento.
     * @param direcao A direção em que o movimento é realizado.
     * @param custo O custo do movimento em termos de recursos.
     */
    public Movimento(int pontos, Direcao direcao, int custo) {
        this.pontos = pontos; 
        this.direcao = direcao; 
        this.custo = custo; 
    }

    /**
     * Retorna o número de pontos do movimento.
     * 
     * @return O número de pontos.
     */
    public int getPontos() {
        return pontos;
    }

    /**
     * Define o número de pontos do movimento.
     * 
     * @param pontos O novo número de pontos.
     */
    public void setPontos(int pontos) {
        this.pontos = pontos; 
    }

    /**
     * Retorna a direção do movimento.
     * 
     * @return A direção do movimento.
     */
    public Direcao getDirecao() {
        return direcao; 
    }

    /**
     * Define a direção do movimento.
     * 
     * @param direcao A nova direção do movimento.
     */
    public void setDirecao(Direcao direcao) {
        this.direcao = direcao;
    }

    /**
     * Retorna o custo do movimento.
     * 
     * @return O custo do movimento.
     */
    public int getCusto() {
        return custo;
    }

    /**
     * Define o custo do movimento.
     * 
     * @param custo O novo custo do movimento.
     */
    public void setCusto(int custo) {
        this.custo = custo;
    }
}
