package View;

import javax.swing.*;
import java.awt.*;

public class GameBoard extends JPanel {
    private JButton[][] tiles;

    public GameBoard() {
        setLayout(new GridLayout(8, 8));

        tiles = new JButton[8][8];

        createTiles();
    }

    private void createTiles() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                tiles[row][col] = new JButton();

                add(tiles[row][col]);
            }
        }
    }
}
