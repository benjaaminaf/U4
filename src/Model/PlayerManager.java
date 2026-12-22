package Model;

import View.MainFrame;

/**
 * Manages the two players participating in the game.
 * Responsible for tracking the current player, switching turns
 * and comparing scores to determine a winner or a tie.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public class PlayerManager {
    private final Player[] players;
    private int currentPlayerIndex;

    /**
     * Creates two players with the specified names and assigns
     * the first player as the current player.
     *
     * @param player1Name the name of the first player
     * @param player2Name the name of the second player
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public PlayerManager(String player1Name, String player2Name) {
        players = new Player[2];
        players[0] = new Player(player1Name);
        players[1] = new Player(player2Name);
        currentPlayerIndex = 0;
    }

    /**
     * Retrieves the player at the specified index.
     *
     * @param index the index of the player to retrieve
     * @return the corresponding player, or null if the index is invalid
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Player getPlayer(int index) {
        if (index >= 0 && index < players.length) {
            return players[index];
        }
        return null;
    }

    /**
     * Retrieves the player whose turn it is.
     *
     * @return the current player
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    /**
     * Retrieves the index of the current player.
     *
     * @return zero for the first player or one for the second player
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    /**
     * Switches the current turn from one player to the other.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void switchPlayer() {
        if (currentPlayerIndex == 0) {
            currentPlayerIndex = 1;
        } else  {
            currentPlayerIndex = 0;
        }
    }

    /**
     * Determines the winning player by comparing the scores
     * of both players.
     *
     * @return the player with the highest score, or null if
     *         both players have the same score
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Player getWinner() {
        if (players[0].getPoints() > players[1].getPoints()) {
            return players[0];
        } else if (players[1].getPoints() > players[0].getPoints()) {
            return players[1];
        }
        return null;
    }

    /**
     * Checks whether both players have the same score.
     *
     * @return true if both players have equal scores, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean isTie() {
        return players[0].getPoints() == players[1].getPoints();
    }
}
