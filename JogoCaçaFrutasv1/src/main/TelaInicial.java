/**
 * Pacote principal do jogo, contendo as classes responsáveis pela interface, lógica e
 * controle do fluxo do jogo.
 */
package main;

import javax.swing.*;
import java.awt.*;
import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

/**
 * Classe responsável por exibir a tela inicial do jogo "Cata-Frutas".
 */
public class TelaInicial extends JFrame {

    /** Imagem de fundo da tela inicial. */
    private Image fundo;
    private Clip musicaFundo;
    private Clip somClique;

    /**
     * Construtor padrão que inicializa a tela inicial do jogo.
     * Define as propriedades da janela e adiciona os componentes à interface.
     * Carrega a imagem de fundo da tela inicial.
     */
    public TelaInicial() {
        setTitle("Cata-Frutas");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tocarMusicaDeFundo("Sons/somJogo.wav"); // Caminho do arquivo WAV de fundo

        // Carregar a imagem de fundo
        try {
            fundo = ImageIO.read(new File("Imagens/fundo1.jpg")); // Caminho da imagem de fundo
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Imagem de fundo não encontrada!", "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        // Criação dos botões
        JButton botaoIniciar = new JButton("Iniciar Jogo");
        JButton botaoConfiguracoes = new JButton("Configurações");
        JButton botaoComoJogar = new JButton("Como jogar?");

        // Definindo tamanho dos botões
        botaoIniciar.setPreferredSize(new Dimension(150, 40));
        botaoConfiguracoes.setPreferredSize(new Dimension(150, 40));
        botaoComoJogar.setPreferredSize(new Dimension(150, 40)); // Adicionado tamanho ao botão "Como jogar"

        // Ações dos botões
        botaoIniciar.addActionListener(e -> {
            tocarSomClique("Sons/somClique.wav");
            new TelaIniciarJogo(this, new TelaConfiguracoes(this)).setVisible(true);
            this.setVisible(false);
        });

        botaoConfiguracoes.addActionListener(e -> {
            tocarSomClique("Sons/somClique.wav");
            new TelaConfiguracoes(this).setVisible(true);
            this.setVisible(false);
        });
        
        botaoComoJogar.addActionListener(e -> {
            tocarSomClique("Sons/somClique.wav");
            new TelaComoJogar(this).setVisible(true);
            this.setVisible(false);
        });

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
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        // Adiciona os botões ao painel
        painel.add(botaoIniciar, gbc);
        gbc.gridy = 1;
        painel.add(botaoConfiguracoes, gbc);
        gbc.gridy = 2; // Adiciona o botão "Como jogar"
        painel.add(botaoComoJogar, gbc);

        add(painel);
    }

    /**
     * Inicia a reprodução de música de fundo a partir do arquivo de áudio especificado.
     * A música é configurada para repetir continuamente enquanto o jogo está ativo.
     *
     * @param caminhoArquivo o caminho para o arquivo de áudio que será reproduzido como música de fundo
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
     * Reproduz um som de clique a partir do arquivo de áudio especificado.
     * Este som é reproduzido uma única vez, normalmente usado para ações ou interações.
     *
     * @param caminhoArquivo o caminho para o arquivo de áudio que será reproduzido como som de clique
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
     * Para a reprodução da música de fundo caso esteja em execução. Este método é útil 
     * para pausar ou finalizar a música quando necessário, mas mantém o clip aberto 
     * para reinício posterior, se desejado.
     */
    private void pararMusicaDeFundo() {
        if (musicaFundo != null && musicaFundo.isRunning()) {
            musicaFundo.stop(); // Para a música
            // Você pode manter o clip aberto se quiser tocar novamente depois
            // musicaFundo.close(); // Isso deve ser chamado quando o jogo for encerrado
        }
    }

    /**
     * Libera recursos de áudio ao fechar a interface, garantindo que a música de fundo 
     * pare ao encerrar a janela do jogo.
     */
    @Override
    public void dispose() {
        super.dispose();
        pararMusicaDeFundo(); // Libere a música de fundo ao fechar
    }

    /**
     * Método principal que inicializa a aplicação.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaInicial().setVisible(true));
    }
}
