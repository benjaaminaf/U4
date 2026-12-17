
package Controller;

//only imports what is strictly necessary from view-package
import Model.ScoreboardManager;
import View.MainFrame;
import View.ButtonType;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Acts as the controller in the MVC architecture and manages
 * communication between the model and the view.
 * Responsible for handling user interactions, managing orders,
 * available products and updating the graphical user interface.
 */
public class Controller {
    private final MainFrame View;
    private final ScoreboardManager scores;
    private final int[] points = new int[2];
    private boolean[][] taken;
    private int current;
    private int moves;

    /**
     * Initializes the model and view components, loads standard
     * products and configures the initial state of the GUI.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Controller() {
<<<<<<< Updated upstream
=======
        scores = new ScoreboardManager();
        view = new MainFrame();
>>>>>>> Stashed changes
    }

    /**
     * Handles button interactions and calls the corresponding method.
     *
     * @param button the type of button pressed by the user
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void buttonPressed(ButtonType button) {

    }
}