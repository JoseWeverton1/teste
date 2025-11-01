/**
 * Pacote principal do jogo, contendo as classes responsáveis pela interface, lógica e
 * controle do fluxo do jogo.
 */
package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Random;
import java.awt.event.ActionEvent;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

/**
 * Classe principal do jogo, que gerencia a interface gráfica, jogadores, ações e configurações do jogo.
 * Estende JFrame para exibir a interface do jogo.
 */
public class Principal extends JFrame {
    private TelaConfiguracoes telaConfiguracoes;
    private TelaInicial telaInicial;
    private String[][] mapa;
    private JLabel[][] labelsMapa;
    private JLabel labelRodada;
    private String mapaSelecionado;

    private String jogador1;
    private String jogador2;
    
    private int forçaJogador1;
    private int forçaJogador2;
    private int forçaTemporariaJogador1 = forçaJogador1;
    private int forçaTemporariaJogador2 = forçaJogador2;
    
    private ArrayList<String> mochilaJogador1;
    private ArrayList<String> mochilaJogador2;
    private JButton botaoMochilaJogador1;
    private JButton botaoMochilaJogador2;
    
    private boolean pularProximaRodadaJogador1 = false;
    private boolean pularProximaRodadaJogador2 = false;
    private boolean podeMoverJogador = true; 

    private ArrayList<String> frutasColetadas;
    private int rodadaAtual = 1;
    private int frutaOuro = 0;
    private int frutaOuro1 = 0;
    private int frutaOuro2 = 0;
    private int totalFrutasOuro;

    private ArrayList<Point> posicoesCocoColetados = new ArrayList<>();
    private ArrayList<Point> posicoesAmoraColetados = new ArrayList<>();
    private ArrayList<Point> posicoesAcerolaColetados = new ArrayList<>();
    private ArrayList<Point> posicoesAbacateColetados = new ArrayList<>();
    private ArrayList<Point> posicoesLaranjaColetados = new ArrayList<>();
    private ArrayList<Point> posicoesGoiabaColetados = new ArrayList<>();
    private ArrayList<Point> posicoesMaracujaColetados = new ArrayList<>();

    private Random random;

    private boolean efeitoCocoProximaRodadaJogador1 = false;
    private boolean efeitoCocoProximaRodadaJogador2 = false;
    private boolean efeitoAbacateJogador1 = false;
    private boolean efeitoAbacateJogador2 = false;
    private boolean efeitoAntidotoJogador1 = false;
    private boolean efeitoAntidotoJogador2 = false;

    private BufferedImage imagemJogador1;
    private BufferedImage imagemJogador2;
    private ImageIcon vazioIcon;
    private BufferedImage imagemExtra; 
    private Clip musicaFundo;
    private Clip somClique;

    private int posXJogador1 = 0;
    private int posYJogador1 = 0;
    private int posXJogador2;
    private int posYJogador2;

    private int movimentosRestantesJogador1 = 0;
    private int movimentosRestantesJogador2 = 0;
    private JLabel labelMovimentosRestantes;
    private boolean jogador1Ativo = true;

    private int gridCols = 4;
    private int gridRows = 4;
    private int cellWidth;
    private int cellHeight;

    private JButton botaoLancarDado;
    private JButton botaoFinalizarTurno;

    /**
     * Construtor da classe Principal.
     *
     * @param jogador1 Nome do jogador 1
     * @param jogador2 Nome do jogador 2
     * @param mapaSelecionado Nome do mapa selecionado para o jogo
     * @param telaConfiguracoes Tela de configurações do jogo
     * @param telaInicial Tela inicial do jogo
     */
    
    public Principal(String jogador1, String jogador2, String mapaSelecionado, TelaConfiguracoes telaConfiguracoes, TelaInicial telaInicial) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.mapaSelecionado = mapaSelecionado;
        this.telaConfiguracoes = telaConfiguracoes;
        this.telaInicial = telaInicial;
        
        this.labelsMapa = telaConfiguracoes.getLabelsMapa(); 
        mochilaJogador1 = new ArrayList<>(); 
        mochilaJogador2 = new ArrayList<>();

        pararMusicaDeFundo();
        carregarImagensJogadores();
        carregarImagemExtra();

        setTitle("Jogo");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        carregarMapa();
        JPanel painelMapa = mostrarMapa();
        if (painelMapa != null) {
            add(painelMapa, BorderLayout.CENTER);
        }
        
        this.mapa = telaConfiguracoes.getMapa();

        posXJogador2 = gridCols - 1;
        posYJogador2 = gridRows - 1;
        
        frutasColetadas = new ArrayList<>();

        // Cria um painel para os botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER)); // Define o layout como FlowLayout
        
        
        labelRodada = new JLabel("Rodada atual: " + rodadaAtual);
        labelRodada.setFont(new Font("Arial", Font.BOLD, 16));
        painelBotoes.add(labelRodada);
        
        // Cria e adiciona o JLabel para mostrar movimentos restantes
        labelMovimentosRestantes = new JLabel("   Resta: " + movimentosRestantesJogador1 + "   ");
        labelMovimentosRestantes.setFont(new Font("Arial", Font.BOLD, 16));
        painelBotoes.add(labelMovimentosRestantes); // Adiciona ao painel de botões
        
        // Botão para lançar o dado
        botaoLancarDado = new JButton("Lançar Dado");
        botaoLancarDado.setFont(new Font("Arial", Font.BOLD, 16));
        botaoLancarDado.addActionListener(e -> lancarDado());
        painelBotoes.add(botaoLancarDado); // Adiciona o botão ao painel

        // Botão para finalizar o turno
        botaoFinalizarTurno = new JButton("Finalizar Turno");
        botaoFinalizarTurno.setFont(new Font("Arial", Font.BOLD, 16));
        botaoFinalizarTurno.addActionListener(e -> finalizarTurno());
        painelBotoes.add(botaoFinalizarTurno); // Adiciona o botão ao painel
        
        // Botão para acessar a mochila do Jogador 1
        botaoMochilaJogador1 = new JButton("Mochila de " + jogador1);
        botaoMochilaJogador1.setFont(new Font("Arial", Font.BOLD, 16));
        botaoMochilaJogador1.addActionListener(e -> mostrarMochilaJogador1());
        painelBotoes.add(botaoMochilaJogador1); // Adiciona o botão ao painel

        // Botão para acessar a mochila do Jogador 2
        botaoMochilaJogador2 = new JButton("Mochila de " + jogador2);
        botaoMochilaJogador2.setFont(new Font("Arial", Font.BOLD, 16));
        botaoMochilaJogador2.addActionListener(e -> mostrarMochilaJogador2());
        painelBotoes.add(botaoMochilaJogador2); // Adiciona o botão ao painel
    
        
        // Adiciona o painel de botões à parte inferior da tela
        add(painelBotoes, BorderLayout.SOUTH);
        setupKeyBindings(painelBotoes);

