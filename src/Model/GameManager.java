package Model;

import java.util.Random;

public class GameManager {
    private final int ROWS = 8;
    private final int COLS = 8;
    private Tile[][] board;
    private final PlayerManager playerManager;
    private final Random random;
    private int consecutivePasses;
    private boolean gameOver;

    public GameManager(String player1Name, String player2Name) {
        playerManager = new PlayerManager(player1Name, player2Name);
        random = new Random();
        consecutivePasses = 0;
        gameOver = false;
        generateBoard();
    }

    private void generateBoard() {
        board = new Tile[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Rasmassor material = randomMaterial();

                if (random.nextInt(100) < 80) {
                    board[r][c] = new Tile(material, randomTreasure());

                } else {
                    board[r][c] = new Tile(material, randomGadget());
                }
            }
        }
        ensurePickaxes();
    }

    private Rasmassor randomMaterial() {
        int chance = random.nextInt(100);
        if (chance < 35) {
            return Rasmassor.Lera;
        } else if (chance < 65) {
            return Rasmassor.Trä;

        } else if (chance < 90) {
            return Rasmassor.Sten;

        } else {
            return Rasmassor.Järn;
        }

    }

    private Gadgets randomGadget() {
        int chance = random.nextInt(100);
        if (chance < 40) {
            return Gadgets.Korp;

        } else if (chance < 60) {
            return Gadgets.Tryckluftsborr;

        } else if (chance < 85) {
            return Gadgets.Sockerdricka;

        } else {
            return Gadgets.Dynamit;
        }
    }

    private void ensurePickaxes() {
        int pickaxeCount = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].getGadget() == Gadgets.Korp) {
                    pickaxeCount++;
                }
            }
        }
        while (pickaxeCount < 2) {
            int row = random.nextInt(ROWS);
            int col = random.nextInt(COLS);
            Tile tile = board[row][col];
            if (tile.getGadget() != Gadgets.Korp) {
                board[row][col] = new Tile(tile.getMaterial(), Gadgets.Korp);
                pickaxeCount++;
            }
        }
    }

    public Tile getTile(int row, int col) {
        if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
            return board[row][col];
        }
        return null;
    }

    public PlayerManager getPlayerManager() {
        return playerManager;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}
