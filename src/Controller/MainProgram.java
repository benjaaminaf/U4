package Controller;

import javax.swing.*;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Serves as the entry point of the application.
 * Responsible for starting the application by creating
 * an instance of the Controller class.
 */
public class MainProgram {

    public static void main(String[] args) {
<<<<<<< Updated upstream

        SwingUtilities.invokeLater(MainFrame::new);
        Controller c = new Controller();

=======
        SwingUtilities.invokeLater(() -> new Controller());
>>>>>>> Stashed changes
    }
}