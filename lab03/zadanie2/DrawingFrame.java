package lab03.zadanie2;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DrawingFrame extends JFrame {
    public DrawingFrame() {
        super("Rysowanie i przesuwanie zaznaczenia");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);

        add(new JLabel("LPM - rysowanie, Shift + LPM - zaznaczanie obszaru, przeciągnięcie zaznaczenia - przesuwanie"),
                BorderLayout.NORTH);
        add(new DrawingPanel(), BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }
}
