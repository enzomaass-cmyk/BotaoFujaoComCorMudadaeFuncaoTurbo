import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class BotaoFujao extends JFrame {

    private JButton botao;
    private JPanel painel;
    private JLabel labelPontos;
    private JLabel labelTempo;
    private JLabel labelNivel;

    private Random random = new Random();

    private int pontos = 0;
    private int tempoRestante = 30;
    private int distanciaMinima = 100;
    private int intervaloFuga = 3000;

    private boolean turbo = false;

    private Timer timerJogo;
    private Timer timerFuga;

    public BotaoFujao() {
        setTitle("Pegue o Botão - Exercício 2");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topo = new JPanel(new GridLayout(1, 3));
        labelPontos = new JLabel("Pontos: 0", SwingConstants.CENTER);
        labelTempo = new JLabel("Tempo: 30", SwingConstants.CENTER);
        labelNivel = new JLabel("Velocidade: Normal", SwingConstants.CENTER);

        topo.add(labelPontos);
        topo.add(labelTempo);
        topo.add(labelNivel);

        add(topo, BorderLayout.NORTH);

        painel = new JPanel(null);
        painel.setBackground(Color.ORANGE);
        add(painel, BorderLayout.CENTER);

        botao = new JButton("Me pegue");
        botao.setBounds(300, 200, 120, 50);
        painel.add(botao);
        botao.setBackground(Color.BLUE);

        botao.addActionListener(e -> {
            pontos++;
            labelPontos.setText("Pontos: " + pontos);
            moverBotao();
        });

        painel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                fugirDoMouse(e);
            }
        });

        iniciarTimers();

        // 🔥 MODO TURBO COM SHIFT
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
                    turbo = true;
                    timerFuga.setDelay(300);
                    labelNivel.setText("Velocidade: TURBO 🔥");
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
                    turbo = false;
                    timerFuga.setDelay(intervaloFuga);
                }
            }
        });

        setFocusable(true);
        requestFocusInWindow();

        setVisible(true);
    }

    private void iniciarTimers() {
        timerJogo = new Timer(1000, e -> {
            tempoRestante--;
            labelTempo.setText("Tempo: " + tempoRestante);

            atualizarDificuldade();

            if (tempoRestante <= 0) {
                timerJogo.stop();
                timerFuga.stop();
                botao.setEnabled(false);
                JOptionPane.showMessageDialog(this,
                        "Fim de jogo!\nPontuação final: " + pontos);
            }
        });

        timerFuga = new Timer(intervaloFuga, e -> moverBotao());

        timerJogo.start();
        timerFuga.start();
    }

    private void atualizarDificuldade() {
        if (tempoRestante <= 20 && tempoRestante > 10) {
            intervaloFuga = 3000;
            distanciaMinima = 130;
            if (!turbo) labelNivel.setText("Velocidade: Rápida");
        } else if (tempoRestante <= 10) {
            intervaloFuga = 1000;
            distanciaMinima = 170;
            if (!turbo) labelNivel.setText("Velocidade: Insana");
        } else {
            intervaloFuga = 700;
            distanciaMinima = 100;
            if (!turbo) labelNivel.setText("Velocidade: Normal");
        }

        if (!turbo) {
            timerFuga.setDelay(intervaloFuga);
        }
    }

    private void fugirDoMouse(MouseEvent e) {
        if (!botao.isEnabled()) return;

        int mouseX = e.getX();
        int mouseY = e.getY();

        int botaoX = botao.getX();
        int botaoY = botao.getY();
        int largura = botao.getWidth();
        int altura = botao.getHeight();

        int centroX = botaoX + largura / 2;
        int centroY = botaoY + altura / 2;

        double distancia = Math.sqrt(
                Math.pow(mouseX - centroX, 2) +
                Math.pow(mouseY - centroY, 2)
        );

        if (distancia < distanciaMinima) {
            moverBotao();
        }
    }

    private void moverBotao() {
        int largura = botao.getWidth();
        int altura = botao.getHeight();

        int maxX = Math.max(1, painel.getWidth() - largura);
        int maxY = Math.max(1, painel.getHeight() - altura);

        int novoX = random.nextInt(maxX);
        int novoY = random.nextInt(maxY);

        botao.setLocation(novoX, novoY);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BotaoFujao::new);
    }
}
