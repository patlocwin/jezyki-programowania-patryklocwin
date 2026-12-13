package lab03.zadanie1;

import java.awt.BorderLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class CoordinatesFrame extends JFrame {
    private final JTextField field;
    private final CoordinatesPanel panel;

    public CoordinatesFrame() {
        super("Współrzędne kliknięcia");
        field = new JTextField();
        panel = new CoordinatesPanel(field);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);

        field.setEditable(false);
        add(panel, BorderLayout.CENTER);
        add(field, BorderLayout.SOUTH);

        KeyAdapter listener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    field.setText("");
                }
            }
        };
        panel.setFocusable(true);
        panel.addKeyListener(listener);
        field.addKeyListener(listener);

        setLocationRelativeTo(null);
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        panel.requestFocusInWindow();
    }
}