     // Adiciona KeyListener para capturar eventos de tecla
        addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                if (jogador1Ativo && movimentosRestantesJogador1 > 0) {
                    int posicaoInicialX = posXJogador1;
                    int posicaoInicialY = posYJogador1;

                    moverJogador1(evt); // Mover jogador 1

                    // Verifica se o jogador se moveu para uma nova posição válida
                    if ((posXJogador1 != posicaoInicialX || posYJogador1 != posicaoInicialY) && 
                        posXJogador1 >= 0 && posXJogador1 < gridCols && 
                        posYJogador1 >= 0 && posYJogador1 < gridRows) {
                        movimentosRestantesJogador1--; // Decrementa se o movimento foi válido
                    }
                    else { 
                    	
                    }
                    atualizarMovimentosRestantes(); // Atualiza o JLabel
                    if (movimentosRestantesJogador1 < 0) {
                        jogador1Ativo = false;
                        JOptionPane.showMessageDialog(null, "Agora é sua vez " + jogador2);
                        botaoLancarDado.setEnabled(true); // Habilita o botão para o Jogador 2
                    }
                } else if (!jogador1Ativo && movimentosRestantesJogador2 > 0) {
                    int posicaoInicialX = posXJogador2;
                    int posicaoInicialY = posYJogador2;

                    moverJogador2(evt); // Mover jogador 2

                    // Verifica se o jogador se moveu para uma nova posição válida
                    if ((posXJogador2 != posicaoInicialX || posYJogador2 != posicaoInicialY) && 
                        posXJogador2 >= 0 && posXJogador2 < gridCols && 
                        posYJogador2 >= 0 && posYJogador2 < gridRows) {
                        movimentosRestantesJogador2--; // Decrementa se o movimento foi válido
                    }
                    else { 
                    	
                    }

                    atualizarMovimentosRestantes(); // Atualiza o JLabel
                    if (movimentosRestantesJogador2 < 0) {
                        jogador1Ativo = true;
                        JOptionPane.showMessageDialog(null, "Agora é sua vez " + jogador1);
                        botaoLancarDado.setEnabled(true); // Habilita o botão para o Jogador 1
                    }
                }
                repaint();
            }
        });

        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();
                int col = mouseX / cellWidth; // Calcula a coluna baseada na largura da célula
                int row = mouseY / cellHeight; // Calcula a linha baseada na altura da célula

                if (jogador1Ativo && movimentosRestantesJogador1 > 0) {
                    int posicaoInicialX = posXJogador1;
                    int posicaoInicialY = posYJogador1;

                    moverJogador1PorMouse(row, col);

                    // Verifica se o jogador se moveu para uma nova posição válida
                    if ((posXJogador1 != posicaoInicialX || posYJogador1 != posicaoInicialY) &&
                        posXJogador1 >= 0 && posXJogador1 < gridCols &&
                        posYJogador1 >= 0 && posYJogador1 < gridRows) {
                        movimentosRestantesJogador1--; // Decrementa se o movimento foi válido
                    } else {
                        
                    }

                    atualizarMovimentosRestantes(); // Atualiza o JLabel
                    if (movimentosRestantesJogador1 < 0) {
                        jogador1Ativo = false;
                        JOptionPane.showMessageDialog(null, "Agora é sua vez " + jogador2);
                        botaoLancarDado.setEnabled(true); // Habilita o botão para o Jogador 2
                    }
                } else if (!jogador1Ativo && movimentosRestantesJogador2 > 0) {
                    int posicaoInicialX = posXJogador2;
                    int posicaoInicialY = posYJogador2;

                    moverJogador2PorMouse(row, col);

                    // Verifica se o jogador se moveu para uma nova posição válida
                    if ((posXJogador2 != posicaoInicialX || posYJogador2 != posicaoInicialY) &&
                        posXJogador2 >= 0 && posXJogador2 < gridCols &&
                        posYJogador2 >= 0 && posYJogador2 < gridRows) {
                        movimentosRestantesJogador2--; // Decrementa se o movimento foi válido
                    } else {
                        
                    }

                    atualizarMovimentosRestantes(); // Atualiza o JLabel
                    if (movimentosRestantesJogador2 < 0) {
                        jogador1Ativo = true;
                        JOptionPane.showMessageDialog(null, "Agora é sua vez " + jogador1);
                        botaoLancarDado.setEnabled(true); // Habilita o botão para o Jogador 1
                    }
                }
                repaint();
            }
        });


        setFocusable(true); // Garante que o JFrame possa receber o foco
        setVisible(true);
        setLocationRelativeTo(null);
    }
    
    /**
     * Toca a música de fundo do jogo a partir do arquivo fornecido.
     *
     * @param caminhoArquivo Caminho para o arquivo de música
     */
    
    private void tocarMusicaDeFundo(String caminhoArquivo) {
        try {
            musicaFundo = AudioSystem.getClip();
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(caminhoArquivo));
            musicaFundo.open(audioStream);
            musicaFundo.loop(Clip.LOOP_CONTINUOUSLY);
            musicaFundo.start(); // Inicia a música
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Toca o som de clique para ações no jogo.
     *
     * @param caminhoArquivo Caminho para o arquivo de som
     */
    private void tocarSomClique(String caminhoArquivo) {
        try {
            somClique = AudioSystem.getClip();
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(caminhoArquivo));
            somClique.open(audioStream);
            somClique.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Para a música de fundo, caso esteja em execução.
     */
    
    private void pararMusicaDeFundo() {
        if (musicaFundo != null && musicaFundo.isRunning()) {
            musicaFundo.stop(); // Para a música
            // Você pode manter o clip aberto se quiser tocar novamente depois
            // musicaFundo.close(); // Isso deve ser chamado quando o jogo for encerrado
        }
    }
    
    /**
     * Finaliza e libera recursos da música de fundo ao encerrar o jogo.
     */
    @Override
    public void dispose() {
        super.dispose();
        pararMusicaDeFundo(); // Libere a música de fundo ao fechar
    }
    
    /**
     * Carrega as imagens dos jogadores a partir de arquivos e redimensiona para o tamanho especificado.
     */
    
    private void carregarImagensJogadores() {
        try {
            imagemJogador1 = ImageIO.read(new File("Imagens\\jogador.png"));
            imagemJogador2 = ImageIO.read(new File("Imagens\\jogador2.png"));

            imagemJogador1 = redimensionarImagem(imagemJogador1, 400, 400);
            imagemJogador2 = redimensionarImagem(imagemJogador2, 400, 400);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar imagens dos jogadores: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Redimensiona uma imagem para as dimensões especificadas.
     *
     * @param imagem A imagem original.
     * @param largura A largura desejada.
     * @param altura A altura desejada.
     * @return A imagem redimensionada.
     */

    private BufferedImage redimensionarImagem(BufferedImage imagem, int largura, int altura) {
        Image novaImagem = imagem.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
        BufferedImage imagemRedimensionada = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
        Graphics g = imagemRedimensionada.getGraphics();
        g.drawImage(novaImagem, 0, 0, null);
        g.dispose();
        return imagemRedimensionada;
    }
    /**
     * Carrega uma imagem extra a partir de um arquivo e redimensiona para o tamanho especificado.
     */
    private void carregarImagemExtra() {
        try {
            imagemExtra = ImageIO.read(new File("Imagens\\vermelho.png"));
            imagemExtra = redimensionarImagem(imagemExtra, 400, 400); // Ajuste o tamanho conforme necessário
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar a imagem extra: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * Carrega o mapa selecionado e define a dimensão da grade.
     */

    private void carregarMapa() {
        if (mapaSelecionado != null) {
            telaConfiguracoes.carregarMapa(mapaSelecionado);

            int dimensao = Integer.parseInt(telaConfiguracoes.campoDimensao.getText());
            gridCols = dimensao;
            gridRows = dimensao;

        } else {
            JOptionPane.showMessageDialog(this, "Mapa não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * Exibe o mapa configurado na tela.
     *
     * @return O painel com o mapa configurado.
     */
    private JPanel mostrarMapa() {
        return telaConfiguracoes.mostrarMapa();
    }
    /**
     * Desenha os jogadores, a imagem extra e outros elementos gráficos do jogo.
     *
     * @param g O objeto Graphics utilizado para desenhar os elementos.
     */

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        cellWidth = getWidth() / gridCols;
        cellHeight = getHeight() / gridRows;
        double escala = 0.75;

        // Desenha o jogador 1
        if (imagemJogador1 != null) {
            int larguraJogador1 = (int) (cellWidth * escala);
            int alturaJogador1 = (int) (cellHeight * escala);
            Image imagemJogador1Redimensionada = imagemJogador1.getScaledInstance(larguraJogador1, alturaJogador1, Image.SCALE_SMOOTH);
            g.drawImage(imagemJogador1Redimensionada, posXJogador1 * cellWidth + (cellWidth - larguraJogador1) / 2, posYJogador1 * cellHeight + (cellHeight - alturaJogador1) / 2, this);
        }

        // Desenha o jogador 2
        if (imagemJogador2 != null) {
            int larguraJogador2 = (int) (cellWidth * escala);
            int alturaJogador2 = (int) (cellHeight * escala);
            Image imagemJogador2Redimensionada = imagemJogador2.getScaledInstance(larguraJogador2, alturaJogador2, Image.SCALE_SMOOTH);
            g.drawImage(imagemJogador2Redimensionada, posXJogador2 * cellWidth + (cellWidth - larguraJogador2) / 2, posYJogador2 * cellHeight + (cellHeight - alturaJogador2) / 2, this);
        }

        // Desenha a imagem extra nas posições dos cocos coletados
        if (imagemExtra != null) {
            for (Point ponto : posicoesCocoColetados) {
                int posXExtra = ponto.x * cellWidth;
                int posYExtra = ponto.y * cellHeight;
                g.drawImage(imagemExtra, posXExtra, posYExtra, cellWidth, cellHeight, this);
            }
        }
        if (imagemExtra != null) {
            for (Point ponto : posicoesAmoraColetados) {
                int posXExtra = ponto.x * cellWidth;
                int posYExtra = ponto.y * cellHeight;
                g.drawImage(imagemExtra, posXExtra, posYExtra, cellWidth, cellHeight, this);
            }
        }
        if (imagemExtra != null) {
            for (Point ponto : posicoesAbacateColetados) {
                int posXExtra = ponto.x * cellWidth;
                int posYExtra = ponto.y * cellHeight;
                g.drawImage(imagemExtra, posXExtra, posYExtra, cellWidth, cellHeight, this);
            }
        }
        if (imagemExtra != null) {
            for (Point ponto : posicoesAcerolaColetados) {
                int posXExtra = ponto.x * cellWidth;
                int posYExtra = ponto.y * cellHeight;
                g.drawImage(imagemExtra, posXExtra, posYExtra, cellWidth, cellHeight, this);
            }
        }
        if (imagemExtra != null) {
            for (Point ponto : posicoesLaranjaColetados) {
                int posXExtra = ponto.x * cellWidth;
                int posYExtra = ponto.y * cellHeight;
                g.drawImage(imagemExtra, posXExtra, posYExtra, cellWidth, cellHeight, this);
            }
        }
        if (imagemExtra != null) {
            for (Point ponto : posicoesGoiabaColetados) {
                int posXExtra = ponto.x * cellWidth;
                int posYExtra = ponto.y * cellHeight;
                g.drawImage(imagemExtra, posXExtra, posYExtra, cellWidth, cellHeight, this);
            }
        }
        if (imagemExtra != null) {
            for (Point ponto : posicoesMaracujaColetados) {
                int posXExtra = ponto.x * cellWidth;
                int posYExtra = ponto.y * cellHeight;
                g.drawImage(imagemExtra, posXExtra, posYExtra, cellWidth, cellHeight, this);
            }
        }
    }
    /**
     * Identifica o conteúdo de uma célula com base nas coordenadas fornecidas.
     *
     * @param posX A coordenada X da célula.
     * @param posY A coordenada Y da célula.
     * @return Uma string representando o conteúdo da célula.
     */
    
    public String identificarCelula(int posX, int posY) {
        if (mapa != null && posX >= 0 && posX < mapa.length && posY >= 0 && posY < mapa[0].length) {
            return mapa[posY][posX];
        } else {
            return "Posição inválida";
        }
    }
    /**
     * Atualiza o conteúdo de uma célula do mapa.
     *
     * @param x A coordenada X da célula.
     * @param y A coordenada Y da célula.
     * @param novoEstado O novo estado para a célula.
     */
    private void atualizarCelula(int x, int y, String novoEstado) {
        // Supondo que seu mapa seja uma matriz 2D de Strings chamada `mapa`
        mapa[y][x] = novoEstado;
    }
    /**
     * Verifica se a condição de vitória foi atingida com base no número de frutas coletadas.
     *
     * @param frutasColetadas O número de frutas coletadas.
     * @return true se a condição de vitória foi atingida, caso contrário false.
     */

    private boolean verificarVitoria(int frutasColetadas, TelaConfiguracoes telaConfiguracoes) {
        int totalFrutasOuro = Integer.parseInt(telaConfiguracoes.getFrutaOuro().getText());
        return frutasColetadas >= (totalFrutasOuro / 2) + 1;
    }

    
    /**
     * Realiza o lançamento de um dado e atualiza os movimentos restantes para o jogador ativo.
     */
    private void lancarDado() {
        // Lógica para lançar o dado e determinar o número de movimentos
        int dado = (int) (Math.random() * 6) + 1; // Lança o dado (1 a 6)
        
        if (jogador1Ativo) {
            // Verifica se o jogador 1 tem o efeito do coco para movimentos dobrados
            if (efeitoCocoProximaRodadaJogador1) {
                movimentosRestantesJogador1 = dado * 2;
                efeitoCocoProximaRodadaJogador1 = false; // Reseta o efeito para a próxima rodada
                JOptionPane.showMessageDialog(this, jogador1 + " usou o coco e terá movimentos dobrados: " + movimentosRestantesJogador1 + " movimentos!");
            } else {
                movimentosRestantesJogador1 = dado; // Define os movimentos do Jogador 1
                JOptionPane.showMessageDialog(this, jogador1 + " lançou o dado: " + dado + ". Você tem " + movimentosRestantesJogador1 + " movimentos!");
            }
            labelMovimentosRestantes.setText("Resta: " + movimentosRestantesJogador1); // Atualiza o JLabel

        } else {
            // Verifica se o jogador 2 tem o efeito do coco para movimentos dobrados
            if (efeitoCocoProximaRodadaJogador2) {
                movimentosRestantesJogador2 = dado * 2;
                efeitoCocoProximaRodadaJogador2 = false; // Reseta o efeito para a próxima rodada
                JOptionPane.showMessageDialog(this, jogador2 + " usou o coco e terá movimentos dobrados: " + movimentosRestantesJogador2 + " movimentos!");
            } else {
                movimentosRestantesJogador2 = dado; // Define os movimentos do Jogador 2
                JOptionPane.showMessageDialog(this, jogador2 + " lançou o dado: " + dado + ". Você tem " + movimentosRestantesJogador2 + " movimentos!");
            }
            labelMovimentosRestantes.setText("Resta: " + movimentosRestantesJogador2); // Atualiza o JLabel
        }

        // Desabilita o botão de lançar o dado após usá-lo
        botaoLancarDado.setEnabled(false);
    }

    /**
     * Atualiza a exibição dos movimentos restantes para o jogador ativo.
     */
    private void atualizarMovimentosRestantes() {
        if (jogador1Ativo) {
            labelMovimentosRestantes.setText("Resta: " + movimentosRestantesJogador1);
        } else {
            labelMovimentosRestantes.setText("Resta: " + movimentosRestantesJogador2);
        }
    }
    /**
     * Finaliza o turno do jogador ativo, alternando a vez entre os jogadores.
     */
    private void finalizarTurno() {
        if (jogador1Ativo) {
            if (pularProximaRodadaJogador1) {
                pularProximaRodadaJogador1 = false; // Reseta a variável para a próxima vez
                JOptionPane.showMessageDialog(this, jogador1 + " perdeu esta rodada e passa a vez para " + jogador2);
                jogador1Ativo = false;
            } else {
                jogador1Ativo = false;
                JOptionPane.showMessageDialog(this, jogador1 + " finalizou o turno, vez de " + jogador2);
            }
        } else {
            jogador1Ativo = true;
            JOptionPane.showMessageDialog(this, jogador2 + " finalizou o turno, vez de " + jogador1);
            rodadaAtual++;
            labelRodada.setText("Rodada atual: " + rodadaAtual);
        }
        botaoLancarDado.setEnabled(true);
        podeMoverJogador = true;
        atualizarBotoesMochila(); 
    }
    /**
     * Encerra o jogo, exibe uma mensagem com o vencedor e retorna para a tela inicial.
     *
     * @param jogador O jogador vencedor do jogo.
     */
    
    private void encerrarJogo(String jogador) {
        JOptionPane.showMessageDialog(this, jogador + " venceu, voltando para a tela inicial!");

        // Fecha a TelaJogo atual
        this.dispose();

        // Torna a TelaInicial visível novamente
        telaInicial.setVisible(true);
    }
    /**
     * Verifica se os jogadores estão na mesma célula para possibilitar o roubo de frutas.
     */
    private void verificarRouboDeFrutas() {
        // Verifica se ambos os jogadores estão na mesma célula
        if (posXJogador1 == posXJogador2 && posYJogador1 == posYJogador2) {
            if (jogador1Ativo) {
                // Jogador 1 é o ativo, verifica as mochilas
                int frutasJogador1 = mochilaJogador1.size();
                int frutasJogador2 = mochilaJogador2.size();

                if (frutasJogador1 > frutasJogador2) {
                    // Jogador 1 pega metade das frutas de Jogador 2
                    int quantidadeParaRoubar = frutasJogador2 / 2;
                    for (int i = 0; i < quantidadeParaRoubar; i++) {
                        if (!mochilaJogador2.isEmpty()) {
                            String fruta = mochilaJogador2.remove(0); // Remove a fruta da mochila do Jogador 2
                            mochilaJogador1.add(fruta); // Adiciona a fruta à mochila do Jogador 1
                        }
                    }
                    JOptionPane.showMessageDialog(this, jogador1 + " roubou " + quantidadeParaRoubar + " frutas de " + jogador2 + "!");
                } else if (frutasJogador1 < frutasJogador2) {
                    // Jogador 1 pega apenas uma fruta de Jogador 2
                    if (!mochilaJogador2.isEmpty()) {
                        String fruta = mochilaJogador2.remove(0); // Remove a fruta da mochila do Jogador 2
                        mochilaJogador1.add(fruta); // Adiciona a fruta à mochila do Jogador 1
                        JOptionPane.showMessageDialog(this, jogador1 + " roubou uma fruta de " + jogador2 + "!");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Ambos têm a mesma quantidade de frutas, nada foi roubado.");
                }
                
                // Verifica se o efeito do abacate está ativo para duplicar a força do Jogador 1
                if (efeitoAbacateJogador1) {
                    forçaTemporariaJogador1 = forçaJogador1 * 2; // Dobra a força temporária do Jogador 1
                    JOptionPane.showMessageDialog(this, jogador1 + " teve a força dobrada pelo efeito do abacate!");
                    efeitoAbacateJogador1 = false; // Reseta o efeito para a próxima vez
                }

            } else {
                // Jogador 2 é o ativo, verifica as mochilas
                int frutasJogador1 = mochilaJogador1.size();
                int frutasJogador2 = mochilaJogador2.size();

                if (frutasJogador2 > frutasJogador1) {
                    // Jogador 2 pega metade das frutas de Jogador 1
                    int quantidadeParaRoubar = frutasJogador1 / 2;
                    for (int i = 0; i < quantidadeParaRoubar; i++) {
                        if (!mochilaJogador1.isEmpty()) {
                            String fruta = mochilaJogador1.remove(0); // Remove a fruta da mochila do Jogador 1
                            mochilaJogador2.add(fruta); // Adiciona a fruta à mochila do Jogador 2
                        }
                    }
                    JOptionPane.showMessageDialog(this, jogador2 + " roubou " + quantidadeParaRoubar + " frutas de " + jogador1 + "!");
                } else if (frutasJogador2 < frutasJogador1) {
                    // Jogador 2 pega apenas uma fruta de Jogador 1
                    if (!mochilaJogador1.isEmpty()) {
                        String fruta = mochilaJogador1.remove(0); // Remove a fruta da mochila do Jogador 1
                        mochilaJogador2.add(fruta); // Adiciona a fruta à mochila do Jogador 2
                        JOptionPane.showMessageDialog(this, jogador2 + " roubou uma fruta de " + jogador1 + "!");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Ambos têm a mesma quantidade de frutas, nada foi roubado.");
                }

                // Verifica se o efeito do abacate está ativo para duplicar a força do Jogador 2
                if (efeitoAbacateJogador2) {
                    forçaTemporariaJogador2 = forçaJogador2 * 2; // Dobra a força temporária do Jogador 2
                    JOptionPane.showMessageDialog(this, jogador2 + " teve a força dobrada pelo efeito do abacate!");
                    efeitoAbacateJogador2 = false; // Reseta o efeito para a próxima vez
                }
            }
        }
    }
    
    /**
     * Usa uma fruta da mochila do jogador ativo e aplica seu efeito.
     *
     * @param fruta O nome da fruta a ser usada.
     */ 
    private void usarFruta(String fruta) {
        if (jogador1Ativo) { // Verifica se o Jogador 1 está ativo
            switch (fruta) {
                case "coco":
                    efeitoCocoProximaRodadaJogador1 = true;
                    JOptionPane.showMessageDialog(this, "Você usou o Coco! Seu próximo lançamento de dado terá movimentos dobrados.");
                    mochilaJogador1.remove(fruta);
                    break;
                case "abacate":
                    efeitoAbacateJogador1 = true;
                    JOptionPane.showMessageDialog(this, "Força dobrada! Sua contagem de frutas será considerada em dobro.");
                    mochilaJogador1.remove(fruta);
                    break;
                case "laranja":
                    efeitoAntidotoJogador1 = true;
                    JOptionPane.showMessageDialog(this, "Antídoto! Efeitos negativos da fruta bichada foram anulados.");
                    mochilaJogador1.remove(fruta);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Fruta sem efeito!");
                    break;
            }
        } else { // Se o Jogador 2 está ativo
            switch (fruta) {
                case "coco":
                    efeitoCocoProximaRodadaJogador2 = true;
                    JOptionPane.showMessageDialog(this, "Você usou o Coco! Seu próximo lançamento de dado terá movimentos dobrados.");
                    mochilaJogador2.remove(fruta);
                    break;
                case "abacate":
                    efeitoAbacateJogador2 = true;
                    JOptionPane.showMessageDialog(this, "Força dobrada! Sua contagem de frutas será considerada em dobro.");
                    mochilaJogador2.remove(fruta);
                    break;
                case "laranja":
                    efeitoAntidotoJogador2 = true;
                    JOptionPane.showMessageDialog(this, "Antídoto! Efeitos negativos de frutas anteriores foram anulados.");
                    mochilaJogador2.remove(fruta);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Fruta sem efeito!");
                    break;
            }
        }
    }
    /**
     * Movimenta o Jogador 1 no tabuleiro em resposta a um evento de tecla.
     * O jogador pode se mover para cima, baixo, esquerda ou direita. Dependendo
     * da célula de destino, diferentes ações são realizadas, como coleta de frutas,
     * penalidades ao pisar em pedras e verificação de vitória.
     *
     * @param evt O evento de tecla que contém a tecla pressionada para o movimento
     */
    private void moverJogador1(java.awt.event.KeyEvent evt) {
        int novaPosX = posXJogador1;
        int novaPosY = posYJogador1;

        // Movimenta o jogador de acordo com a tecla pressionada
        switch (evt.getKeyCode()) {
            case KeyEvent.VK_UP:
                if (posYJogador1 > 0) novaPosY--;
                break;
            case KeyEvent.VK_DOWN:
                if (posYJogador1 < gridRows - 1) novaPosY++;
                break;
            case KeyEvent.VK_LEFT:
                if (posXJogador1 > 0) novaPosX--;
                break;
            case KeyEvent.VK_RIGHT:
                if (posXJogador1 < gridCols - 1) novaPosX++;
                break;
        }

        String celulaDestino = identificarCelula(novaPosX, novaPosY);
        
        if ("aa".equals(celulaDestino)) {
            movimentosRestantesJogador1 = 0; // Define movimentos restantes como 0
            JOptionPane.showMessageDialog(this, "Você perdeu a rodada!");
            finalizarTurno(); // Finaliza o turno para o próximo jogador
            return; // Sai do método
        }

        if ("pedra".equals(celulaDestino)) {
            if (movimentosRestantesJogador1 >= 3) {
                movimentosRestantesJogador1 -= 2;
            } else {
                JOptionPane.showMessageDialog(this, "Pontos insuficientes para pular a pedra!");
                return;
            }
        } else if (" ".equals(celulaDestino)) {
                // Ganha uma fruta aleatória ao se mover para um espaço vazio
                String[] frutas = {"amora", "acerola", "laranja", "coco", "abacate", "goiaba"};
                String frutaAleatoria = frutas[new Random().nextInt(frutas.length)];
                mochilaJogador1.add(frutaAleatoria);
                JOptionPane.showMessageDialog(this, "Você ganhou uma fruta aleatória: " + frutaAleatoria + "!");

                // Atualiza a célula com a fruta aleatória
                atualizarCelula(novaPosX, novaPosY, frutaAleatoria);
             
        }else if (!"vazio".equals(celulaDestino)) {
            switch (celulaDestino) {
                case "maracuja":
                    frutaOuro1++;
                    mochilaJogador1.add("maracuja");
                    JOptionPane.showMessageDialog(this, "Você coletou Maracujá! +1 ponto de vitória.");
                    posicoesMaracujaColetados.add(new Point(novaPosX, novaPosY));
                    if (verificarVitoria(frutaOuro1, telaConfiguracoes)) {
                        encerrarJogo(jogador1);
                    }
                    break;
                case "coco":
                    mochilaJogador1.add("coco");
                    JOptionPane.showMessageDialog(this, "Você coletou Coco! Movimentos dobrados.");
                    posicoesCocoColetados.add(new Point(novaPosX, novaPosY)); // Adiciona a posição do coco coletado
                    break;
                case "abacate":
                    mochilaJogador1.add("abacate");
                    JOptionPane.showMessageDialog(this, "Você coletou Abacate! Força dobrada.");
                    posicoesAbacateColetados.add(new Point(novaPosX, novaPosY));
                    break;
                case "laranja":
                    mochilaJogador1.add("laranja");
                    JOptionPane.showMessageDialog(this, "Você coletou Laranja! Antídoto adicionado à mochila.");
                    posicoesLaranjaColetados.add(new Point(novaPosX, novaPosY));
                    break;
                case "amora":
                    mochilaJogador1.add("amora");
                    JOptionPane.showMessageDialog(this, "Você coletou Amora!");
                    posicoesAmoraColetados.add(new Point(novaPosX, novaPosY));
                    break;
                case "acerola":
                    mochilaJogador1.add("acerola");
                    JOptionPane.showMessageDialog(this, "Você coletou Acerola!");
                    posicoesAcerolaColetados.add(new Point(novaPosX, novaPosY));
                    break;
                case "goiaba":
                    mochilaJogador1.add("goiaba");
                    JOptionPane.showMessageDialog(this, "Você coletou Goiaba!");
                    posicoesGoiabaColetados.add(new Point(novaPosX, novaPosY));
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Coletado: " + celulaDestino);
                    movimentosRestantesJogador1 = 0;
                    pularProximaRodadaJogador1 = true; // Jogador 1 perde a próxima rodada
                    break;
            }
        }

        posXJogador1 = novaPosX;
        posYJogador1 = novaPosY;
        atualizarCelula(novaPosX, novaPosY, "vazio");

        verificarRouboDeFrutas();
        repaint();
    }
    /**
     * Movimenta o Jogador 2 no tabuleiro em resposta a um evento de tecla.
     * O jogador pode se mover para cima, baixo, esquerda ou direita. Diferentes
     * ações são realizadas de acordo com a célula de destino, como coleta de frutas,
     * penalidades ao pisar em pedras e verificação de vitória.
     *
     * @param evt O evento de tecla que contém a tecla pressionada para o movimento
     */
    private void moverJogador2(java.awt.event.KeyEvent evt) {
        int novaPosX = posXJogador2;
        int novaPosY = posYJogador2;

        // Movimenta o jogador de acordo com a tecla pressionada
        switch (evt.getKeyCode()) {
	        case KeyEvent.VK_W:
	            if (posYJogador2 > 0) novaPosY--;
	            break;
	        case KeyEvent.VK_S:
	            if (posYJogador2 < gridRows - 1) novaPosY++;
	            break;
	        case KeyEvent.VK_A:
	            if (posXJogador2 > 0) novaPosX--;
	            break;
	        case KeyEvent.VK_D:
	            if (posXJogador2 < gridCols - 1) novaPosX++;
	            break;
        }

        String celulaDestino = identificarCelula(novaPosX, novaPosY);

        if ("pedra".equals(celulaDestino)) {
            if (movimentosRestantesJogador2 >= 3) {
                movimentosRestantesJogador2 -= 2;
            } else {
                JOptionPane.showMessageDialog(this, "Pontos insuficientes para pular a pedra!");
                return;
            }
        } else if (" ".equals(celulaDestino)) {
                // Ganha uma fruta aleatória ao se mover para um espaço vazio
                String[] frutas = {"maracuja", "amora", "acerola", "laranja", "coco", "abacate", "goiaba"};
                String frutaAleatoria = frutas[new Random().nextInt(frutas.length)];
                mochilaJogador2.add(frutaAleatoria);
                JOptionPane.showMessageDialog(this, "Você ganhou uma fruta aleatória: " + frutaAleatoria + "!");

                // Atualiza a célula com a fruta aleatória
                atualizarCelula(novaPosX, novaPosY, frutaAleatoria);
             
        } else if (!"vazio".equals(celulaDestino)) {
            switch (celulaDestino) {
                case "maracuja":
                    frutaOuro2++;
                    mochilaJogador2.add("maracuja");
                    JOptionPane.showMessageDialog(this, "Você coletou Maracujá! +1 ponto de vitória.");
                    posicoesMaracujaColetados.add(new Point(novaPosX, novaPosY));
                    if (verificarVitoria(frutaOuro2, telaConfiguracoes)) {
                        encerrarJogo(jogador2);
                    }
                    break;
                case "coco":
                    mochilaJogador2.add("coco");
                    posicoesCocoColetados.add(new Point(novaPosX, novaPosY));
                    JOptionPane.showMessageDialog(this, "Você coletou Coco! Movimentos dobrados.");
                    break;
                case "abacate":
                    mochilaJogador2.add("abacate");
                    posicoesAbacateColetados.add(new Point(novaPosX, novaPosY));
                    JOptionPane.showMessageDialog(this, "Você coletou Abacate! Força dobrada.");
                    break;
                case "laranja":
                    mochilaJogador2.add("laranja");
                    posicoesLaranjaColetados.add(new Point(novaPosX, novaPosY));
                    JOptionPane.showMessageDialog(this, "Você coletou Laranja! Antídoto adicionado à mochila.");
                    break;
                case "amora":
                    mochilaJogador2.add("amora");
                    posicoesAmoraColetados.add(new Point(novaPosX, novaPosY));
                    JOptionPane.showMessageDialog(this, "Você coletou Amora!");
                    break;
                case "acerola":
                    mochilaJogador2.add("acerola");
                    posicoesAcerolaColetados.add(new Point(novaPosX, novaPosY));
                    JOptionPane.showMessageDialog(this, "Você coletou Acerola!");
                    break;
                case "goiaba":
                    mochilaJogador2.add("goiaba");
                    posicoesGoiabaColetados.add(new Point(novaPosX, novaPosY));
                    JOptionPane.showMessageDialog(this, "Você coletou Goiaba!");
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Coletado: " + celulaDestino);
                    pularProximaRodadaJogador2 = true; // Jogador 1 perde a próxima rodada
                    break;
            }
        }

        posXJogador2 = novaPosX;
        posYJogador2 = novaPosY;
        atualizarCelula(novaPosX, novaPosY, "vazio");

        verificarRouboDeFrutas();
        repaint();
    }

    /**
     * Movimenta o Jogador 1 para uma célula adjacente no tabuleiro em resposta a
     * um clique do mouse. Se o destino contém um obstáculo ou fruta, as ações
     * correspondentes são realizadas, incluindo atualizações de posição e estado.
     *
     * @param row A linha da célula de destino no tabuleiro
     * @param col A coluna da célula de destino no tabuleiro
     */

    private void moverJogador1PorMouse(int row, int col) {
        // Verifica se a célula clicada é adjacente à posição atual do jogador 1
        if ((Math.abs(posXJogador1 - col) == 1 && posYJogador1 == row) || 
            (Math.abs(posYJogador1 - row) == 1 && posXJogador1 == col)) {
            
            String celulaDestino = identificarCelula(col, row);

            // Verifica se a célula contém uma pedra
            if ("pedra".equals(celulaDestino)) {
                // Verifica se o jogador tem pontos suficientes para pular a pedra
                if (movimentosRestantesJogador1 >= 3) {
                    movimentosRestantesJogador1 -= 2; // Deduz os pontos necessários
                } else {
                    JOptionPane.showMessageDialog(this, "Pontos insuficientes para pular a pedra!");
                    return; // Sai do método
                }
            }

            // Atualiza a posição do jogador
            posYJogador1 = row;
            posXJogador1 = col;

            // Lógica de coleta de frutas
            if (" ".equals(celulaDestino)) {
                String[] frutas = {"maracuja", "amora", "acerola", "laranja", "coco", "abacate", "goiaba"};
                String frutaAleatoria = frutas[new Random().nextInt(frutas.length)];
                mochilaJogador1.add(frutaAleatoria);
                JOptionPane.showMessageDialog(this, "Você ganhou uma fruta aleatória: " + frutaAleatoria + "!");
                atualizarCelula(col, row, frutaAleatoria); // Atualiza a célula com a fruta
            } else if (!"vazio".equals(celulaDestino)) {
                switch (celulaDestino) {
                    case "maracuja":
                        frutaOuro1++;
                        mochilaJogador1.add("maracuja");
                        JOptionPane.showMessageDialog(this, "Você coletou Maracujá! +1 ponto de vitória.");
                        posicoesMaracujaColetados.add(new Point(col, row));
                        if (verificarVitoria(frutaOuro1, telaConfiguracoes)) {
                            encerrarJogo(jogador1);
                        }
                        break;
                    case "coco":
                        mochilaJogador1.add("coco");
                        JOptionPane.showMessageDialog(this, "Você coletou Coco! Movimentos dobrados.");
                        posicoesCocoColetados.add(new Point(col, row));
                        break;
                    case "abacate":
                        mochilaJogador1.add("abacate");
                        JOptionPane.showMessageDialog(this, "Você coletou Abacate! Força dobrada.");
                        posicoesAbacateColetados.add(new Point(col, row));
                        break;
                    case "laranja":
                        mochilaJogador1.add("laranja");
                        JOptionPane.showMessageDialog(this, "Você coletou Laranja! Antídoto adicionado à mochila.");
                        posicoesLaranjaColetados.add(new Point(col, row));
                        break;
                    case "amora":
                        mochilaJogador1.add("amora");
                        JOptionPane.showMessageDialog(this, "Você coletou Amora!");
                        posicoesAmoraColetados.add(new Point(col, row));
                        break;
                    case "acerola":
                        mochilaJogador1.add("acerola");
                        JOptionPane.showMessageDialog(this, "Você coletou Acerola!");
                        posicoesAcerolaColetados.add(new Point(col, row));
                        break;
                    case "goiaba":
                        mochilaJogador1.add("goiaba");
                        JOptionPane.showMessageDialog(this, "Você coletou Goiaba!");
                        posicoesGoiabaColetados.add(new Point(col, row));
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, "Coletado: " + celulaDestino);
                        movimentosRestantesJogador1 = 0;
                        pularProximaRodadaJogador1 = true; // Jogador 1 perde a próxima rodada
                        break;
                }
            }

            atualizarCelula(col, row, "vazio"); // Atualiza a célula para "vazio"
            verificarRouboDeFrutas(); // Verifica se há roubo de frutas
            repaint(); // Repaint da tela para refletir as mudanças
        }
    }
    /**
     * Movimenta o Jogador 2 para uma célula adjacente no tabuleiro em resposta a
     * um clique do mouse. Dependendo da célula de destino, diferentes ações são
     * executadas, incluindo coleta de frutas e atualização de status.
     *
     * @param row A linha da célula de destino no tabuleiro
     * @param col A coluna da célula de destino no tabuleiro
     */

    private void moverJogador2PorMouse(int row, int col) {
        // Verifica se a célula clicada é adjacente à posição atual do jogador 2
        if ((Math.abs(posXJogador2 - col) == 1 && posYJogador2 == row) || 
            (Math.abs(posYJogador2 - row) == 1 && posXJogador2 == col)) {
            
            String celulaDestino = identificarCelula(col, row);

            // Verifica se a célula contém uma pedra
            if ("pedra".equals(celulaDestino)) {
                // Verifica se o jogador tem pontos suficientes para pular a pedra
                if (movimentosRestantesJogador2 >= 3) {
                    movimentosRestantesJogador2 -= 2; // Deduz os pontos necessários
                } else {
                    JOptionPane.showMessageDialog(this, "Pontos insuficientes para pular a pedra!");
                    return; // Sai do método
                }
            }

            // Atualiza a posição do jogador
            posYJogador2 = row;
            posXJogador2 = col;

            // Lógica de coleta de frutas
            if (" ".equals(celulaDestino)) {
                String[] frutas = {"maracuja", "amora", "acerola", "laranja", "coco", "abacate", "goiaba"};
                String frutaAleatoria = frutas[new Random().nextInt(frutas.length)];
                mochilaJogador2.add(frutaAleatoria);
                JOptionPane.showMessageDialog(this, "Você ganhou uma fruta aleatória: " + frutaAleatoria + "!");
                atualizarCelula(col, row, frutaAleatoria); // Atualiza a célula com a fruta
            } else if (!"vazio".equals(celulaDestino)) {
                switch (celulaDestino) {
                    case "maracuja":
                        frutaOuro2++;
                        mochilaJogador2.add("maracuja");
                        JOptionPane.showMessageDialog(this, "Você coletou Maracujá! +1 ponto de vitória.");
                        posicoesMaracujaColetados.add(new Point(col, row));
                        if (verificarVitoria(frutaOuro2, telaConfiguracoes)) {
                            encerrarJogo(jogador2);
                        }
                        break;
                    case "coco":
                        mochilaJogador2.add("coco");
                        JOptionPane.showMessageDialog(this, "Você coletou Coco! Movimentos dobrados.");
                        posicoesCocoColetados.add(new Point(col, row));
                        break;
                    case "abacate":
                        mochilaJogador2.add("abacate");
                        JOptionPane.showMessageDialog(this, "Você coletou Abacate! Força dobrada.");
                        posicoesAbacateColetados.add(new Point(col, row));
                        break;
                    case "laranja":
                        mochilaJogador2.add("laranja");
                        JOptionPane.showMessageDialog(this, "Você coletou Laranja! Antídoto adicionado à mochila.");
                        posicoesLaranjaColetados.add(new Point(col, row));
                        break;
                    case "amora":
                        mochilaJogador2.add("amora");
                        JOptionPane.showMessageDialog(this, "Você coletou Amora!");
                        posicoesAmoraColetados.add(new Point(col, row));
                        break;
                    case "acerola":
                        mochilaJogador2.add("acerola");
                        JOptionPane.showMessageDialog(this, "Você coletou Acerola!");
                        posicoesAcerolaColetados.add(new Point(col, row));
                        break;
                    case "goiaba":
                        mochilaJogador2.add("goiaba");
                        JOptionPane.showMessageDialog(this, "Você coletou Goiaba!");
                        posicoesGoiabaColetados.add(new Point(col, row));
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, "Coletado: " + celulaDestino);
                        movimentosRestantesJogador2 = 0;
                        pularProximaRodadaJogador2 = true; // Jogador 2 perde a próxima rodada
                        break;
                }
            }

            atualizarCelula(col, row, "vazio"); // Atualiza a célula para "vazio"
            verificarRouboDeFrutas(); // Verifica se há roubo de frutas
            repaint(); // Repaint da tela para refletir as mudanças
        }
    }
    /**
     * Exibe o inventário do Jogador 1 em uma janela de diálogo. Caso o inventário esteja vazio,
     * uma mensagem informativa é exibida. Cada item no inventário é representado por uma imagem clicável,
     * permitindo que o jogador utilize o item ao clicar.
     */
    private void mostrarMochilaJogador1() {
        if (mochilaJogador1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "A mochila do Jogador 1 está vazia.");
            return;
        }
        
        JPanel painelMochila = new JPanel();
        painelMochila.setLayout(new GridLayout(0, 2)); // Ajuste o número de colunas conforme necessário

        for (String fruta : mochilaJogador1) {
            try {
                BufferedImage imagem = ImageIO.read(new File("Imagens\\" + fruta + ".png")); // Ajuste o caminho e o nome do arquivo conforme necessário
                imagem = redimensionarImagem(imagem, 100, 100); // Redimensiona a imagem
                JLabel labelImagem = new JLabel(new ImageIcon(imagem));
                labelImagem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Muda o cursor para indicar que é clicável

                // Adiciona um MouseListener para detectar cliques
                labelImagem.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        usarFruta(fruta); // Chama o método para usar a fruta
                        JOptionPane.showMessageDialog(null, "Você usou: " + fruta);
                        painelMochila.getParent().setVisible(false); // Fecha o painel após a seleção
                    }
                });

                painelMochila.add(labelImagem);
            } catch (IOException e) {
                System.err.println("Erro ao carregar imagem: " + e.getMessage());
            }
        }

        // Cria um JScrollPane se houver muitas frutas
        JScrollPane scrollPane = new JScrollPane(painelMochila);
        scrollPane.setPreferredSize(new Dimension(300, 200)); // Ajuste a dimensão conforme necessário
        JOptionPane.showMessageDialog(this, scrollPane, "Mochila do Jogador 1", JOptionPane.PLAIN_MESSAGE);
    }
    /**
     * Exibe o inventário do Jogador 2 em uma janela de diálogo. Caso o inventário esteja vazio,
     * uma mensagem informativa é exibida. Cada item no inventário é representado por uma imagem clicável,
     * permitindo que o jogador utilize o item ao clicar.
     */

    private void mostrarMochilaJogador2() {
        if (mochilaJogador2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "A mochila do Jogador 2 está vazia.");
            return;
        }
        
        JPanel painelMochila = new JPanel();
        painelMochila.setLayout(new GridLayout(0, 2)); // Ajuste o número de colunas conforme necessário

        for (String fruta : mochilaJogador2) {
            try {
                BufferedImage imagem = ImageIO.read(new File("Imagens\\" + fruta + ".png")); // Ajuste o caminho e o nome do arquivo conforme necessário
                imagem = redimensionarImagem(imagem, 100, 100); // Redimensiona a imagem
                JLabel labelImagem = new JLabel(new ImageIcon(imagem));
                labelImagem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Muda o cursor para indicar que é clicável

                // Adiciona um MouseListener para detectar cliques
                labelImagem.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        usarFruta(fruta); // Chama o método para usar a fruta
                        JOptionPane.showMessageDialog(null, "Você usou: " + fruta);
                        painelMochila.getParent().setVisible(false); // Fecha o painel após a seleção
                    }
                });

                painelMochila.add(labelImagem);
            } catch (IOException e) {
                System.err.println("Erro ao carregar imagem: " + e.getMessage());
            }
        }

        // Cria um JScrollPane se houver muitas frutas
        JScrollPane scrollPane = new JScrollPane(painelMochila);
        scrollPane.setPreferredSize(new Dimension(300, 200)); // Ajuste a dimensão conforme necessário
        JOptionPane.showMessageDialog(this, scrollPane, "Mochila do Jogador 2", JOptionPane.PLAIN_MESSAGE);
    }
    
    /**
     * Atualiza o estado dos botões que controlam o acesso aos inventários dos jogadores. 
     * Ativa o botão do jogador ativo e desativa o botão do jogador inativo, permitindo 
     * que apenas o jogador atual tenha acesso ao seu inventário.
     */
    private void atualizarBotoesMochila() {
        if (jogador1Ativo) {
            botaoMochilaJogador1.setEnabled(true);
            botaoMochilaJogador2.setEnabled(false);
        } else {
            botaoMochilaJogador1.setEnabled(false);
            botaoMochilaJogador2.setEnabled(true);
        }
    }
    /**
     * Configura os atalhos de teclado para realizar ações importantes no jogo, como lançar o dado,
     * finalizar o turno e abrir os inventários dos jogadores.
     * 
     * Teclas configuradas:
     * <ul>
     * <li>Z - Lançar dado</li>
     * <li>X - Finalizar turno</li>
     * <li>C - Abrir mochila do Jogador 1</li>
     * <li>V - Abrir mochila do Jogador 2</li>
     * </ul>
     * 
     * @param painelBotoes o painel onde os atalhos de teclado são configurados
     */
    
    private void setupKeyBindings(JPanel painelBotoes) {
        // Mapeia o painel para receber eventos de teclado
        InputMap inputMap = painelBotoes.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = painelBotoes.getActionMap();

        // Atalho para lançar o dado (Tecla Z)
        inputMap.put(KeyStroke.getKeyStroke('z'), "lancarDado");
        actionMap.put("lancarDado", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lancarDado();
            }
        });

        // Atalho para finalizar o turno (Tecla X)
        inputMap.put(KeyStroke.getKeyStroke('x'), "finalizarTurno");
        actionMap.put("finalizarTurno", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                finalizarTurno();
            }
        });

        // Atalho para mochila do Jogador 1 (Tecla C)
        inputMap.put(KeyStroke.getKeyStroke('c'), "mochilaJogador1");
        actionMap.put("mochilaJogador1", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarMochilaJogador1();
            }
        });

        // Atalho para mochila do Jogador 2 (Tecla V)
        inputMap.put(KeyStroke.getKeyStroke('v'), "mochilaJogador2");
        actionMap.put("mochilaJogador2", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarMochilaJogador2();
            }
        });
    }
    
    /**
     * Método principal para iniciar o jogo. Cria uma instância de TelaInicial e TelaConfiguracoes,
     * e inicializa a interface principal do jogo, exibindo a janela.
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        TelaInicial telaInicial = new TelaInicial(); // Cria uma instância de TelaInicial
        TelaConfiguracoes telaConfiguracoes = new TelaConfiguracoes(telaInicial); // Passa telaInicial para TelaConfiguracoes
        new Principal("Jogador 1", "Jogador 2", "mapa1.txt", telaConfiguracoes, telaInicial).setVisible(true);
    }

}