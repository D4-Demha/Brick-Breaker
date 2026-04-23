import javax.swing.*;
import java.awt.*;

public class Bricks extends JPanel {

    private int brickLength = 60;
    private int brickHeight = 25;

    private int horizontalSpacing = 5;
    private int verticalSpacing = 5;
    private int xOffset = 50;
    private int yOffset = 50;

    private ImageIcon brickIcon;

    public Bricks(){
        this.setLayout(null);
        this.setBackground(new Color(34,34,34));

        generateMap();
    }

    public void generateMap(){      // for generating bricks on the screen
        int[][] randomMap = getMap();

        for (int i = 0; i < randomMap.length; i++) {
            for (int j = 0; j < randomMap[i].length; j++) {

                JLabel brick = new JLabel();

                int x = xOffset + j * (brickLength + horizontalSpacing);
                int y = yOffset + i * (brickHeight + verticalSpacing);
                brick.setBounds(x, y, brickLength, brickHeight);

                if (randomMap[i][j] != 0){
                    if (randomMap[i][j] == 1){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\1-Breakout-Tiles.png"));
                    }
                    else if (randomMap[i][j] == 3){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\3-Breakout-Tiles.png"));
                    }
                    else if (randomMap[i][j] == 5){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\5-Breakout-Tiles.png"));
                    }
                    else if (randomMap[i][j] == 7){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\7-Breakout-Tiles.png"));
                    }
                    else if (randomMap[i][j] == 9){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\9-Breakout-Tiles.png"));
                    }
                    else if (randomMap[i][j] == 11){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\11-Breakout-Tiles.png"));
                    }
                    else if (randomMap[i][j] == 13){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\13-Breakout-Tiles.png"));
                    }
                    else if (randomMap[i][j] == 15){
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\15-Breakout-Tiles.png"));
                    }
                    else{
                        this.brickIcon = new ImageIcon(getClass().getResource("resources\\brick_icons\\9-Breakout-Tiles.png"));
                    }

                    Image img = brickIcon.getImage();
                    Image new_img = img.getScaledInstance(brickLength, brickHeight, Image.SCALE_SMOOTH);
                    brickIcon = new ImageIcon(new_img);

                    brick.setIcon(brickIcon);
                    this.add(brick);
                }
                else
                    this.add(new JLabel());

            }
        }
    }

    public int[][] getMap(){ // returns a random map
        int[][] map1 = {
            {1, 1, 1, 1, 19, 19, 1, 1, 1, 1},
            {1, 0, 0, 19, 11, 11, 19, 0, 0, 1},
            {1, 11, 19, 11, 11, 11, 11, 19, 11, 1},
            {1, 0, 0, 19, 11, 11, 19, 0, 0, 1},
            {1, 1, 1, 1, 19, 19, 1, 1, 1, 1}
        };

        int[][] map2 = {
            {7, 13, 13, 13, 13, 13, 13, 13, 13, 7},
            {7, 0, 0, 13, 0, 0, 13, 0, 0, 7},
            {7, 7, 7, 13, 13, 13, 13, 7, 7, 7},
            {7, 7, 0, 0, 9, 9, 0, 0, 7, 7},
            {7, 9, 9, 9, 9, 9, 9, 9, 9, 7}
        };

        int[][] map3 = {
            {15, 3, 3, 5, 5, 5, 5, 3, 3, 15},
            {15, 3, 3, 0, 0, 0, 0, 3, 3, 15},
            {15, 3, 0, 3, 5, 5, 3, 0, 3, 15},
            {15, 0, 3, 3, 3, 3, 3, 3, 0, 15},
            {15, 3, 3, 5, 0, 0, 5, 3, 3, 15}
        };

        int randomNumber = (int)(Math.random()*3);

        switch (randomNumber){
            case 0:
                return map1;
            case 1:
                return map2;
            default:
                return map3;
        }
    }
}