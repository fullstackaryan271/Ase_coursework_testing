/**
 * University of Leeds, School of Computer Sciences 2026
 */
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class FlappyBird extends JPanel implements ActionListener, KeyListener, Drawable{
    //images
    Image backgroundImg;
    Image topPipeImg;
    Image bottomPipeImg;

    final GameProps props;

    //game logic
    int pipeVelocityX = -4; //move pipes to the left speed (simulates bird moving right)
    int birdVelocityY = 0; //move bird up/down speed.
    int gravity = 1;

    Sprite bird;
    ArrayList<Pipe> pipes;
    Random random = new Random();

    Timer gameLoop;
    Timer placePipeTimer;
    boolean gameOver = false;
    double score = 0;

    FlappyBird(final GameProps props){
        this.props = props;
        setPreferredSize(props.getFrameSize());
        setFocusable(true);
        addKeyListener(this);

        //load images
        backgroundImg = new ImageIcon(getClass().getResource("./pixmaps/flappybirdbg.png")).getImage();
        Image birdImg = new ImageIcon(getClass().getResource("./pixmaps/flappybird.png")).getImage();
        topPipeImg = new ImageIcon(getClass().getResource("./pixmaps/toppipe.png")).getImage();
        bottomPipeImg = new ImageIcon(getClass().getResource("./pixmaps/bottompipe.png")).getImage();

        bird = new Sprite(birdImg, props.frameWidth/8, props.frameHeight/2, props.birdWidth, props.birdHeight);
        pipes = new ArrayList<Pipe>();

        // create a timer that initalizes pipes
        // uses an anonymous class extending ActionListener
        placePipeTimer = new Timer(props.pipesIntervalMilliseconds(), new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placePipes();
            }
        });
        placePipeTimer.start();

        // start the main game loop
        // the callback is to this object which implements ActionListner
        gameLoop = new Timer(props.framesIntervalMilliseconds(), this);
        gameLoop.start();
    }

    /**
     * set up the top and bottom parts of a pipe
     */
    void placePipes() {
        int pipeHeight = 512;
        int pipeY = 0;
        int openingSpace = props.frameHeight/4;

        int randomPipeY = (int) (pipeY - pipeHeight/4 - Math.random()*(pipeHeight/2));
        pipes.add(new Pipe(topPipeImg, props.frameWidth, randomPipeY, 64, 512));
        pipes.add(new Pipe(bottomPipeImg, props.frameWidth, (randomPipeY+ pipeHeight + openingSpace), 64, 512));
    }

    /**
     * callback method for the contents of the panel to be redrawn
     */
    @Override
    public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}

    /**
     * draw the current game state
     */
    public void draw(Graphics g){
        // background
        g.drawImage(backgroundImg, 0, 0, this.props.frameWidth, this.props.frameHeight, null);

        // display bird and pipes
        for(Pipe pipe : pipes)
            pipe.draw(g);

        bird.draw(g);

        //display score
        g.setColor(Color.white);

        g.setFont(new Font("Arial", Font.PLAIN, 32));
        if (gameOver) {
            g.drawString("Game Over: " + String.valueOf((int) score), 10, 35);
        }
        else {
            g.drawString(String.valueOf((int) score), 10, 35);
        }
    }

    /**
     * update the moving components
     */
    public void move(){
        moveBird();
        movePipes();
    }

    /**
     * update the bird
     */
    public void moveBird(){
        // bird move but do not allow above window
        bird.shift(0, birdVelocityY);
        if (bird.topLeftY < 0)
            bird.topLeftY = 0;

        // user must keep bird in window
        if(bird.topLeftY > (props.frameHeight-props.birdHeight))
            gameOver = true;

        // accelerate bird
        birdVelocityY += props.gravity;
    }

    /**
     * update the pipes
     */
    public void movePipes(){
        for(Pipe pipe : pipes){
            pipe.shift(pipeVelocityX, 0);

            if (bird.intersects(pipe))
                gameOver = true;

            // test if bird has passed a pipe and score
            if (!pipe.passed && (bird.topLeftX > pipe.topLeftX + pipe.width)) {
                score += 0.5; //0.5 because there are 2 pipes! so 0.5*2 = 1, 1 for each set of pipes
                pipe.passed = true;
            }
        }
    }

    /**
     * implement ActionListner, will be the callback from the game loop
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if(gameOver){
            placePipeTimer.stop();
            gameLoop.stop();
        }
    }

    /**
     * Invoked when a key has been pressed.
     * implements KeyListener
     */
    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_SPACE){
            birdVelocityY = -props.userBoost;
        }
        if(gameOver){
            bird.topLeftY = props.frameHeight/2;
            birdVelocityY = 0;
            pipes.clear();
            gameOver = false;
            score = 0;
            gameLoop.start();
            placePipeTimer.start();
        }
    }

    /**
     * Invoked when a key has been typed.
     * implements KeyListener
     */
    @Override
    public void keyTyped(KeyEvent e) {}

    /**
     * invoked when a key has been released.
     * implements KeyListener
     */
    @Override
    public void keyReleased(KeyEvent e) {}
}
