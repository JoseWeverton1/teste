package main;

import java.util.ArrayList;
import java.util.List;

/**
 * A classe {@code Jogador} representa um jogador em um ambiente de jogo. 
 * Cada jogador possui um nome, posição, força, pontos de movimento, uma mochila 
 * para armazenar frutas e pontos acumulados.
 */
public class Jogador {
    
    /** O nome do jogador. */
    private String nome;

    /** A posição atual do jogador no ambiente. */
    private Posicao posicao;

    /** Os pontos de movimento disponíveis para o jogador. */
    private int pontosDeMovimento;

    /** A força do jogador, calculada com base nas frutas na mochila. */
    private int forca;

    /** A mochila do jogador, contendo frutas coletadas. */
    private List<Fruta> mochila;

    /** Os pontos acumulados pelo jogador. */
    private int pontos;

    /**
     * Construtor que inicializa o jogador com um nome e uma posição.
     * 
     * @param nome O nome do jogador.
     * @param posicao A posição inicial do jogador.
     */
    public Jogador(String nome, Posicao posicao) {
        this.nome = nome; 
        this.posicao = posicao; 
        this.pontosDeMovimento = 0;
        this.forca = 0; 
        this.mochila = new ArrayList<>(); 
        this.pontos = 0;
    }

    /**
     * Retorna a força do jogador.
     * 
     * @return A força do jogador.
     */
    public int getForca() {
        return forca;
    }

    /**
     * Retorna o nome do jogador.
     * 
     * @return O nome do jogador.
     */
    public String getNome() {
        return nome; 
    }

    /**
     * Retorna a posição atual do jogador.
     * 
     * @return A posição do jogador.
     */
    public Posicao getPosicao() {
        return posicao; 
    }

    /**
     * Define uma nova posição para o jogador.
     * 
     * @param posicao A nova posição do jogador.
     */
    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    /**
     * Retorna a mochila do jogador, contendo as frutas coletadas.
     * 
     * @return A lista de frutas na mochila.
     */
    public List<Fruta> getMochila() {
        return mochila; 
    }

    /**
     * Define os pontos de movimento do jogador.
     * 
     * @param pontos O novo valor dos pontos de movimento.
     */
    public void setPontosDeMovimento(int pontos) {
        this.pontosDeMovimento = pontos; 
    }

    /**
     * Retorna os pontos de movimento do jogador.
     * 
     * @return Os pontos de movimento do jogador.
     */
    public int getPontosDeMovimento() {
        return pontosDeMovimento; 
    }

    /**
     * Retorna os pontos acumulados pelo jogador.
     * 
     * @return Os pontos do jogador.
     */
    public int getPontos() {
        return pontos;
    }

    /**
     * Adiciona uma fruta à mochila do jogador.
     * 
     * @param fruta A fruta a ser adicionada.
     */
    public void adicionarFrutas(Fruta fruta) {
        mochila.add(fruta); 
    }

    /**
     * Remove uma fruta da mochila do jogador.
     * 
     * @param fruta A fruta a ser removida.
     */
    public void removerFrutas(Fruta fruta) {
        mochila.remove(fruta); 
    }

    /**
     * Move o jogador na direção especificada, alterando sua posição.
     * 
     * @param direcao A direção para a qual o jogador deve se mover.
     */
    public void mover(Direcao direcao) {
        int x = posicao.getX(); 
        int y = posicao.getY(); 

        Direcao.DirecaoEnum direcaoEnum = direcao.getDirecao(); 

        switch (direcaoEnum) {
            case CIMA: 
                y -= 1;
                break;
            case BAIXO: 
                y += 1;
                break;
            case ESQUERDA: 
                x -= 1;
                break;
            case DIREITA: 
                x += 1;
                break;
            default:
                System.out.println("Direção inválida");
                return;
        }

        posicao.setX(x);
        posicao.setY(y); 
    }

    /**
     * Calcula a força do jogador com base no valor nutricional das frutas na mochila.
     */
    public void calcularForca() {
        forca = 0;
        for (Fruta fruta : mochila) {
            forca += fruta.getValorNutricional();
        }
    }

    /**
     * Adiciona pontos ao jogador, considerando a força atual.
     * 
     * @param pontos A quantidade de pontos a ser adicionada.
     */
    public void adicionarPontos(int pontos) {
        this.pontos += pontos + forca;
    }
}
