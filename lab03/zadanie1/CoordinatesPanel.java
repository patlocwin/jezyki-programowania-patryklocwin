package lab03.zadanie1;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CoordinatesPanel extends JPanel {
    private final ClickPoint point;

    public CoordinatesPanel(JTextField field) {
        point = new ClickPoint();
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                requestFocusInWindow();
                point.set(e.getX(), e.getY());
                field.setText(point.toText());
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        point.draw(g);
    }
}
