import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        
        int Larguraborda = 360;
        int Alturaborda = 640;

        JFrame janela = new JFrame("Flappy Bird");
        janela.setSize(Larguraborda, Alturaborda);
        janela.setLocationRelativeTo(null);
        janela.setResizable(false);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FlappyBird flappybird = new FlappyBird();
        janela.add(flappybird);
        janela.pack();
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
        javax.swing.SwingUtilities.invokeLater(() -> flappybird.requestFocusInWindow());
    }
}
