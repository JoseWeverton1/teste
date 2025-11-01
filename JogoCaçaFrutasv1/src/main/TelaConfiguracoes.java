/**
 * Pacote principal do jogo, contendo as classes responsáveis pela interface, lógica e
 * controle do fluxo do jogo.
 */

package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

/**
 * A classe TelaConfiguracoes é responsável por gerenciar a interface gráfica
 * de configurações do jogo, utilizando diversos componentes Swing.
 */

public class TelaConfiguracoes extends JFrame {

    // Componentes da interface
    public JTextField campoDimensao;
    private JTextField campoPedras;
    public JTextField campoFrutasOuroTotal;
    private JTextField campoFrutasOuroInicial;
    private JTextField campoFrutasAgilidadeTotal;
    private JTextField campoFrutasAgilidadeInicial;
    private JTextField campoFrutasForcaTotal;
    private JTextField campoFrutasForcaInicial;
    private JTextField campoFrutasAntidotoTotal;
    private JTextField campoFrutasAntidotoInicial;
    private JTextField campoAmoraTotal;
    private JTextField campoAmoraInicial;
    private JTextField campoAcerolaTotal;
    private JTextField campoAcerolaInicial;
    private JTextField campoGoiabaTotal;
    private JTextField campoGoiabaInicial;
    private JTextField campoCapacidadeMochila;
    private JTextField campoPorcentagemBichadas;
    private TelaInicial telaInicial;
    private String[][] mapa; // Campo para armazenar o mapa gerado
    private JLabel[][] labelsMapa;
    
    private Clip musicaFundo;
    private Clip somClique;

    private Random random;

    // Imagens para os elementos do mapa
    private ImageIcon pedraIcon, frutaOuroIcon, frutaAgilidadeIcon, frutaForcaIcon, frutaAntidotoIcon, frutaBichadaIcon,
            frutaAcerolaIcon, frutaAmoraIcon, frutaGoiabaIcon, fundoIcon, vazioIcon;
    /**
     * Construtor da classe TelaConfiguracoes.
     * Inicializa a tela de configurações e define os componentes da interface.
     * 
     * @param telaInicial Referência para a tela inicial do jogo.
     */

