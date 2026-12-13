package lab03.zadanie5;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MouseEventsFrame extends JFrame {
    public MouseEventsFrame() {
        super("Rzadkie zdarzenia myszy");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 450);

        add(new JLabel("Kółko myszy zmienia rozmiar koła, komunikaty są w konsoli"), BorderLayout.NORTH);
        add(new MouseEventsPanel(), BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }
}
