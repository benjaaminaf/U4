package View;

import javax.swing.*;
import java.awt.*;

public class PlayerBottomPanel extends JPanel {

    private final JLabel nameLabel;
    private final JLabel pointsLabel;
    private final JLabel turnLabel;

    public PlayerBottomPanel() {
        setLayout(new GridLayout(3, 1));
        nameLabel = new JLabel("Player 2");
        pointsLabel = new JLabel("Poäng: 0");
        turnLabel = new JLabel("");
        add(nameLabel);
        add(pointsLabel);
        add(turnLabel);
    }

    public void updatePlayer(String name, int points, boolean active) {
        nameLabel.setText(name);
        pointsLabel.setText("Poäng: " + points);
        if (active) {
            turnLabel.setText("Din tur!");
            setBorder(BorderFactory.createLineBorder(Color.BLUE, 3));
        } else {
            turnLabel.setText("Väntar på sin tur");
            setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        }
    }
}
