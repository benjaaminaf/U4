package Model;

import java.util.Random;

/**
 * Manages the main game logic, including board generation,
 * player turns, digging, rewards and game-ending conditions.
 * Responsible for maintaining the current state of the game.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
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

    /**
     * Creates a new game with two players.
     * Initializes the player manager, generates the game board
     * and sets the initial game state.
     *
     * @param player1Name the name of the first player
     * @param player2Name the name of the second player
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public GameManager(String player1Name, String player2Name) {
        playerManager = new PlayerManager(player1Name, player2Name);
        random = new Random();
        consecutivePasses = 0;
        gameOver = false;
        generateBoard();
        extraTurn = false;
    }

    /**
     * Generates an 8x8 game board with randomly selected materials.
     * Each tile has an 80 percent chance of containing a treasure
     * and a 20 percent chance of containing a gadget before
     * additional pickaxes are placed.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Randomly selects a material based on predefined probabilities.
     *
     * @return the randomly selected material
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Randomly selects a treasure based on predefined probabilities.
     * More valuable treasures have a lower probability of being selected.
     *
     * @return the randomly selected treasure
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Randomly selects a gadget based on predefined probabilities.
     *
     * @return the randomly selected gadget
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Counts the pickaxes hidden in stone tiles and attempts
     * to place additional pickaxes on the game board if fewer
     * than two are found.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Retrieves the tile at the specified position on the game board.
     *
     * @param row the row index of the tile
     * @param col the column index of the tile
     * @return the tile at the specified position, or null if
     *         the position is outside the game board
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Tile getTile(int row, int col) {
        if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
            return board[row][col];
        }
        return null;
    }

    /**
     * Retrieves the player manager responsible for managing
     * the players and their turns.
     *
     * @return the current player manager
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public PlayerManager getPlayerManager() {
        return playerManager;
    }

    /**
     * Checks whether the game has ended.
     *
     * @return true if the game has ended, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean isGameOver() {
        return gameOver;
    }

    // Del 2

    /**
     * Performs a digging attempt at the specified position using
     * the current player's selected tool.
     * Applies damage if the tool can break the material, checks
     * the game status and switches players unless an extra turn
     * has been granted or the game has ended.
     *
     * @param row the row index of the selected tile
     * @param col the column index of the selected tile
     * @return true if the digging attempt is accepted, even if
     *         no damage is dealt, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Collects the reward from a broken tile.
     * Adds points to the player when a treasure is found or
     * activates the corresponding effect when a gadget is found.
     *
     * @param row the row index of the broken tile
     * @param col the column index of the broken tile
     * @param player the player receiving the reward
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Applies the specified amount of damage to a valid,
     * unbroken tile and collects its reward if the tile breaks.
     *
     * @param row the row index of the tile
     * @param col the column index of the tile
     * @param damage the amount of damage to apply
     * @param player the player receiving the potential reward
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Applies the dynamite effect to a 3x3 area with the
     * broken tile in the middle block off the grid.
     * The amount of damage depends on the material of each tile.
     *
     * @param row the row index of the tile containing dynamite
     * @param col the column index of the tile containing dynamite
     * @param player the player receiving rewards from broken tiles
     * @throws NullPointerException if the affected area extends
     *         outside the game board
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Determines the amount of damage caused by dynamite
     * based on the material of the specified tile.
     * Clay and wood take damage equal to their remaining
     * durability, while stone takes two damage and iron takes one.
     *
     * @param tile the tile affected by dynamite
     * @return the amount of damage to apply to the tile
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Allows the current player to pass their turn.
     * Ends the game if both players pass consecutively and
     * their scores are different. If the scores are tied,
     * the pass counter is reset and the game continues.
     *
     * @return true if the turn was passed, or false if
     *         the game has already ended
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Checks whether all tiles on the game board have been broken.
     *
     * @return true if all tiles are broken, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Checks the game status after a digging attempt.
     * Ends the game if all tiles are broken and a winner exists.
     * If the scores are tied, a new board is generated and
     * the consecutive pass counter is reset.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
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

    /**
     * Retrieves the winning player once the game has ended.
     *
     * @return the winning player, or null if the game is still ongoing
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Player getWinner() {
        if (gameOver) {
            return playerManager.getWinner();
        }
        return null;
    }
}
