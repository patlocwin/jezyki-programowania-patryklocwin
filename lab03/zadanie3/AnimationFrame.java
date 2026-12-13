package lab03.zadanie3;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class AnimationFrame extends JFrame {
    private final JLabel info;

    public AnimationFrame() {
        super("Przesuwanie figur z uwzględnieniem czasu");
        info = new JLabel("Kliknij figurę, a potem kliknij w nowe miejsce");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);

        add(info, BorderLayout.NORTH);
        add(new AnimationPanel(info), BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }
}
