import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;

public class Paddle extends JPanel implements KeyListener {
    private JLabel paddle = new JLabel();

    private int paddleLength = 80;
    private int paddleHeight = 20;

    private int currentPaddleX = 340; // current X position
    private int speed = 25;

    private ImageIcon[] paddleIcons = new ImageIcon[3];
    private ImageIcon currentPaddleIcon;
    int currentPaddleIconIndex;

    int iconChangeDelay = 1;

    private boolean isGameOver = false;

    private Scoreboard scoreboard;

    public Paddle(Scoreboard scoreboard){
        this.scoreboard = scoreboard;

        this.setLayout(null);
        this.setBackground(new Color(34,34,34));

        initializePaddleIcons();
        createPaddle();

        this.setFocusable(true);
        this.addKeyListener(this);
    }

    public void createPaddle(){   // creates the paddle
        paddle.setIcon(currentPaddleIcon);
        paddle.setBounds(340, 0, paddleLength, paddleHeight);

        this.add(paddle);
    }

    public void initializePaddleIcons(){       // adds the icon
        paddleIcons[0] = new ImageIcon(getClass().getResource("resources/paddle_icons/paddle1.png"));
        paddleIcons[1] = new ImageIcon(getClass().getResource("resources/paddle_icons/paddle2.png"));
        paddleIcons[2] = new ImageIcon(getClass().getResource("resources/paddle_icons/paddle3.png"));

        for (int i = 0; i < paddleIcons.length; i++){
            Image img = paddleIcons[i].getImage();
            Image new_img = img.getScaledInstance(paddleLength, paddleHeight, Image.SCALE_SMOOTH);
            paddleIcons[i] = new ImageIcon(new_img);
        }

        currentPaddleIcon = paddleIcons[0];
        currentPaddleIconIndex = 0;
    }

    public void updatePaddleIcon(){  // changes the icons periosdically
        if (iconChangeDelay++ % 4 == 0) {
            if (currentPaddleIconIndex == 2)
                currentPaddleIconIndex = 0;
            else
                currentPaddleIcon = paddleIcons[currentPaddleIconIndex++];

            paddle.setIcon(currentPaddleIcon);
        }
    }

    public void moveLeft(){
        currentPaddleX = Math.max(0 , currentPaddleX-speed);
        paddle.setLocation(currentPaddleX, paddle.getY());
    }

    public void moveRight(){
        currentPaddleX = Math.abs(Math.min(currentPaddleX+speed, 761-paddleLength));
        paddle.setLocation(currentPaddleX, paddle.getY());
    }

    public void keyPressed(KeyEvent event) {
        if (isGameOver)
            return;

        if (event.getKeyCode() == KeyEvent.VK_A || event.getKeyCode() == KeyEvent.VK_LEFT) {
            moveLeft();
        }
        else if (event.getKeyCode() == KeyEvent.VK_D || event.getKeyCode() == KeyEvent.VK_RIGHT){
            moveRight();
        }
        else if (event.getKeyCode() == KeyEvent.VK_SPACE) {
            scoreboard.displayWinMessage();
        }
    }

    public void keyReleased(KeyEvent event) {}
    public void keyTyped(KeyEvent event) {}

    public JLabel getPaddle(){
        return paddle;
    }

    public int getPaddleLength(){
        return paddleLength;
    }

    public void setGameOver(){
        isGameOver = true;
    }
}