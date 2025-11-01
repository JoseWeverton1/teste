package main;

import java.util.ArrayList;

public class Mochila {
    private int capacidade; // Capacidade máxima da mochila
    private ArrayList<String> itens; // Itens armazenados na mochila

    public Mochila(int capacidade) {
        this.capacidade = capacidade;
        this.itens = new ArrayList<>();
    }

    public boolean adicionarItem(String item) {
        if (itens.size() < capacidade) {
            itens.add(item);
            return true; // Item adicionado com sucesso
        }
        return false; // Mochila cheia, não foi possível adicionar o item
    }

    public int getCapacidade() {
        return capacidade;
    }

    public int getQuantidadeItens() {
        return itens.size();
    }
    
    public ArrayList<String> getItens() {
        return itens; // Retorna a lista de itens
    }
}
