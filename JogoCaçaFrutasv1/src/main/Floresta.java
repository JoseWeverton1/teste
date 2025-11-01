package main;

import java.util.List;

/**
 * A classe {@code Floresta} representa um ambiente que contém uma matriz de elementos,
 * além de listas de jogadores, frutas, pedras e árvores. Ela gerencia a dimensão do terreno
 * e fornece métodos para acessar suas propriedades.
 */
public class Floresta {
    
    /** A dimensão da floresta, representando o tamanho do terreno. */
    private int dimensao;

    /** A matriz de elementos que compõem o terreno da floresta. */
    private Elemento[][] terreno;

    /** A lista de jogadores presentes na floresta. */
    private List<Jogador> listaJogadores;

    /** A lista de frutas presentes na floresta. */
    private List<Fruta> listaFrutas;

    /** A lista de pedras presentes na floresta. */
    private List<Pedra> listaPedras;

    /** A lista de árvores presentes na floresta. */
    private List<Arvore> listaArvores;

    /**
     * Construtor que inicializa a floresta com a dimensão e os elementos fornecidos.
     * 
     * @param dimensao A dimensão da floresta.
     * @param terreno A matriz de elementos que compõem o terreno.
     * @param listaJogadores A lista de jogadores na floresta.
     * @param listaFrutas A lista de frutas na floresta.
     * @param listaPedras A lista de pedras na floresta.
     * @param listaArvores A lista de árvores na floresta.
     */
    public Floresta(int dimensao, Elemento[][] terreno, List<Jogador> listaJogadores, List<Fruta> listaFrutas,
                    List<Pedra> listaPedras, List<Arvore> listaArvores) {
        this.dimensao = dimensao; 
        this.terreno = terreno;   
        this.listaJogadores = listaJogadores; 
        this.listaFrutas = listaFrutas;      
        this.listaPedras = listaPedras;       
        this.listaArvores = listaArvores;    
    }

    /**
     * Retorna a dimensão da floresta.
     * 
     * @return A dimensão da floresta.
     */
    public int getDimensao() {
        return dimensao;
    }

    /**
     * Retorna a matriz de elementos que compõem o terreno da floresta.
     * 
     * @return A matriz de elementos do terreno.
     */
    public Elemento[][] getTerreno() {
        return terreno; 
    }

    /**
     * Retorna a lista de jogadores presentes na floresta.
     * 
     * @return A lista de jogadores.
     */
    public List<Jogador> getListaJogadores() {
        return listaJogadores;
    }

    /**
     * Retorna a lista de frutas presentes na floresta.
     * 
     * @return A lista de frutas.
     */
    public List<Fruta> getListaFrutas() {
        return listaFrutas;
    }

    /**
     * Retorna a lista de pedras presentes na floresta.
     * 
     * @return A lista de pedras.
     */
    public List<Pedra> getListaPedras() {
        return listaPedras;
    }

    /**
     * Retorna a lista de árvores presentes na floresta.
     * 
     * @return A lista de árvores.
     */
    public List<Arvore> getListaArvores() {
        return listaArvores;
    }

    /**
     * Retorna a dimensão da floresta (tamanho).
     * 
     * @return A dimensão da floresta.
     */
    public int getTamanho() {
    	return dimensao;
    }
}
