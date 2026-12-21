package View;

import javax.swing.*;
import java.awt.*;
import Controller.Controller;

public class GameBoard extends JPanel {
    private final JButton[][] tiles;
    private final Controller controller;

    public GameBoard(Controller controller) {
        this.controller = controller;
        setLayout(new GridLayout(8, 8));

        tiles = new JButton[8][8];

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JButton button = new JButton();
                final int selectedRow = row;
                final int selectedCol = col;
                button.addActionListener(e ->
                        controller.tilePressed(selectedRow, selectedCol));
                tiles[row][col] = button;
                add(button);
            }
        }
    }

    public void updateTile(int row, int col, String material, int durability, boolean broken) {
        JButton button = tiles[row][col];
        if (broken) {
            button.setText("");
            button.setBackground(Color.BLACK);
            button.setEnabled(false);

        } else  {
            button.setText("<html><center>" + material + "<br>(" + durability + ")</center></html>");
            button.setBackground(getMaterialColour(material));
            button.setForeground(Color.WHITE);
            button.setEnabled(true);
        }
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
    }

    private Color getMaterialColour(String material) {
        switch (material) {
            case "Lera":
                return new Color(185, 128, 85);

            case "Trä":
                return new Color(128, 83, 45);

            case "Sten":
                return new Color(119, 119, 119);

            case "Järn":
                return new Color(65, 72, 82);

            default:
                return Color.WHITE;
        }
    }

}
