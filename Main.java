package Hangmangame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // GUI ko Swing ke sahi tareeqe se chalao
        SwingUtilities.invokeLater(() -> new HangmanGUI());
    }
}