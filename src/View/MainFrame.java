package View;

import Model.ScoreboardManager;

import javax.swing.*;
import java.awt.Dimension;

public class MainFrame extends JFrame {

    public MainFrame() {
        super("Gruv-Kramp");
        GameBoard view = new GameBoard();
        setContentPane(view);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
