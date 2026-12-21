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
    private boolean extraTurn;

    //Del 1
    public GameManager(String player1Name, String player2Name) {
        playerManager = new PlayerManager(player1Name, player2Name);
        random = new Random();
        consecutivePasses = 0;
        gameOver = false;
        generateBoard();
        extraTurn = false;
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

    private Skatter randomTreasure() {
        int chance = random.nextInt(100);
        if (chance < 30) {
            return Skatter.Elskrot;

        } else if (chance < 55) {
            return Skatter.Koppar;

        } else if (chance < 75) {
            return Skatter.Silver;

        } else if (chance < 87) {
            return Skatter.Guld;

        } else if (chance < 94) {
            return Skatter.Platinum;

        } else if (chance < 98) {
            return Skatter.Smaragd;

        } else {
            return Skatter.Diamant;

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
                if (board[r][c].getGadget() == Gadgets.Korp && board[r][c].getMaterial() == Rasmassor.Sten) {
                    pickaxeCount++;
                }
            }
        }
        while (pickaxeCount < 2) {
            int row = random.nextInt(ROWS);
            int col = random.nextInt(COLS);
            Tile tile = board[row][col];
            if (tile.getGadget() != Gadgets.Korp || tile.getMaterial() != Rasmassor.Sten) {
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

    // Del 2

    public boolean dig(int row, int col) {
        if (gameOver) {
            return false;
        }
        Tile tile = getTile(row, col);
        if (tile == null || tile.isBroken()) {
            return false;
        }
        Player player = playerManager.getCurrentPlayer();
        Tool tool = player.getSelectedTool();
        consecutivePasses = 0;
        extraTurn = false;
        if (tool.canBreak(tile.getMaterial())) {
            damageTile(row, col, tool.getDamage(), player);
        }
        checkGameStatus();
        if (!extraTurn && !gameOver) {
            playerManager.switchPlayer();
        }
        return true;
    }

    private void collectReward(int row, int col, Player player) {
        Tile tile = getTile(row, col);
        if (tile.hasTreasure()) {
            player.addPoints(tile.getTreasure().getValue());
        } else if (tile.hasGadget()) {
            Gadgets gadget = tile.getGadget();
            switch (gadget) {
                case Korp:

                case Tryckluftsborr:
                    player.unlockOrUpgradeTool(gadget);
                    break;

                case Sockerdricka:
                    extraTurn = true;
                    break;

                case Dynamit:
                    applyAreaEffect(row, col, player);
                    break;

                default:
                    break;
            }
        }
    }

    private void damageTile(int row, int col, int damage, Player player) {
        Tile tile = getTile(row, col);
        if (tile == null || tile.isBroken()) {
            return;
        }
        tile.takeDamage(damage);
        if (tile.isBroken()) {
            collectReward(row, col, player);
        }
    }

    private void applyAreaEffect(int row, int col, Player player) {
        for (int r = row - 1; r <= row; r++) {
            for (int c = col - 1; c <= col; c++) {
                Tile tile = getTile(r, c);
                if (tile != null || !tile.isBroken()) {
                    int damage = getAreaDamage(tile);
                    damageTile(r, c, damage, player);
                }
            }
        }
    }

    private int getAreaDamage(Tile tile) {
        switch (tile.getMaterial()) {
            case Lera:

            case Trä:
                return tile.getDurability();

            case Sten:
                return 2;

            case Järn:
                return 1;

            default:
                return 0;

        }
    }

    public boolean passTurn() {
        if (gameOver) {
            return false;
        }
        consecutivePasses++;
        extraTurn = false;
        if (consecutivePasses >= 2) {
            if (playerManager.isTie()) {
                consecutivePasses = 0;
            } else  {
                gameOver = true;
                return true;
            }
        }
        playerManager.switchPlayer();
        return true;
    }

    private boolean allTilesBroken() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (!board[r][c].isBroken()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void checkGameStatus() {
        if (allTilesBroken()) {
            if (playerManager.isTie()) {
                generateBoard();
                consecutivePasses = 0;
            } else {
                gameOver = true;
            }
        }
    }

    public Player getWinner() {
        if (gameOver) {
            return playerManager.getWinner();
        }
        return null;
    }
}
