import java.awt.*;
import javax.swing.*;

public class PowerUps extends JPanel {

    private Scoreboard scoreboard;

    int numberOfPowerUps = 6;

    boolean[] spawnedPowerUp = new boolean[50];
    JLabel[] allPowerUps = new JLabel[50];
    ImageIcon[] powerUpIcons = new ImageIcon[numberOfPowerUps];
    ImageIcon[] powerUpIconsUsed = new ImageIcon[50];

    int powerUpLength = 55;
    int powerUpHeight = 16;

    int currentPowerUpIndex = 0;

    ImageIcon currentPowerUpIcon;

    private int OriginalTimeDelay = 15;
    private int currentTimeDelay = 15;

    public PowerUps(Scoreboard scoreboard) {
        this.scoreboard = scoreboard;

        this.setLayout(null);
        this.setOpaque(false);

        populatePowerUpIcons();
        randomPowerUp();

        this.setSize(new Dimension(761, 600));
    }

    public void DeployPowerUp(Component brick) {     // spawns power ups
        int randomNumber = (int)(Math.random()*2) + 1;
        if (randomNumber == 1) {
            spawnedPowerUp[currentPowerUpIndex] = true;
            randomPowerUp();

            JLabel newPowerUp = new JLabel(currentPowerUpIcon);

            int x = brick.getX();
            int y = brick.getY();

            newPowerUp.setSize(new Dimension(powerUpLength, powerUpHeight));
            newPowerUp.setLocation(x + 3, y);

            allPowerUps[currentPowerUpIndex] = newPowerUp;
            powerUpIconsUsed[currentPowerUpIndex] = currentPowerUpIcon;

            this.add(newPowerUp);
            currentPowerUpIndex++;
        } else {
            spawnedPowerUp[currentPowerUpIndex++] = false;
        }
    }

    public void movePowerUp() { // for the power up's decsending
        int movePowerIndex = 0;

        for (boolean currentSpawn : spawnedPowerUp) {
            if (currentSpawn) {
                int powerUpX = allPowerUps[movePowerIndex].getX();
                int powerUpY = allPowerUps[movePowerIndex].getY();

                allPowerUps[movePowerIndex++].setLocation(powerUpX, powerUpY + 1);
            } else {
                movePowerIndex++;
            }
        }
    }

    public void populatePowerUpIcons() {    // for populating the array
        powerUpIcons[0] = new ImageIcon(getClass().getResource("resources/power_up_icons/increaseSpeed.png"));
        powerUpIcons[0].setDescription("resources/power_up_icons/increaseSpeed.png");

        powerUpIcons[1] = new ImageIcon(getClass().getResource("resources/power_up_icons/decreaseSpeed.png"));
        powerUpIcons[1].setDescription("resources/power_up_icons/decreaseSpeed.png");

        powerUpIcons[2] = new ImageIcon(getClass().getResource("resources/power_up_icons/score+50.png"));
        powerUpIcons[2].setDescription("resources/power_up_icons/score+50.png");

        powerUpIcons[3] = new ImageIcon(getClass().getResource("resources/power_up_icons/score+100.png"));
        powerUpIcons[3].setDescription("resources/power_up_icons/score+100.png");

        powerUpIcons[4] = new ImageIcon(getClass().getResource("resources/power_up_icons/score+250.png"));
        powerUpIcons[4].setDescription("resources/power_up_icons/score+250.png");

        powerUpIcons[5] = new ImageIcon(getClass().getResource("resources/power_up_icons/score+500.png"));
        powerUpIcons[5].setDescription("resources/power_up_icons/score+500.png");

        for (int i = 0; i < powerUpIcons.length; i++) {
            Image img = powerUpIcons[i].getImage();
            Image new_img = img.getScaledInstance(powerUpLength, powerUpHeight, Image.SCALE_SMOOTH);

            String iconDescription = powerUpIcons[i].getDescription();

            powerUpIcons[i] = new ImageIcon(new_img);
            powerUpIcons[i].setDescription(iconDescription);
        }
    }

    public void randomPowerUp() {
        int randomNumber = (int)(Math.random()*numberOfPowerUps);
        currentPowerUpIcon = powerUpIcons[randomNumber];
    }

    public void activatePowerUp(ImageIcon icon) {
        String iconPath = icon.getDescription();
        String imageName = iconPath.substring(25, iconPath.length() - 4);

        if (imageName.equals("increaseSpeed")) {
            currentTimeDelay -= 4;
            System.out.println("increased");
        }
        else if (imageName.equals("decreaseSpeed")) {
            currentTimeDelay += 4;
            System.out.println("decreased");
        }
        else if (imageName.equals("score+50")) {
            scoreboard.addScore(50);
        }
        else if (imageName.equals("score+100")) {
            scoreboard.addScore(100);
        }
        else if (imageName.equals("score+250")) {
            scoreboard.addScore(250);
        }
        else if (imageName.equals("score+500")) {
            scoreboard.addScore(500);
        }
    }

    public void setNormal() {
        currentTimeDelay = OriginalTimeDelay;
    }

    public int getTimeDelay() {
        return currentTimeDelay;
    }

    public ImageIcon[] getPowerUpIconsUsed() {
        return powerUpIconsUsed;
    }

    public void setGameOver(){
        for (JLabel powerUp : allPowerUps){
            if (powerUp != null)
                powerUp.setVisible(false);
        }
    }
}