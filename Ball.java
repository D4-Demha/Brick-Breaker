import javax.swing.*;
import java.awt.*;

public class Ball extends JPanel{
    private JLabel ball = new JLabel();

    private int currentBallX = 380;
    private int currentBallY = 300;

    private int radius = 7;

    private int speedX = 2;
    private int speedY = -2;

    private ImageIcon ballIcon = new ImageIcon(getClass().getResource("resources/accessories/ball.png"));

    boolean isGameOver = false;

    public Ball(){
        this.setOpaque(false);
        this.setLayout(null);

        this.setSize(new Dimension(761, 600));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!isGameOver) {
            Image img = ballIcon.getImage();
            g.drawImage(img, currentBallX, currentBallY, radius * 2, radius * 2, this);
        }
    }

    public void moveBall(){     // for ball's movement
        currentBallX += speedX;
        currentBallY += speedY;

        if (!isGameOver) {
            ball.setLocation(currentBallX, currentBallY);
        }
        repaint();
    }

    public void setGameOver(){
        isGameOver = true;

        repaint();
    }

    public void bounceX(){   // bounce in X coordinate
        speedX *= -1;
    }

    public void bounceY(){
        speedY *= -1;
    }

    public int getCurrentBallX(){
        return currentBallX;
    }

    public int getCurrentBallY(){
        return currentBallY;
    }

    public int getRadius(){
        return radius;
    }
}