package controller;

import View.MainFrame;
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

        SwingUtilities.invokeLater(MainFrame::new);
        controller.Controller theController = new controller.Controller();

    }
}