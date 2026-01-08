import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import java.util.Random;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    int Larguraborda = 360;
    int Alturaborda = 640;

    //Imagem

    Image birdImage;
    Image backgroundImage;
    Image bottomPipeImage;
    Image topPipeImage;

    //Passaro
    int birdX = Larguraborda / 8;
    int birdY = Alturaborda / 2;
    int birdWidth = 34;
    int birdHeight = 24;

    class Bird {
    int x = birdX;
    int y = birdY;
    int width = birdWidth;
    int height = birdHeight;
    Image img;

    Bird (Image image) {
        this.img = image;
    }

    }

    //Canos
    int PipeX = Larguraborda;
    int PipeY = 0;
    int PipeWidth = 64;
    int PipeHeight = 512;

    class Pipe{
        int x = PipeX;
        int y = PipeY;
        int width = PipeWidth;
        int height = PipeHeight;
        Image img;
        boolean Passed = false;

        Pipe (Image img) {
            this.img = img;
        }
    }

    //Logica jogo
    Bird bird;
    int VelocityX = -4;
    int VelocityY = 0;
    int gravity = 1;

    ArrayList<Pipe> pipes;
    Random random = new Random();

    Timer gameLoop;
    Timer placePipesTimer;

    boolean gameOver = false;

    boolean started = false;

    double counter = 0;

    FlappyBird(){
        setPreferredSize(new Dimension(Larguraborda, Alturaborda));
        setFocusable(true);
        addKeyListener(this);
        requestFocusInWindow();

        backgroundImage = new ImageIcon(getClass().getResource("./flappybirdbg.png")).getImage();
        birdImage = new ImageIcon(getClass().getResource("./flappybird.png")).getImage();
        topPipeImage = new ImageIcon(getClass().getResource("./toppipe.png")).getImage();
        bottomPipeImage = new ImageIcon(getClass().getResource("./bottompipe.png")).getImage();

        bird = new Bird(birdImage);
        pipes = new ArrayList<Pipe>();
        placePipesTimer = new Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placePipes();
            }
        });
        placePipesTimer.start();
        gameLoop = new Timer (1000/60, this);
        gameLoop.start();
    }

    public void paintComponent (Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void placePipes (){
        int randomPipeY = (int)(PipeY - PipeHeight/4 - Math.random() * (PipeHeight/2));
        int openingSpace = Alturaborda / 4;
        
        Pipe topPipe = new Pipe(topPipeImage);
        topPipe.y = randomPipeY;
        pipes.add(topPipe);
        
        Pipe bottomPipe = new Pipe(bottomPipeImage);  // ← Adicionar esta linha
        bottomPipe.y = topPipe.y + PipeHeight + openingSpace;
        pipes.add(bottomPipe);
    }

    public void draw (Graphics g) {

        g.drawImage(backgroundImage, 0, 0, Larguraborda, Alturaborda,null);
        g.drawImage(bird.img, bird.x, bird.y, bird.width, bird.height, null);

        for (int i = 0; i<pipes.size(); i++){
            Pipe pipe = pipes.get(i);
            g.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);

        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + (int)counter, 10, 20);
    }

    public void move() {
        if (!started || gameOver) return;

        VelocityY += gravity;
        bird.y += VelocityY;
        bird.y = Math.max(bird.y, 0);

        for(int i =0; i < pipes.size(); i++){
            Pipe pipe = pipes.get(i);
            pipe.x += VelocityX;

            if (!pipe.Passed && bird.x > pipe.x + pipe.width){
                pipe.Passed = true;
                counter += 0.5;
            }

            if (collision(bird, pipe)){
                gameOver = true;
            }
        }

        if (bird.y >Alturaborda) {
            gameOver = true;
        }


    }


    public boolean collision (Bird a, Pipe b) {
        return a.x <b.x +b.width &&
        a.x + a.width > b.x &&
        a.y < b.y +b.height &&
        a.y + a.height > b.y;

    }



    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();

        if (gameOver){
            placePipesTimer.stop();
            gameLoop.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_SPACE) {
            started = true;
            VelocityY = -10;
        }

        if(gameOver){
            bird.y = birdY;
            bird.x = birdX;
            bird.y = birdY;
            pipes.clear();
            counter = 0;
            gameOver = false;
            started = false;
            VelocityY = 0;
            placePipesTimer.start();
            gameLoop.start();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }



}