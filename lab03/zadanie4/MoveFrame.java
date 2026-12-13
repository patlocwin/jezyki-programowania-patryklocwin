package lab03.zadanie4;

import java.awt.BorderLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MoveFrame extends JFrame {
    private final MovePanel panel;

    public MoveFrame() {
        super("Przesuwanie figury strzałkami");
        panel = new MovePanel();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);

        add(new JLabel("Kliknij figurę, aby ją wybrać, i przesuwaj ją strzałkami"), BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        panel.setFocusable(true);
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                panel.move(e.getKeyCode());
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
