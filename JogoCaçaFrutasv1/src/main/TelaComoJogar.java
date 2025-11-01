/**
 * TelaComoJogar é uma classe que representa a tela de instruções do jogo "Cata-Frutas".
 * Esta tela permite que o usuário veja como jogar e fornece opções para voltar à tela inicial ou mudar a imagem de fundo.
 * 
 * @author José Weverton
 * @version 1.0 
 */

package main;

import javax.swing.*;
import java.awt.*;
import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;

/**
 * Classe responsável por exibir a tela de instruções do jogo "Cata-Frutas".
 */
public class TelaComoJogar extends JFrame {
    private TelaInicial telaInicial; // Referência à tela inicial
    private BufferedImage fundo; // Imagem de fundo atual
    private BufferedImage fundo1; // Segunda imagem de fundo
    private Clip somClique; // Clip de som de clique

    /**
     * Construtor que inicializa a tela de instruções do jogo.
     * 
     * @param telaInicial A tela inicial do jogo, utilizada para retornar quando o usuário clicar em "Tela inicial".
     */
    public TelaComoJogar(TelaInicial telaInicial) {
        this.telaInicial = telaInicial;
        setTitle("Cata-Frutas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Carregar imagens de fundo
        try {
            fundo = ImageIO.read(new File("Imagens\\ComoJogar1.png"));
            fundo1 = ImageIO.read(new File("Imagens\\ComoJogar2.png"));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Imagem de fundo não encontrada!", "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        // Painel com imagem de fundo
        JPanel painel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (fundo != null) {
                    g.drawImage(fundo, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        painel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 0, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weighty = 1.0; // Empurra os elementos para o final
        gbc.anchor = GridBagConstraints.SOUTH;

        // Configurações dos botões
        JButton botaoVoltar = new JButton("Tela inicial");
        botaoVoltar.setFont(new Font("Arial", Font.BOLD, 16)); // Fonte menor
        botaoVoltar.setPreferredSize(new Dimension(120, 30)); // Tamanho menor
        botaoVoltar.addActionListener(e -> {
            tocarSomClique("Sons/somClique.wav");
            voltarTelaInicial();
        });

        JButton botaoAvancar = new JButton("Mudar");
        botaoAvancar.setFont(new Font("Arial", Font.BOLD, 16)); // Fonte menor
        botaoAvancar.setPreferredSize(new Dimension(120, 30)); // Tamanho menor
        botaoAvancar.addActionListener(e -> {
            tocarSomClique("Sons/somClique.wav");
            try {
                // Alternar imagem de fundo
                fundo = fundo.equals(fundo1) ? ImageIO.read(new File("Imagens\\ComoJogar1.png")) : fundo1;
                repaint();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao alternar imagem de fundo!", "Erro", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        // Painel para botões na parte inferior
        JPanel painelBotoes = new JPanel(new GridBagLayout());
        GridBagConstraints gbcBotoes = new GridBagConstraints();
        gbcBotoes.insets = new Insets(0, 0, 0, 0);
        gbcBotoes.gridx = 0;
        gbcBotoes.gridy = 0;

        // Adiciona os botões ao painel de botões
        painelBotoes.add(botaoVoltar, gbcBotoes);
        gbcBotoes.gridy = 1; // Linha abaixo
        painelBotoes.add(botaoAvancar, gbcBotoes);

        // Adiciona o painel de botões ao painel principal
        gbc.gridy = GridBagConstraints.RELATIVE;
        painel.add(painelBotoes, gbc);

        add(painel);
    }

    /**
     * Reproduz um som de clique a partir do arquivo de áudio especificado.
     * 
     * @param caminhoArquivo O caminho para o arquivo de áudio que será reproduzido como som de clique.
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
     * Retorna à tela inicial do jogo.
     */
    private void voltarTelaInicial() {
        telaInicial.setVisible(true);
        this.dispose();
    }

    /**
     * Método principal que inicializa a aplicação e exibe a tela de instruções.
     * 
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaInicial telaInicial = new TelaInicial();
            new TelaComoJogar(telaInicial).setVisible(true);
        });
    }
}
