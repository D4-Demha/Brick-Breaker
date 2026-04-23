import java.awt.*;
import javax.swing.*;

public class Main{
    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        frame.setBounds(300, 80, 761, 600);
        frame.setResizable(false);
        frame.getContentPane().setBackground(new Color(34,34,34));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        Scoreboard scoreboard = new Scoreboard();
        scoreboard.setBounds(0, 521, 761, 40);

        Bricks bricks = new Bricks();
        Paddle paddle = new Paddle(scoreboard);
        Ball ball = new Ball();
        PowerUps powerUps = new PowerUps(scoreboard);

        bricks.setBounds(0, 0, 761, 200);
        paddle.setBounds(0, 521, 761, 40);
        ball.setBounds(0, 0, 761, 600);
        powerUps.setBounds(0, 0, 761, 600);

        frame.add(scoreboard);
        frame.add(powerUps);
        frame.add(ball);
        frame.add(bricks);
        frame.add(paddle);
        
        frame.setVisible(true);

        long activationTimes = 0L;
        boolean active = false;

        boolean game_is_on = true;
        while(game_is_on) {

            try {
                Thread.sleep(powerUps.getTimeDelay());
            }
            catch (InterruptedException e) {}

            ball.moveBall();
            powerUps.movePowerUp();
            paddle.updatePaddleIcon();

            if (ball.getCurrentBallX() >= 725 || ball.getCurrentBallX() <= 0)
                ball.bounceX();

            if (ball.getCurrentBallY() <= 0)
                ball.bounceY();

            Rectangle ballBounds = new Rectangle(ball.getCurrentBallX(), ball.getCurrentBallY(), ball.getRadius(), ball.getRadius());
            for(Component brick : bricks.getComponents()){
                if (brick.isVisible()){
                    Rectangle brickBounds = brick.getBounds();

                    if (ballBounds.intersects(brickBounds)){
                        brick.setVisible(false);

                        int ballCenterX = ball.getCurrentBallX() + ball.getRadius();
                        int ballCenterY = ball.getCurrentBallY() + ball.getRadius();

                        int brickLeft = brickBounds.x;
                        int brickRight = brickBounds.x + brickBounds.width;
                        int brickTop = brickBounds.y;
                        int brickBottom = brickBounds.y + brickBounds.height;

                        if (ballCenterX <= brickLeft || ballCenterX >= brickRight){
                            ball.bounceX();
                        }
                        else if (ballCenterY <= brickBottom || ballCenterY >= brickTop) {
                            ball.bounceY();
                        }

                        scoreboard.addScore(25);
                        powerUps.DeployPowerUp(brick);

                        break;
                    }
                }
            }

            Rectangle paddleBounds = paddle.getPaddle().getBounds();
            Point paddleCoordinates = paddle.getLocation();
            paddleBounds.translate(paddleCoordinates.x, paddleCoordinates.y);

            if (ballBounds.intersects(paddleBounds)){

                int paddleTop = paddle.getY();
                if (ballBounds.getY() >= paddleTop) {
                    ball.bounceY();
                }
            }

            for (int i = 0; i < powerUps.allPowerUps.length; i++) {
                if (powerUps.spawnedPowerUp[i] && powerUps.allPowerUps[i] != null && powerUps.allPowerUps[i].isVisible()) {
                    Rectangle powerUpBounds = powerUps.allPowerUps[i].getBounds();

                    if (powerUpBounds.intersects(paddleBounds)) {
                        powerUps.allPowerUps[i].setVisible(false);
                        powerUps.spawnedPowerUp[i] = false;
                        powerUps.activatePowerUp(powerUps.getPowerUpIconsUsed()[i]);

                        activationTimes = System.currentTimeMillis();
                        active = true;
                    }
                }
            }

            long now = System.currentTimeMillis();
            if (active && now - activationTimes >= 5000) {
                powerUps.setNormal();
                active = false;
            }

            boolean allBricksBroken = true;
            for (Component brick : bricks.getComponents()) {
                if (brick.isVisible()) {
                    allBricksBroken = false;
                    break;
                }
            }
            if (allBricksBroken) {
                scoreboard.displayWinMessage();
                paddle.setGameOver();
                powerUps.setGameOver();
                ball.setGameOver();
                game_is_on = false;
            }

            if (ball.getCurrentBallY() >= 570 || scoreboard.getGameOver()) {

                if (ball.getCurrentBallY() >= 570)
                    scoreboard.gameOver();
                else
                    scoreboard.displayWinMessage();

                paddle.setGameOver();
                powerUps.setGameOver();
                ball.setGameOver();
                game_is_on = false;
            }
        }
    }
}