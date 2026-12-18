package Model;

import View.MainFrame;

public class PlayerManager {
    private final Player[] players;
    private int currentPlayerIndex;

    public PlayerManager(String player1Name, String player2Name) {
        players = new Player[2];
        players[0] = new Player(player1Name);
        players[1] = new Player(player2Name);
        currentPlayerIndex = 0;
    }

    public Player getPlayer(int index) {
        if (index >= 0 && index < players.length) {
            return players[index];
        }
        return null;
    }

    public Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public void switchPlayer() {
        if (currentPlayerIndex == 0) {
            currentPlayerIndex = 1;
        } else  {
            currentPlayerIndex = 0;
        }
    }

    public Player getWinner() {
        if (players[0].getPoints() > players[1].getPoints()) {
            return players[0];
        } else if (players[1].getPoints() > players[0].getPoints()) {
            return players[1];
        }
        return null;
    }

    public boolean isTie() {
        return players[0].getPoints() == players[1].getPoints();
    }
}
