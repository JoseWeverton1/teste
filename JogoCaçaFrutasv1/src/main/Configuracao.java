package main;

/**
 * A classe Configuracao representa as configurações do jogo, 
 * incluindo a dimensão da floresta, o número de elementos como pedras e frutas, 
 * e outros parâmetros relacionados à configuração inicial do jogo.
 */
public class Configuracao {
    private int dimensao;
    private int pedras;
    private int maracuja;
    private int laranja;
    private int coco;
    private int amora;
    private int goiaba;
    private int acerola;
    private int abacate;
    private int bichadas;
    private int mochila;

    /**
     * Construtor para a classe Configuracao.
     * 
     * @param dimensao O tamanho da floresta em termos de dimensão (m x m).
     * @param pedras O número de pedras a serem colocadas no mapa.
     * @param maracuja O número de frutas maracujá a serem colocadas no mapa.
     * @param laranja O número de frutas laranja a serem colocadas no mapa.
     * @param coco O número de frutas coco a serem colocadas no mapa.
     * @param amora O número de frutas amora a serem colocadas no mapa.
     * @param goiaba O número de frutas goiaba a serem colocadas no mapa.
     * @param acerola O número de frutas acerola a serem colocadas no mapa.
     * @param abacate O número de frutas abacate a serem colocadas no mapa.
     * @param bichadas A porcentagem de frutas que estarão bichadas.
     * @param mochila A capacidade da mochila dos jogadores.
     */
    public Configuracao(int dimensao, int pedras, int maracuja, 
            int laranja, int coco, int amora, int goiaba, int acerola, 
            int abacate, int bichadas, int mochila) 
    {
        this.dimensao = dimensao;
        this.pedras = pedras;
        this.maracuja = maracuja;
        this.laranja = laranja;
        this.coco = coco;
        this.amora = amora;
        this.goiaba = goiaba;
        this.acerola = acerola;
        this.abacate = abacate;
        this.bichadas = bichadas;
        this.mochila = mochila;
    }

    /** 
     * Retorna a dimensão da floresta.
     * @return A dimensão da floresta.
     */
    public int getDimensao() {
        return dimensao;
    }

    /** 
     * Retorna o número de pedras no jogo.
     * @return O número de pedras.
     */
    public int getPedras() {
        return pedras;
    }

    /** 
     * Retorna o número de frutas maracujá.
     * @return O número de maracujás.
     */
    public int getMaracuja(){
        return maracuja;
    }

    /** 
     * Retorna o número de frutas laranja.
     * @return O número de laranjas.
     */
    public int getLaranja(){
        return laranja;
    }

    /** 
     * Retorna o número de frutas coco.
     * @return O número de cocos.
     */
    public int getCoco(){
        return coco;
    }

    /** 
     * Retorna o número de frutas amora.
     * @return O número de amoras.
     */
    public int getAmora(){
        return amora;
    }

    /** 
     * Retorna o número de frutas goiaba.
     * @return O número de goiabas.
     */
    public int getGoiaba(){
        return goiaba;
    }

    /** 
     * Retorna o número de frutas acerola.
     * @return O número de acerolas.
     */
    public int getAcerola(){
        return acerola;
    }

    /** 
     * Retorna o número de frutas abacate.
     * @return O número de abacates.
     */
    public int getAbacate(){
        return abacate;
    }

    /** 
     * Retorna a porcentagem de frutas bichadas.
     * @return A porcentagem de frutas bichadas.
     */
    public int getBichadas(){
        return bichadas;
    }

    /** 
     * Retorna a capacidade da mochila do jogador.
     * @return A capacidade da mochila.
     */
    public int getMochila(){
        return mochila;
    }
}
