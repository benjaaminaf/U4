package View;

import Model.ScoreboardManager;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class MainFrame extends JFrame {

    private JPanel mainPanel;
    private JPanel leftPanel;
    private JPanel centerPanel;
    private JPanel gamePanel;
    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel infoPanel;

    private PlayerTopPanel playerTopPanel;
    private PlayerBottomPanel playerBottomPanel;
    private GameBoard gameBoard;
    private ButtonPanel buttonPanel;
    private HighscorePanel highscorePanel;

    public MainFrame() {
        super("Gruv-Kramp");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setupPanels();

        setContentPane(mainPanel);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void setupPanels() {
        mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // panel creation
        playerTopPanel = new PlayerTopPanel();
        playerBottomPanel = new PlayerBottomPanel();
        gameBoard = new GameBoard();
        buttonPanel = new ButtonPanel();
        highscorePanel = new HighscorePanel();

        // left
        leftPanel = new JPanel(new GridLayout(2, 1, 0, 20));
        leftPanel.setPreferredSize(new Dimension(230, 0));

        leftPanel.add(playerTopPanel);
        leftPanel.add(playerBottomPanel);

        // title & info
        titlePanel = new JPanel();
        infoPanel = new JPanel();

        headerPanel = new JPanel(new GridLayout(2, 1, 0, 15));
        headerPanel.setPreferredSize(new Dimension(0, 120));

        headerPanel.add(titlePanel);
        headerPanel.add(infoPanel);

        // center
        centerPanel = new JPanel(new BorderLayout(0, 20));

        centerPanel.add(headerPanel, BorderLayout.NORTH);
        centerPanel.add(gameBoard, BorderLayout.CENTER);

        // combination
        gamePanel = new JPanel(new BorderLayout(20, 20));

        buttonPanel.setPreferredSize(new Dimension(0, 100));

        gamePanel.add(leftPanel, BorderLayout.WEST);
        gamePanel.add(centerPanel, BorderLayout.CENTER);
        gamePanel.add(buttonPanel, BorderLayout.SOUTH);

        // highscore
        highscorePanel.setPreferredSize(new Dimension(230, 0));

        // add to main panel
        mainPanel.add(gamePanel, BorderLayout.CENTER);
        mainPanel.add(highscorePanel, BorderLayout.EAST);

        // border
        playerTopPanel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK));

        playerBottomPanel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK));

        titlePanel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK));

        infoPanel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK));

        gameBoard.setBorder(
                BorderFactory.createLineBorder(Color.BLACK));

        buttonPanel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK));

        highscorePanel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK));
    }
}
