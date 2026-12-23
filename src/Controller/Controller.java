
package Controller;

//only imports what is strictly necessary from view-package
import Model.GameManager;
import Model.ScoreboardManager;
import View.ButtonType;
import View.MainFrame;
import Model.Tile;
import Model.Player;
import Model.PlayerManager;
import java.io.IOException;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Acts as the controller in the MVC architecture and manages
 * communication between the model and the view.
 * Responsible for handling user interactions, managing orders,
 * available products and updating the graphical user interface.
 */
public class Controller {
    private final MainFrame view;
    private final ScoreboardManager scores;
    private GameManager gameManager;
    private boolean gameResultHandled;

    /**
     * Initializes the model and view components, loads standard
     * products and configures the initial state of the GUI.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Controller() {
        gameManager = new GameManager("Player 1", "Player 2");
        gameResultHandled = false;
        ScoreboardManager loadedScores = null;

        try {
            loadedScores = new ScoreboardManager();
        } catch (IOException e) {
            System.out.println("Error loading Scoreboard");
        }

        scores = loadedScores;
        view = new MainFrame(this);
        updateBoard();
        updatePlayers();
        updateHighScores();
    }

    /**
     * Handles button interactions and calls the corresponding method.
     *
     * @param button the type of button pressed by the user
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void buttonPressed(ButtonType button) {}

    public void tilePressed(int row, int col) {
        boolean successful = gameManager.dig(row, col);
        if (successful) {
            updateBoard();
            updatePlayers();
            checkGameOver();
        }
    }

    private void updateBoard() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Tile tile = gameManager.getTile(r, c);
                view.updateTile(r, c, tile.getMaterial().name(),
                        tile.getDurability(), tile.isBroken());
            }
        }
    }

    private void updatePlayers(){
        PlayerManager playerManager = gameManager.getPlayerManager();
        for (int index = 0; index < 2; index++) {
            Player player = playerManager.getPlayer(index);
            boolean active = !gameManager.isGameOver()
                    && index == playerManager.getCurrentPlayerIndex();
            view.updatePlayer(index, player.getName(),
                    player.getPoints(), active);
        }
    }

    //@author Benjamin Af Forselles
    private void passPressed(){
        boolean successful = gameManager.passTurn();
        if (successful) {
            updatePlayers();
            checkGameOver();
        }
    }

    //@author Benjamin Af Forselles
    private void updateHighScores(){
        if (scores != null) {
            String[] highScores = scores.getHighScores();
            view.updateHighScores(highScores);
        }
    }

    //@author Benjamin Af Forselles
    private void registerHighScore() {
        Player winner = gameManager.getWinner();
        if (winner != null && scores != null) {
            try {
                boolean registred = scores.addHighScore(winner);

                if (registred) {
                    updateHighScores();
                }
            } catch (IOException e) {
                System.out.println("Error registering high scores");
            }
        }
    }

    //@author Benjamin Af Forselles
    private void checkGameOver() {
        if (gameManager.isGameOver() && !gameResultHandled) {
            gameResultHandled = true;
            registerHighScore();
        }
    }
}