    public TelaConfiguracoes(TelaInicial telaInicial) {
        this.telaInicial = telaInicial;
        random = new Random();
        setTitle("Configurações do Jogo Cata-Frutas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Carregando as imagens
        carregarImagens();
        
        Font fontNegrito = new Font("Arial", Font.BOLD, 16); // Arial, Negrito, Tamanho 16
        Color cor = new Color(35, 87, 89);

        // Painel principal com GridBagLayout
        JPanel painelPrincipal = new BackgroundPanel("Imagens\\fundo1.jpg");
        painelPrincipal.setLayout(new GridBagLayout()); // Manter o layout para os componentes
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Primeira linha: Dimensão e número de pedras
        JLabel labelDimensao = new JLabel("Dimensão da floresta 3 até 5(m): ");
        labelDimensao.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelDimensao.setFont(fontNegrito);
        labelDimensao.setOpaque(true); // Tornar o JLabel opaco
        labelDimensao.setBackground(cor); // Definir a cor de fundo
        campoDimensao = new JTextField(5);
        
        
        JLabel labelPedras = new JLabel("Número de pedras: ");
        labelPedras.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelPedras.setFont(fontNegrito);
        labelPedras.setOpaque(true); // Tornar o JLabel opaco
        labelPedras.setBackground(cor); // Definir a cor de fundo
        campoPedras = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelPrincipal.add(labelDimensao, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoDimensao, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        painelPrincipal.add(labelPedras, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoPedras, gbc);

        // Tabela para frutas
        JLabel labelFrutas = new JLabel("Frutas");
        labelFrutas.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelFrutas.setFont(fontNegrito);
        labelFrutas.setOpaque(true); // Tornar o JLabel opaco
        labelFrutas.setBackground(cor); // Definir a cor de fundo
        
        
        JLabel labelTotal = new JLabel("Total");
        labelTotal.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelTotal.setFont(fontNegrito);
        labelTotal.setOpaque(true); // Tornar o JLabel opaco
        labelTotal.setBackground(cor); // Definir a cor de fundo
        labelTotal.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel labelInicial = new JLabel("Inicial");
        labelInicial.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelInicial.setFont(fontNegrito);
        labelInicial.setOpaque(true); // Tornar o JLabel opaco
        labelInicial.setBackground(cor); // Definir a cor de fundo
        labelInicial.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 2;
        painelPrincipal.add(labelFrutas, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(labelTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(labelInicial, gbc);

        // Frutas Ouro
        JLabel labelFrutasOuro = new JLabel("Frutas Ouro: ");
        labelFrutasOuro.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelFrutasOuro.setFont(fontNegrito);
        labelFrutasOuro.setOpaque(true); // Tornar o JLabel opaco
        labelFrutasOuro.setBackground(cor); // Definir a cor de fundo

        campoFrutasOuroTotal = new JTextField(5);
        campoFrutasOuroInicial = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 3;
        painelPrincipal.add(labelFrutasOuro, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoFrutasOuroTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(campoFrutasOuroInicial, gbc);

        // Frutas Agilidade
        JLabel labelFrutasAgilidade = new JLabel("Frutas de Agilidade: ");
        labelFrutasAgilidade.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelFrutasAgilidade.setFont(fontNegrito);
        labelFrutasAgilidade.setOpaque(true); // Tornar o JLabel opaco
        labelFrutasAgilidade.setBackground(cor); // Definir a cor de fundo
        campoFrutasAgilidadeTotal = new JTextField(5);
        campoFrutasAgilidadeInicial = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 4;
        painelPrincipal.add(labelFrutasAgilidade, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoFrutasAgilidadeTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(campoFrutasAgilidadeInicial, gbc);

        // Frutas Força
        JLabel labelFrutasForca = new JLabel("Frutas de Força: ");
        labelFrutasForca.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelFrutasForca.setFont(fontNegrito);
        labelFrutasForca.setOpaque(true); // Tornar o JLabel opaco
        labelFrutasForca.setBackground(cor); // Definir a cor de fundo
        campoFrutasForcaTotal = new JTextField(5);
        campoFrutasForcaInicial = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 5;
        painelPrincipal.add(labelFrutasForca, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoFrutasForcaTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(campoFrutasForcaInicial, gbc);

        // Frutas Antídoto
        JLabel labelFrutasAntidoto = new JLabel("Frutas de Antídoto: ");
        labelFrutasAntidoto.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelFrutasAntidoto.setFont(fontNegrito);
        labelFrutasAntidoto.setOpaque(true); // Tornar o JLabel opaco
        labelFrutasAntidoto.setBackground(cor); // Definir a cor de fundo
        campoFrutasAntidotoTotal = new JTextField(5);
        campoFrutasAntidotoInicial = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 6;
        painelPrincipal.add(labelFrutasAntidoto, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoFrutasAntidotoTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(campoFrutasAntidotoInicial, gbc);

        JLabel labelAmora = new JLabel("Amora: ");
        labelAmora.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelAmora.setFont(fontNegrito);
        labelAmora.setOpaque(true); // Tornar o JLabel opaco
        labelAmora.setBackground(cor); // Definir a cor de fundo
        campoAmoraTotal = new JTextField(5);
        campoAmoraInicial = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 7;
        painelPrincipal.add(labelAmora, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoAmoraTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(campoAmoraInicial, gbc);

        JLabel labelAcerola = new JLabel("Acerola: ");
        labelAcerola.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelAcerola.setFont(fontNegrito);
        labelAcerola.setOpaque(true); // Tornar o JLabel opaco
        labelAcerola.setBackground(cor); // Definir a cor de fundo
        campoAcerolaTotal = new JTextField(5);
        campoAcerolaInicial = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 8;
        painelPrincipal.add(labelAcerola, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoAcerolaTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(campoAcerolaInicial, gbc);

        JLabel labelGoiaba = new JLabel("Goiaba: ");
        labelGoiaba.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelGoiaba.setFont(fontNegrito);
        labelGoiaba.setOpaque(true); // Tornar o JLabel opaco
        labelGoiaba.setBackground(cor); // Definir a cor de fundo
        campoGoiabaTotal = new JTextField(5);
        campoGoiabaInicial = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 9;
        painelPrincipal.add(labelGoiaba, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoGoiabaTotal, gbc);
        gbc.gridx = 2;
        painelPrincipal.add(campoGoiabaInicial, gbc);

        // Capacidade da mochila
        JLabel labelCapacidadeMochila = new JLabel("Capacidade da mochila: ");
        labelCapacidadeMochila.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelCapacidadeMochila.setFont(fontNegrito);
        labelCapacidadeMochila.setOpaque(true); // Tornar o JLabel opaco
        labelCapacidadeMochila.setBackground(cor); // Definir a cor de fundo
        campoCapacidadeMochila = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 10;
        painelPrincipal.add(labelCapacidadeMochila, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoCapacidadeMochila, gbc);

        // Porcentagem de frutas bichadas
        JLabel labelPorcentagemBichadas = new JLabel("Porcentagem de frutas bichadas: ");
        labelPorcentagemBichadas.setForeground(Color.WHITE); // Mudar cor do texto para branco
        labelPorcentagemBichadas.setFont(fontNegrito);
        labelPorcentagemBichadas.setOpaque(true); // Tornar o JLabel opaco
        labelPorcentagemBichadas.setBackground(cor); // Definir a cor de fundo
        campoPorcentagemBichadas = new JTextField(5);

        gbc.gridx = 0;
        gbc.gridy = 11;
        painelPrincipal.add(labelPorcentagemBichadas, gbc);
        gbc.gridx = 1;
        painelPrincipal.add(campoPorcentagemBichadas, gbc);

        // Botões separados
        JButton botaoSalvar = new JButton("Salvar Configuração");
        JButton botaoMostrarMapa = new JButton("Mostrar Mapa");
        JButton botaoCarregar = new JButton("Carregar Configuração");

        // Posicionar os botões no painel
        gbc.gridx = 0;
        gbc.gridy = 12;
        gbc.gridwidth = 1;
        painelPrincipal.add(botaoSalvar, gbc);

        gbc.gridx = 1;
        painelPrincipal.add(botaoMostrarMapa, gbc);

        gbc.gridx = 2;
        painelPrincipal.add(botaoCarregar, gbc);

        // Adicionando o painel à janela
        add(painelPrincipal);

        // Ação do botão "Salvar Configuração"
        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	tocarSomClique("Sons\\somClique.wav");
                if (validarConfiguracao()) {
                    salvarConfiguracao();
                }
            }
        });

        // Ação do botão "Mostrar Mapa"
        botaoMostrarMapa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	tocarSomClique("Sons\\somClique.wav");
                if (validarConfiguracao()) {
                    mostrarMapa();
                }
            }
        });

        // Ação do botão "Carregar Configuração"
        botaoCarregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	tocarSomClique("Sons\\somClique.wav");
                carregarConfiguracao();
            }
        });

        JButton botaoVoltar = new JButton("Voltar para Tela Inicial");
        gbc.gridx = 0;
        gbc.gridy = 14;
        gbc.gridwidth = 3;
        painelPrincipal.add(botaoVoltar, gbc);

        // Ação do botão "Voltar"
        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	tocarSomClique("Sons\\somClique.wav");
            	
            	voltarTelaInicial();
                
            }
        });
     
    }
    /**
     * Retorna o usuário para a tela inicial, tornando a tela inicial visível e
     * encerrando a tela atual de iniciar jogo.
     */
    private void voltarTelaInicial() {
        // Volta para a tela inicial
        telaInicial.setVisible(true);
        this.dispose(); // Fecha a tela de iniciar jogo
    }
    /**
     * Reproduz um som de clique usando o arquivo de áudio especificado.
     * Tenta abrir e tocar o som a partir do caminho fornecido.
     * Em caso de erro ao carregar o arquivo de áudio, exibe o rastreamento de pilha de exceção.
     *
     * @param caminhoArquivo Caminho do arquivo de áudio a ser reproduzido.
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
     * Carrega as imagens usadas no jogo (pedras, frutas, fundo, etc.).
     * As imagens são dimensionadas para o tamanho adequado para a interface.
     */

    public void carregarImagens() {
    	int tamanhoImagem = 100;
    	
        // Carregando as imagens dos recursos
    	pedraIcon = new ImageIcon(new ImageIcon("Imagens\\pedra.webp").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaOuroIcon = new ImageIcon(new ImageIcon("Imagens\\maracuja.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaAgilidadeIcon = new ImageIcon(new ImageIcon("Imagens\\abacate.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaForcaIcon = new ImageIcon(new ImageIcon("Imagens\\coco.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaAntidotoIcon = new ImageIcon(new ImageIcon("Imagens\\laranja.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaBichadaIcon = new ImageIcon(new ImageIcon("Imagens\\bau.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaAmoraIcon = new ImageIcon(new ImageIcon("Imagens\\amora.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaAcerolaIcon = new ImageIcon(new ImageIcon("Imagens\\acerola.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        frutaGoiabaIcon = new ImageIcon(new ImageIcon("Imagens\\goiaba.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        fundoIcon = new ImageIcon(new ImageIcon("Imagens\\fundo1.jpg").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
        vazioIcon = new ImageIcon(new ImageIcon("Imagens\\arvore.png").getImage().getScaledInstance(tamanhoImagem, tamanhoImagem, Image.SCALE_SMOOTH));
    }
    /**
     * Um painel personalizado que permite definir uma imagem de fundo.
     * A imagem é carregada a partir de um arquivo no caminho especificado.
     */
    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        /**
         * Cria um novo painel com uma imagem de fundo.
         *
         * @param filePath O caminho do arquivo da imagem a ser usada como fundo.
         */
        public BackgroundPanel(String filePath) {
            try {
                backgroundImage = new ImageIcon(filePath).getImage();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /**
         * Desenha a imagem de fundo no painel.
         * Este método é chamado automaticamente pelo sistema de pintura Swing.
         *
         * @param g O objeto Graphics utilizado para desenhar no painel.
         */
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    /**
     * Valida as configurações inseridas pelo usuário, verificando, por exemplo,
     * se os valores numéricos são válidos e se a quantidade inicial de frutas não
     * excede a quantidade total.
     * 
     * @return true se as configurações forem válidas, false caso contrário.
     */

    private boolean validarConfiguracao() {
        try {
            int dimensao = Integer.parseInt(campoDimensao.getText());
            int pedras = Integer.parseInt(campoPedras.getText());
            int ouroTotal = Integer.parseInt(campoFrutasOuroTotal.getText());
            int ouroInicial = Integer.parseInt(campoFrutasOuroInicial.getText());
            int agilidadeTotal = Integer.parseInt(campoFrutasAgilidadeTotal.getText());
            int agilidadeInicial = Integer.parseInt(campoFrutasAgilidadeInicial.getText());
            int forcaTotal = Integer.parseInt(campoFrutasForcaTotal.getText());
            int forcaInicial = Integer.parseInt(campoFrutasForcaInicial.getText());
            int antidotoTotal = Integer.parseInt(campoFrutasAntidotoTotal.getText());
            int antidotoInicial = Integer.parseInt(campoFrutasAntidotoInicial.getText());
            int amoraTotal = Integer.parseInt(campoAmoraTotal.getText());
            int amoraInicial = Integer.parseInt(campoAmoraInicial.getText());
            int acerolaTotal = Integer.parseInt(campoAcerolaTotal.getText());
            int acerolaInicial = Integer.parseInt(campoAcerolaInicial.getText());
            int goiabaTotal = Integer.parseInt(campoGoiabaTotal.getText());
            int goiabaInicial = Integer.parseInt(campoGoiabaInicial.getText());
            int porcentagemBichadas = Integer.parseInt(campoPorcentagemBichadas.getText());

            // Verifica se a dimensão é menor que 3
            if (dimensao < 3 || dimensao > 5) {
                JOptionPane.showMessageDialog(this, "A dimensão da floresta deve ser no mínimo 3 ou no máximo 5.");
                return false;
            }

            // Garantindo que o número de frutas de ouro seja no mínimo 1
            if (ouroTotal < 1) {
                JOptionPane.showMessageDialog(this, "O número total de frutas de ouro deve ser no mínimo 1.");
                return false;
            }

            // Verificando se a quantidade inicial é maior que o total
            if (ouroInicial > ouroTotal || agilidadeInicial > agilidadeTotal ||
                    forcaInicial > forcaTotal || antidotoInicial > antidotoTotal || acerolaInicial > acerolaTotal || 
                    amoraInicial > amoraTotal || goiabaInicial > goiabaTotal) {
                JOptionPane.showMessageDialog(this, "A quantidade inicial de frutas não pode ser maior que o total.");
                return false;
            }

            if (porcentagemBichadas < 0 || porcentagemBichadas > 10) {
                JOptionPane.showMessageDialog(this, "A porcentagem de frutas bichadas deve ser entre 0 e 10.");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Insira valores numéricos válidos.");
            return false;
        }
    }
    /**
     * Obtém a dimensão a partir do campo de texto.
     *
     * @return A dimensão como um inteiro, extraída do campo de texto.
     * @throws NumberFormatException Se o texto no campo de dimensão não puder ser convertido para um inteiro.
     */
    public int obterDimensao() {
        return Integer.parseInt(campoDimensao.getText());
    }
    /**
     * Obtém a capacidade da mochila a partir do campo de texto.
     *
     * @return A capacidade da mochila como um inteiro, extraída do campo de texto.
     * @throws NumberFormatException Se o texto no campo de capacidade da mochila não puder ser convertido para um inteiro.
     */
    public int obterMochila() {
        return Integer.parseInt(campoCapacidadeMochila.getText());
    }


    /**
     * Salva as configurações atuais em um arquivo de texto na pasta "configuracoes".
     * O usuário pode escolher o nome do arquivo.
     */

    private void salvarConfiguracao() {
        // Cria o diretório "configuracoes" se ele não existir
        File diretorio = new File("configuracoes");
        if (!diretorio.exists()) {
            diretorio.mkdir();
        }

        // Solicitar ao usuário um nome de arquivo
        String nomeArquivo = JOptionPane.showInputDialog(this, "Insira o nome do arquivo:", "Salvar Configuração", JOptionPane.QUESTION_MESSAGE);
        if (nomeArquivo == null || nomeArquivo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome do arquivo inválido. Configuração não salva.");
            return;
        }

        // Salvar o arquivo dentro da pasta "configuracoes"
        File arquivo = new File(diretorio, nomeArquivo + ".txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
            writer.write("dimensao " + campoDimensao.getText() + "\n");
            writer.write("pedras " + campoPedras.getText() + "\n");
            writer.write("frutasOuro " + campoFrutasOuroTotal.getText() + " " + campoFrutasOuroInicial.getText() + "\n");
            writer.write("frutasAgilidade " + campoFrutasAgilidadeTotal.getText() + " " + campoFrutasAgilidadeInicial.getText() + "\n");
            writer.write("frutasForca " + campoFrutasForcaTotal.getText() + " " + campoFrutasForcaInicial.getText() + "\n");
            writer.write("frutasAntidoto " + campoFrutasAntidotoTotal.getText() + " " + campoFrutasAntidotoInicial.getText() + "\n");
            writer.write("frutasAmora " + campoAmoraTotal.getText() + " " + campoAmoraInicial.getText() + "\n");
            writer.write("frutasAcerola " + campoAcerolaTotal.getText() + " " + campoAcerolaInicial.getText() + "\n");
            writer.write("frutasGoiaba " + campoGoiabaTotal.getText() + " " + campoGoiabaInicial.getText() + "\n");
            writer.write("capacidadeMochila " + campoCapacidadeMochila.getText() + "\n");
            writer.write("porcentagemBichadas " + campoPorcentagemBichadas.getText() + "\n");
            JOptionPane.showMessageDialog(this, "Configuração salva com sucesso");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar a configuração: " + e.getMessage());
        }
    }

    /**
     * Carrega uma configuração de um arquivo previamente salvo na pasta "configuracoes".
     * O usuário pode escolher qual arquivo deseja carregar.
     */

    private void carregarConfiguracao() {
        File diretorio = new File("configuracoes");
        
        // Verificar se o diretório existe e contém arquivos
        if (!diretorio.exists() || !diretorio.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Nenhuma configuração encontrada.");
            return;
        }
        
        // Listar todos os arquivos .txt no diretório
        File[] arquivos = diretorio.listFiles((dir, name) -> name.endsWith(".txt"));
        
        if (arquivos == null || arquivos.length == 0) {
            JOptionPane.showMessageDialog(this, "Nenhuma configuração encontrada.");
            return;
        }
        
        // Criar um array com os nomes dos arquivos para exibição
        String[] nomesArquivos = new String[arquivos.length];
        for (int i = 0; i < arquivos.length; i++) {
            nomesArquivos[i] = arquivos[i].getName();
        }

        // Exibir os nomes dos arquivos em um diálogo para o usuário escolher
        String arquivoEscolhido = (String) JOptionPane.showInputDialog(this, 
                "Escolha um arquivo para carregar:", 
                "Carregar Configuração", 
                JOptionPane.PLAIN_MESSAGE, 
                null, 
                nomesArquivos, 
                nomesArquivos[0]);

        // Se o usuário não selecionar um arquivo, não fazer nada
        if (arquivoEscolhido == null) {
            return;
        }

        // Carregar o arquivo escolhido
        File arquivo = new File(diretorio, arquivoEscolhido);
        
        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(" ");
                switch (partes[0]) {
                    case "dimensao":
                        campoDimensao.setText(partes[1]);
                        break;
                    case "pedras":
                        campoPedras.setText(partes[1]);
                        break;
                    case "frutasOuro":
                        campoFrutasOuroTotal.setText(partes[1]);
                        campoFrutasOuroInicial.setText(partes[2]);
                        break;
                    case "frutasAgilidade":
                        campoFrutasAgilidadeTotal.setText(partes[1]);
                        campoFrutasAgilidadeInicial.setText(partes[2]);
                        break;
                    case "frutasForca":
                        campoFrutasForcaTotal.setText(partes[1]);
                        campoFrutasForcaInicial.setText(partes[2]);
                        break;
                    case "frutasAmora":
                        campoAmoraTotal.setText(partes[1]);
                        campoAmoraInicial.setText(partes[2]);
                        break;
                    case "frutasAcerola":
                        campoAcerolaTotal.setText(partes[1]);
                        campoAcerolaInicial.setText(partes[2]);
                        break;
                    case "frutasGoiaba":
                        campoGoiabaTotal.setText(partes[1]);
                        campoGoiabaInicial.setText(partes[2]);
                        break;
                    case "frutasAntidoto":
                        campoFrutasAntidotoTotal.setText(partes[1]);
                        campoFrutasAntidotoInicial.setText(partes[2]);
                        break;
                    case "capacidadeMochila":
                        campoCapacidadeMochila.setText(partes[1]);
                        break;
                    case "porcentagemBichadas":
                        campoPorcentagemBichadas.setText(partes[1]);
                        break;
                }
            }
            JOptionPane.showMessageDialog(this, "Configuração carregada com sucesso!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar a configuração: " + e.getMessage());
        }
    }
    

    
    /**
     * Exibe o mapa do jogo de acordo com as configurações inseridas pelo usuário.
     * As frutas, pedras e espaços vazios são representados graficamente.
     */

    public JPanel mostrarMapa() {
        try {
            int dimensao = Integer.parseInt(campoDimensao.getText());
            int numeroPedras = Integer.parseInt(campoPedras.getText());
            int totalFrutasOuro = Integer.parseInt(campoFrutasOuroTotal.getText());
            int totalFrutasAgilidade = Integer.parseInt(campoFrutasAgilidadeTotal.getText());
            int totalFrutasForca = Integer.parseInt(campoFrutasForcaTotal.getText());
            int totalFrutasAntidoto = Integer.parseInt(campoFrutasAntidotoTotal.getText());
            int totalAmora = Integer.parseInt(campoAmoraTotal.getText());
            int totalAcerola = Integer.parseInt(campoAcerolaTotal.getText());
            int totalGoiaba = Integer.parseInt(campoGoiabaTotal.getText());
            int porcentagemBichadas = Integer.parseInt(campoPorcentagemBichadas.getText());
            
            int totalFrutas = totalFrutasOuro + totalFrutasAgilidade + totalFrutasForca + totalFrutasAntidoto + totalAmora + totalAcerola + totalGoiaba;
            int totalBichadas = (int) Math.round((totalFrutas * porcentagemBichadas) / 100.0);
            
            String[][] mapa = new String[dimensao][dimensao];
            boolean[][] temFrutaBichada = new boolean[dimensao][dimensao];
            labelsMapa = new JLabel[dimensao][dimensao]; // Matriz para armazenar os JLabels
            
            this.mapa = mapa; 

            for (int i = 0; i < dimensao; i++) {
                for (int j = 0; j < dimensao; j++) {
                    mapa[i][j] = " ";
                }
            }

            for (int i = 0; i < numeroPedras; i++) {
                int x, y;
                do {
                    x = random.nextInt(dimensao);
                    y = random.nextInt(dimensao);
                } while (!mapa[x][y].equals(" "));
                mapa[x][y] = "pedra";
            }

            adicionarFrutas(mapa, "maracuja", totalFrutasOuro, dimensao);
            adicionarFrutas(mapa, "abacate", totalFrutasAgilidade, dimensao);
            adicionarFrutas(mapa, "coco", totalFrutasForca, dimensao);
            adicionarFrutas(mapa, "laranja", totalFrutasAntidoto, dimensao);
            adicionarFrutas(mapa, "amora", totalAmora, dimensao);
            adicionarFrutas(mapa, "acerola", totalAcerola, dimensao);
            adicionarFrutas(mapa, "goiaba", totalGoiaba, dimensao);

            for (int i = 0; i < totalBichadas; i++) {
                int x, y;
                do {
                    x = random.nextInt(dimensao);
                    y = random.nextInt(dimensao);
                } while (temFrutaBichada[x][y] || mapa[x][y].equals(" ") || mapa[x][y].equals("P"));
                temFrutaBichada[x][y] = true;
            }
         

            JPanel painelFundo = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.drawImage(fundoIcon.getImage(), 0, 0, getWidth(), getHeight(), this);
                }
            };
            painelFundo.setLayout(new GridLayout(dimensao, dimensao, 10, 10));

            for (int i = 0; i < dimensao; i++) {
                for (int j = 0; j < dimensao; j++) {
                    JLabel label = new JLabel();
                    label.setHorizontalAlignment(SwingConstants.CENTER);
                    label.setVerticalAlignment(SwingConstants.CENTER);

                    switch (mapa[i][j]) {
                        case "pedra":
                            label.setIcon(pedraIcon);
                            break;
                        case "maracuja":
                            label.setIcon(frutaOuroIcon);
                            break;
                        case "abacate":
                            label.setIcon(frutaAgilidadeIcon);
                            break;
                        case "coco":
                            label.setIcon(frutaForcaIcon);
                            break;
                        case "laranja":
                            label.setIcon(frutaAntidotoIcon);
                            break;
                        case "amora":
                            label.setIcon(frutaAmoraIcon);
                            break;
                        case "acerola":
                            label.setIcon(frutaAcerolaIcon);
                            break;
                        case "goiaba":
                            label.setIcon(frutaGoiabaIcon);
                            break;
                        default:
                            label.setIcon(vazioIcon);
                    }

                    if (temFrutaBichada[i][j]) {
                        label.setIcon(frutaBichadaIcon);
                    }

                    label.putClientProperty("coordenadaX", i);
                    label.putClientProperty("coordenadaY", j);
                    label.putClientProperty("tipo", mapa[i][j]);

                    labelsMapa[i][j] = label; // Armazena o JLabel para referência futura
                    
                    painelFundo.add(label);
                }
            }

            JFrame frameMapa = new JFrame("Mapa do Jogo");
            frameMapa.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frameMapa.setSize(600, 600);
            frameMapa.add(painelFundo);
            frameMapa.setVisible(true);

            return painelFundo;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Erro ao processar os dados do mapa: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    /**
     * Obtém o mapa atual.
     *
     * @return Uma matriz bidimensional de strings representando o mapa.
     */
    public String[][] getMapa() {
        return mapa;
    }

    /**
     * Adiciona um tipo específico de fruta em locais aleatórios no mapa.
     *
     * @param mapa O mapa onde as frutas serão colocadas.
     * @param tipoFruta O tipo de fruta a ser adicionada.
     * @param quantidade A quantidade de frutas a ser adicionada.
     * @param dimensao A dimensão do mapa (número de linhas/colunas).
     */
    private void adicionarFrutas(String[][] mapa, String tipoFruta, int quantidade, int dimensao) {
        List<Point> posicoesDisponiveis = new ArrayList<>();

        // Adiciona todas as posições disponíveis
        for (int i = 0; i < dimensao; i++) {
            for (int j = 0; j < dimensao; j++) {
                if (mapa[i][j].equals(" ")) {
                    posicoesDisponiveis.add(new Point(i, j));
                }
            }
        }

        Collections.shuffle(posicoesDisponiveis); // Embaralha as posições

        // Adiciona as frutas nas posições disponíveis
        for (int i = 0; i < Math.min(quantidade, posicoesDisponiveis.size()); i++) {
            Point p = posicoesDisponiveis.get(i);
            mapa[p.x][p.y] = tipoFruta;
        }
    }
    
    private int totalFrutasOuro; // Adicione esta variável
    /**
     * Carrega as configurações do mapa a partir de um arquivo.
     *
     * @param nomeMapa O nome do arquivo que contém as configurações do mapa.
     * @throws IOException Se ocorrer um erro ao ler o arquivo.
     * @throws IllegalArgumentException Se houver um erro ao extrair números das linhas do arquivo.
     */
    public void carregarMapa(String nomeMapa) {
        File arquivoMapa = new File("configuracoes/" + nomeMapa);
        try (BufferedReader br = new BufferedReader(new FileReader(arquivoMapa))) {
            campoDimensao.setText(extrairNumero(br.readLine()));
            campoPedras.setText(extrairNumero(br.readLine()));
            
            // Carregar e armazenar o total de frutas ouro
            totalFrutasOuro = Integer.parseInt(extrairNumero(br.readLine())); // Armazena o total de frutas ouro
            campoFrutasOuroTotal.setText(String.valueOf(totalFrutasOuro));
            
            campoFrutasAgilidadeTotal.setText(extrairNumero(br.readLine()));
            campoFrutasForcaTotal.setText(extrairNumero(br.readLine()));
            campoFrutasAntidotoTotal.setText(extrairNumero(br.readLine()));
            campoAmoraTotal.setText(extrairNumero(br.readLine()));
            campoAcerolaTotal.setText(extrairNumero(br.readLine()));
            campoGoiabaTotal.setText(extrairNumero(br.readLine()));
            campoPorcentagemBichadas.setText(extrairNumero(br.readLine()));
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar o mapa: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Erro ao extrair número: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Retorna o total de frutas ouro carregadas do mapa.
     *
     * @return O total de frutas ouro.
     */
    // Método para retornar o total de frutas ouro
    public int getTotalFrutasOuro() {
        return totalFrutasOuro;
    }

    /**
     * Extrai um número de uma linha de texto.
     *
     * @param linha A linha de texto da qual extrair o número.
     * @return A última parte da linha, que deve ser um número.
     * @throws IllegalArgumentException Se a linha estiver vazia ou nula.
     */
    // Método auxiliar para extrair apenas o número de uma string
    private String extrairNumero(String linha) {
        if (linha == null || linha.trim().isEmpty()) {
            throw new IllegalArgumentException("Linha vazia ou nula ao extrair número");
        }
        String[] partes = linha.split(" ");
        return partes[partes.length - 1]; // Retorna a última parte que deve ser o número
    }
    /**
     * Obtém os rótulos do mapa.
     *
     * @return Uma matriz bidimensional de JLabel representando os rótulos do mapa.
     */

    public JLabel[][] getLabelsMapa() {
        return labelsMapa;
    }
    /**
     * Obtém o campo de texto que exibe o total de frutas ouro.
     *
     * @return O campo de texto correspondente ao total de frutas ouro.
     */
    public JTextField getFrutaOuro() {
        return campoFrutasOuroTotal;
    }
    /**
     * Obtém o ícone da pedra.
     *
     * @return O ícone da pedra.
     */
    public ImageIcon getPedraIcon() { return pedraIcon; }

    /**
     * Obtém o ícone da fruta ouro.
     *
     * @return O ícone da fruta ouro.
     */
    public ImageIcon getFrutaOuroIcon() { return frutaOuroIcon; }

    /**
     * Obtém o ícone da fruta agilidade.
     *
     * @return O ícone da fruta agilidade.
     */
    public ImageIcon getFrutaAgilidadeIcon() { return frutaAgilidadeIcon; }

    /**
     * Obtém o ícone da fruta força.
     *
     * @return O ícone da fruta força.
     */
    public ImageIcon getFrutaForcaIcon() { return frutaForcaIcon; }

    /**
     * Obtém o ícone da fruta antídoto.
     *
     * @return O ícone da fruta antídoto.
     */
    public ImageIcon getFrutaAntidotoIcon() { return frutaAntidotoIcon; }

    /**
     * Obtém o ícone da fruta bichada.
     *
     * @return O ícone da fruta bichada.
     */
    public ImageIcon getFrutaBichadaIcon() { return frutaBichadaIcon; }

    /**
     * Obtém o ícone da fruta amora.
     *
     * @return O ícone da fruta amora.
     */
    public ImageIcon getFrutaAmoraIcon() { return frutaAmoraIcon; }

    /**
     * Obtém o ícone da fruta acerola.
     *
     * @return O ícone da fruta acerola.
     */
    public ImageIcon getFrutaAcerolaIcon() { return frutaAcerolaIcon; }

    /**
     * Obtém o ícone da fruta goiaba.
     *
     * @return O ícone da fruta goiaba.
     */
    public ImageIcon getFrutaGoiabaIcon() { return frutaGoiabaIcon; }

    /**
     * Obtém o ícone do fundo.
     *
     * @return O ícone do fundo.
     */
    public ImageIcon getFundoIcon() { return fundoIcon; }

    /**
     * Obtém o ícone vazio.
     *
     * @return O ícone vazio.
     */
    public ImageIcon getVazioIcon() { return vazioIcon; }
    
    /**
     * Método principal para iniciar o aplicativo de configuração do jogo.
     * Inicializa a interface gráfica com a tela inicial e a tela de configurações.
     * 
     * @param args Argumentos da linha de comando (não utilizados).
     */

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                TelaInicial telaInicial = new TelaInicial(); // Cria a tela inicial
                telaInicial.setVisible(true); // Exibe a tela inicial
                new TelaConfiguracoes(telaInicial).setVisible(true); // Cria e exibe a tela de configurações
            }
        });
    }

}
