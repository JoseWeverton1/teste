package main;

import java.util.List;

/**
 * A classe {@code Jogo} representa uma partida em um ambiente de floresta, envolvendo jogadores 
 * que competem por frutas de ouro e pontos. A classe gerencia a floresta, os jogadores, o número
 * de frutas de ouro, a rodada atual e o vencedor do jogo.
 */
public class Jogo {

    /** A floresta onde o jogo acontece. */
    private Floresta floresta;

    /** A lista de jogadores participantes do jogo. */
    private List<Jogador> jogadores;

    /** O número de frutas de ouro disponíveis no jogo. */
    private int frutasOuro; 

    /** O número da rodada atual do jogo. */
    private int rodadaAtual; 

    /** O jogador que venceu o jogo, se houver um. */
    private Jogador vencedor;

    /** O número de pontos necessários para vencer o jogo. */
    private int pontosParaVitoria;

    /**
     * Construtor que inicializa o jogo com a floresta, jogadores, número de frutas de ouro e pontos
     * necessários para vitória.
     * 
     * @param floresta A floresta onde o jogo ocorre.
     * @param jogadores A lista de jogadores participantes.
     * @param frutasOuro O número inicial de frutas de ouro.
     * @param pontosParaVitoria O número de pontos necessários para vencer o jogo.
     */
    public Jogo(Floresta floresta, List<Jogador> jogadores, int frutasOuro, int pontosParaVitoria) {
        this.floresta = floresta;
        this.jogadores = jogadores;
        this.frutasOuro = frutasOuro;
        this.rodadaAtual = 0;
        this.vencedor = null; 
        this.pontosParaVitoria = pontosParaVitoria;
    }

    /**
     * Retorna a floresta onde o jogo ocorre.
     * 
     * @return A floresta do jogo.
     */
    public Floresta getFloresta() {
        return floresta; 
    }

    /**
     * Retorna a lista de jogadores participantes do jogo.
     * 
     * @return A lista de jogadores.
     */
    public List<Jogador> getJogadores() {
        return jogadores;
    }

    /**
     * Retorna o número de frutas de ouro disponíveis no jogo.
     * 
     * @return O número de frutas de ouro.
     */
    public int getFrutasOuro() {
        return frutasOuro;
    }

    /**
     * Retorna o número da rodada atual do jogo.
     * 
     * @return O número da rodada atual.
     */
    public int getRodadaAtual() {
        return rodadaAtual; 
    }

    /**
     * Retorna o jogador que venceu o jogo, se houver um.
     * 
     * @return O jogador vencedor ou {@code null} se ainda não houver vencedor.
     */
    public Jogador getVencedor() {
        return vencedor; 
    }

    /**
     * Avança para a próxima rodada do jogo.
     */
    public void proximaRodada() {
        rodadaAtual++;
    }

    /**
     * Define o jogador vencedor do jogo.
     * 
     * @param vencedor O jogador que venceu o jogo.
     */
    public void setVencedor(Jogador vencedor) {
        this.vencedor = vencedor; 
    }

    /**
     * Retorna o tamanho do tabuleiro (floresta).
     * 
     * @return O tamanho do tabuleiro.
     */
    public int getTamanhoTabuleiro() {
        return floresta.getTamanho();
    }

    /**
     * Retorna o número de pontos necessários para vencer o jogo.
     * 
     * @return Os pontos necessários para vitória.
     */
    public int getPontosParaVitoria() {
        return pontosParaVitoria;
    }

    /**
     * Define o número de frutas de ouro disponíveis no jogo.
     * 
     * @param frutasOuro O novo número de frutas de ouro.
     * @throws IllegalArgumentException Se o número de frutas de ouro for negativo.
     */
    public void setFrutasOuro(int frutasOuro) {
        if (frutasOuro < 0) {
            throw new IllegalArgumentException("Número de frutas de ouro não pode ser negativo.");
        }
        this.frutasOuro = frutasOuro; 
    }
}
