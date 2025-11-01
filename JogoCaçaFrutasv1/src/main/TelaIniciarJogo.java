/**
 * Pacote principal do jogo, contendo as classes responsáveis pela interface, lógica e
 * controle do fluxo do jogo.
 */
package main;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

/**
 * Classe responsável por exibir a tela para iniciar o jogo.
 */
public class TelaIniciarJogo extends JFrame {
    private JTextField campoJogador1;
    private JTextField campoJogador2;
    private JComboBox<String> comboMapas;
    private String jogador1Nome;
    private String jogador2Nome;
    private String mapaSelecionado;
    private TelaInicial telaInicial; // Referência à tela inicial
    private TelaConfiguracoes telaConfiguracoes; // Referência à tela de configurações
    private BufferedImage fundo; // Variável para armazenar a imagem de fundo
    
    private Clip musicaFundo;
    private Clip somClique;

    /**
     * Construtor que aceita TelaInicial e TelaConfiguracoes.
     */
    public TelaIniciarJogo(TelaInicial telaInicial, TelaConfiguracoes telaConfiguracoes) {
        this.telaInicial = telaInicial;
        this.telaConfiguracoes = telaConfiguracoes;

        // Carrega a imagem de fundo
        try {
            fundo = ImageIO.read(new File("Imagens\\fundo1.jpg")); // Substitua pelo caminho correto
        } catch (Exception e) {
            e.printStackTrace();
            fundo = new BufferedImage(600, 400, BufferedImage.TYPE_INT_RGB);
            Graphics g = fundo.getGraphics();
            g.setColor(Color.LIGHT_GRAY);
            g.fillRect(0, 0, 600, 400);
            g.dispose();
        }

        setTitle("Iniciar Jogo");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Font fontNegrito = new Font("Arial", Font.BOLD, 16); // Arial, Negrito, Tamanho 16
        Color corTexto = Color.WHITE; // Cor do texto
        Color corLabel = new Color(35, 87, 89); // Cor de fundo para os labels

        // Cria o painel de fundo
        JPanel painelFundo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Desenha a imagem de fundo
                g.drawImage(fundo, 0, 0, getWidth(), getHeight(), this);
            }
        };
        painelFundo.setLayout(new GridBagLayout());
        add(painelFundo, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos para nome dos jogadores
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel labelJogador1 = new JLabel("Nome Jogador 1:");
        labelJogador1.setFont(fontNegrito);
        labelJogador1.setForeground(corTexto);
        labelJogador1.setOpaque(true);
        labelJogador1.setBackground(corLabel);
        painelFundo.add(labelJogador1, gbc);

        campoJogador1 = new JTextField();
        gbc.gridx = 1;
        painelFundo.add(campoJogador1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel labelJogador2 = new JLabel("Nome Jogador 2:");
        labelJogador2.setFont(fontNegrito);
        labelJogador2.setForeground(corTexto);
        labelJogador2.setOpaque(true);
        labelJogador2.setBackground(corLabel);
        painelFundo.add(labelJogador2, gbc);

        campoJogador2 = new JTextField();
        gbc.gridx = 1;
        painelFundo.add(campoJogador2, gbc);

        // ComboBox para seleção de mapas
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel labelMapa = new JLabel("Selecionar Mapa:");
        labelMapa.setFont(fontNegrito);
        labelMapa.setForeground(corTexto);
        labelMapa.setOpaque(true);
        labelMapa.setBackground(corLabel);
        painelFundo.add(labelMapa, gbc);

        gbc.gridx = 1;
        comboMapas = new JComboBox<>();
        carregarMapas();
        painelFundo.add(comboMapas, gbc);

        // Painel para os botões "Iniciar Jogo" e "Mostrar Mapa"
        JPanel painelBotoes = new JPanel(new FlowLayout());

        JButton botaoIniciar = new JButton("Iniciar Jogo");
        botaoIniciar.addActionListener(e -> {
            tocarSomClique("Sons\\somClique.wav");
            iniciarJogo();
            
        });
        painelBotoes.add(botaoIniciar);

        JButton btnMostrarMapa = new JButton("Mostrar Mapa");
        btnMostrarMapa.addActionListener(e -> {
            tocarSomClique("Sons\\somClique.wav");
            mostrarMapa();
        });
        painelBotoes.add(btnMostrarMapa);

        // Adiciona o painel de botões à grade
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2; // Ocupa duas colunas
        painelFundo.add(painelBotoes, gbc);
        gbc.gridwidth = 1; // Reseta a largura para a próxima linha

        // Botão Voltar
        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.addActionListener(e -> {
            tocarSomClique("Sons\\somClique.wav");
            
            voltarTelaInicial();

        });
        gbc.gridy = 4; // Adiciona o botão na linha apropriada
        gbc.gridx = 0; // Centraliza na coluna 0
        gbc.gridwidth = 2; // Ocupa duas colunas
        gbc.anchor = GridBagConstraints.CENTER; // Centraliza o botão
        painelFundo.add(botaoVoltar, gbc);

        setVisible(true);
        setLocationRelativeTo(null);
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
     * Carrega os mapas disponíveis da pasta "configuracoes" e os adiciona ao componente comboBox.
     * Apenas arquivos com a extensão ".txt" serão considerados como mapas.
     * Exibe uma mensagem de erro se nenhum mapa for encontrado.
     */

    private void carregarMapas() {
        // Adiciona o mapa vermelho diretamente
        
        File diretorio = new File("configuracoes");
        File[] arquivos = diretorio.listFiles((dir, name) -> name.endsWith(".txt"));

        if (arquivos != null) {
            for (File arquivo : arquivos) {
                comboMapas.addItem(arquivo.getName());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum mapa encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * Inicia o jogo após validar os campos de entrada do usuário, incluindo nomes dos jogadores e mapa selecionado.
     * Se os campos estiverem vazios, exibe uma mensagem de erro. Caso contrário, cria uma nova tela de jogo (Principal)
     * e a exibe, encerrando a tela atual.
     */
    private void iniciarJogo() {
        jogador1Nome = campoJogador1.getText().trim();
        jogador2Nome = campoJogador2.getText().trim();
        mapaSelecionado = (String) comboMapas.getSelectedItem();

        if (jogador1Nome.isEmpty() || jogador2Nome.isEmpty() || mapaSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos!", "Erro", JOptionPane.ERROR_MESSAGE);
        } else {
            Principal telaJogo = new Principal(jogador1Nome, jogador2Nome, mapaSelecionado, telaConfiguracoes, telaInicial);
            telaJogo.setVisible(true);
            this.dispose();
        }
    }
    /**
     * Exibe uma pré-visualização do mapa atualmente selecionado no comboBox.
     * Carrega o mapa usando a tela de configurações (telaConfiguracoes) para visualização.
     * Exibe uma mensagem de erro se nenhum mapa estiver selecionado.
     */
    private void mostrarMapa() {
        String mapaSelecionado = (String) comboMapas.getSelectedItem();
        if (mapaSelecionado != null) {
            // Carregar configurações do mapa e mostrar o mapa
            telaConfiguracoes.carregarMapa(mapaSelecionado);
            telaConfiguracoes.mostrarMapa();
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um mapa para mostrar!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * Retorna o usuário para a tela inicial, tornando a tela inicial visível e fechando a tela atual.
     */
    private void voltarTelaInicial() {
        // Volta para a tela inicial
        telaInicial.setVisible(true);
        this.dispose(); // Fecha a tela de iniciar jogo
    }
    
    /**
     * Método principal para iniciar a aplicação para fins de teste. Cria uma instância de TelaInicial 
     * e TelaIniciarJogo.
     *
     * @param args argumentos de linha de comando, não utilizados
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Para testes, crie uma instância de TelaInicial ao iniciar
            TelaInicial telaInicial = new TelaInicial();
            new TelaIniciarJogo(telaInicial, new TelaConfiguracoes(telaInicial));
        });
    }
}