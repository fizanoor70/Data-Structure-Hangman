
package Hangmangame;

import javax.swing.*;
import java.awt.*;

public class StickmanPanel extends JPanel {

    private int wrongGuesses = 0;

    public void setWrongGuesses(int wrongGuesses) {
        this.wrongGuesses = wrongGuesses;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(4));

        g2.drawLine(50, 250, 200, 250);
        g2.drawLine(125, 250, 125, 40);
        g2.drawLine(125, 40, 230, 40);
        g2.drawLine(230, 40, 230, 70);

        if (wrongGuesses >= 1) g2.drawOval(210, 70, 40, 40);
        if (wrongGuesses >= 2) g2.drawLine(230, 110, 230, 180);
        if (wrongGuesses >= 3) g2.drawLine(230, 125, 200, 160);
        if (wrongGuesses >= 4) g2.drawLine(230, 125, 260, 160);
        if (wrongGuesses >= 5) g2.drawLine(230, 180, 205, 225);
        if (wrongGuesses >= 6) g2.drawLine(230, 180, 255, 225);
    }
}
