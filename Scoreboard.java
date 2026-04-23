import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Scoreboard extends JPanel {
    private int score = 0;
    private int highScore = 0;

    private boolean isGameOver = false;
    private boolean isGameWon = false;

    public Scoreboard() {
        setPreferredSize(new Dimension(761, 600));
        setOpaque(false);
        setFont(new Font("Arial", Font.BOLD, 16));

        loadHighScore();
    }

    public void addScore(int points) {
        score += points;
        if (score > highScore) {
            highScore = score;
            saveHighScore();
        }
        repaint();
    }

    private void loadHighScore() {
        try {
            File file = new File("src/resources/HighScore.txt");
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
                BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                writer.write("0");
                writer.close();
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            if (line != null) {
                highScore = Integer.parseInt(line.trim());
            }
            reader.close();
        } catch (Exception e) {
            highScore = 0;
            System.err.println("Failed to load high score: " + e.getMessage());
        }
    }

    private void saveHighScore() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/resources/HighScore.txt"))) {
            writer.write(String.valueOf(highScore));
        } catch (Exception e) {
            System.err.println("Unable to save high score.");
        }
    }

    public void resetScore() {
        score = 0;
        repaint();
    }

    public void setScore(int newScore) {
        score = newScore;
        if (score > highScore) {
            highScore = score;
            saveHighScore();
        }
        repaint();
    }

    public int getScore() {
        return score;
    }

    public int getHighScore() {
        return highScore;
    }

    public boolean getGameOver() {
        return isGameOver;
    }

    public void gameOver() {
        isGameOver = true;
        isGameWon = false;
        repaint();
    }

    public void displayWinMessage() {
        isGameOver = true;
        isGameWon = true;
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(255, 215, 0));

        if (!isGameOver) {
            g.drawString("Score: " + score, 20, 30);
            g.drawString("High Score: " + highScore, 600, 30);
        } else if (isGameWon) {
            setBounds(0, 0, 761, 600);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.setColor(Color.GREEN);

            g.drawString("You Win! Great Job!", 165, 250);

            g.setColor(new Color(185, 185, 24));
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Final Score: " + score, 300, 300);
            g.drawString("High Score: " + highScore, 300, 330);
        } else {
            setBounds(0, 0, 761, 600);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.setColor(Color.RED);
            g.drawString("GAME OVER!", 240, 250);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 22));
            g.drawString("Final Score: " + score, 290, 300);
            g.drawString("High Score: " + highScore, 290, 330);
        }
    }
}