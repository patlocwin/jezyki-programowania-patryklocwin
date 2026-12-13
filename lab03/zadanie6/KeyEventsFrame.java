package lab03.zadanie6;

import java.awt.BorderLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class KeyEventsFrame extends JFrame {
    private final KeyEventsPanel panel;

    public KeyEventsFrame() {
        super("Rzadkie zdarzenia klawiatury");
        panel = new KeyEventsPanel();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 450);

        add(new JLabel("R/G/B - kolor, Shift - owal, Ctrl - trójkąt (do zwolnienia klawisza)"), BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        panel.setFocusable(true);
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                panel.pressed(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                panel.released(e.getKeyCode());
            }
        });

        setLocationRelativeTo(null);
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        panel.requestFocusInWindow();
    }
}
