package main;
import java.util.Scanner;

/**
 * A classe ControleJogo gerencia o fluxo de turnos, movimentos dos jogadores e 
 * as condições de vitória no jogo. Também controla o lançamento de dados, a movimentação 
 * dos jogadores no tabuleiro e a resolução de conflitos entre jogadores.
 */
public class ControleJogo {
    private int pontosDado;
    private Jogo jogoAtual;
    private Jogador turnoAtual;
    private int indiceJogadorAtual;

    /**
     * Construtor da classe ControleJogo.
     * 
     * @param jogo O objeto Jogo que representa a partida atual.
     */
    public ControleJogo(Jogo jogo) {
        this.jogoAtual = jogo;
        this.indiceJogadorAtual = 0;
    }

    /**
     * Inicia o turno do jogador atual, lançando o dado e resolvendo o movimento.
     * Também verifica as condições de vitória do jogador atual após o movimento.
     */
    public void iniciarTurno() {
        this.turnoAtual = jogoAtual.getJogadores().get(indiceJogadorAtual);
        this.pontosDado = lancarDado();
        resolverMovimento(turnoAtual, pontosDado, jogoAtual.getFloresta()); 

        if (!verificarCondicoesVitoria(turnoAtual)) {
            passarTurno();
        }
    }

    /**
     * Resolve o movimento do jogador no tabuleiro, com base na quantidade de pontos
     * obtidos no dado. O jogador escolhe a direção do movimento até que seus pontos
     * de movimento acabem ou ele atinja os limites do tabuleiro.
     * 
     * @param jogador O jogador que está realizando o movimento.
     * @param pontosMovimento A quantidade de pontos de movimento disponíveis.
     * @param floresta O objeto Floresta que representa o tabuleiro do jogo.
     */
    public void resolverMovimento(Jogador jogador, int pontosMovimento, Floresta floresta) {
        Scanner scanner = new Scanner(System.in);
        Posicao posicaoAtual = jogador.getPosicao();
        int movimentosRestantes = pontosMovimento;
        int tamanhoFloresta = floresta.getTamanho();

        while (movimentosRestantes > 0) {
            System.out.println("Você tem " + movimentosRestantes + " pontos de movimento.");
            System.out.println("Escolha a direção para mover:");
            System.out.println("1 - Cima");
            System.out.println("2 - Baixo");
            System.out.println("3 - Esquerda");
            System.out.println("4 - Direita");
            
            int direcaoEscolhida = scanner.nextInt();
            
            switch (direcaoEscolhida) {
                case 1:
                    // Move para cima se não estiver fora dos limites
                    if (posicaoAtual.getY() > 0) {
                        posicaoAtual.setY(posicaoAtual.getY() - 1);
                        movimentosRestantes--;
                    } else {
                        System.out.println("Movimento inválido, fora dos limites.");
                    }
                    break;
                case 2:
                    // Move para baixo se não estiver fora dos limites
                    if (posicaoAtual.getY() < tamanhoFloresta - 1) {
                        posicaoAtual.setY(posicaoAtual.getY() + 1);
                        movimentosRestantes--;
                    } else {
                        System.out.println("Movimento inválido, fora dos limites.");
                    }
                    break;
                case 3:
                    // Move para a esquerda se não estiver fora dos limites
                    if (posicaoAtual.getX() > 0) {
                        posicaoAtual.setX(posicaoAtual.getX() - 1);
                        movimentosRestantes--;
                    } else {
                        System.out.println("Movimento inválido, fora dos limites.");
                    }
                    break;
                case 4:
                    // Move para a direita se não estiver fora dos limites
                    if (posicaoAtual.getX() < tamanhoFloresta - 1) {
                        posicaoAtual.setX(posicaoAtual.getX() + 1);
                        movimentosRestantes--;
                    } else {
                        System.out.println("Movimento inválido, fora dos limites.");
                    }
                    break;
                default:
                    System.out.println("Direção inválida, tente novamente.");
            }

            // Atualiza a posição do jogador
            jogador.setPosicao(posicaoAtual);
            System.out.println("Nova posição: (" + posicaoAtual.getX() + ", " + posicaoAtual.getY() + ")");
        }
        scanner.close();
    }

    /**
     * Verifica se o jogador atingiu as condições de vitória.
     * 
     * @param jogador O jogador que está sendo verificado.
     * @return true se o jogador venceu, false caso contrário.
     */
    public boolean verificarCondicoesVitoria(Jogador jogador) {
        if (jogador.getPontos() >= jogoAtual.getPontosParaVitoria()) {
            System.out.println("Jogador " + jogador.getNome() + " venceu!");
            return true;
        }
        return false;
    }

    /**
     * Realiza um conflito entre dois jogadores. O jogador com maior força ganha 
     * e recebe um ponto.
     * 
     * @param atacante O jogador que inicia o conflito.
     * @param defensor O jogador que está sendo atacado.
     */
    public void realizarConflito(Jogador atacante, Jogador defensor) {
        if (atacante.getForca() > defensor.getForca()) {
            System.out.println(atacante.getNome() + " ganhou o conflito contra " + defensor.getNome());
            atacante.adicionarPontos(1);
        } else {
            System.out.println(defensor.getNome() + " ganhou o conflito contra " + atacante.getNome());
            defensor.adicionarPontos(1); 
        }
    }

    /**
     * Passa o turno para o próximo jogador, atualizando o índice do jogador atual.
     */
    public void passarTurno() {
        indiceJogadorAtual = (indiceJogadorAtual + 1) % jogoAtual.getJogadores().size();
    }

    /**
     * Lança o dado, gerando um número aleatório entre 1 e 6.
     * 
     * @return O valor do dado lançado.
     */
    private int lancarDado() {
        return (int)(Math.random() * 6) + 1;
    }
}
