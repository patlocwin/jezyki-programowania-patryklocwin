package lab03.zadanie5;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import javax.swing.JPanel;

public class MouseEventsPanel extends JPanel {
    private final ShapeResizer resizer;
    private int size = 100;

    public MouseEventsPanel() {
        resizer = new ShapeResizer();
        setBackground(Color.WHITE);

        MouseAdapter listener = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                System.out.println("Kursor wszedł na obszar rysowania");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                System.out.println("Kursor opuścił obszar rysowania");
            }

            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println("Naciśnięto przycisk myszy w punkcie " + e.getX() + ", " + e.getY());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                System.out.println("Zwolniono przycisk myszy w punkcie " + e.getX() + ", " + e.getY());
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                size = resizer.resize(size, e.getWheelRotation());
                System.out.println("Kółko myszy, nowy rozmiar: " + size);
                repaint();
            }
        };
        addMouseListener(listener);
        addMouseWheelListener(listener);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.MAGENTA);
        g.fillOval((getWidth() - size) / 2, (getHeight() - size) / 2, size, size);
    }
}
