package lab03.zadanie4;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public class MovePanel extends JPanel {
    private final List<Rectangle> shapes;
    private final List<Color> colors;
    private final ShapeMover mover;
    private int selected = 0;

    public MovePanel() {
        shapes = new ArrayList<>();
        colors = new ArrayList<>();
        mover = new ShapeMover();
        setBackground(Color.WHITE);

        shapes.add(new Rectangle(80, 80, 80, 80));
        colors.add(Color.BLUE);
        shapes.add(new Rectangle(300, 150, 100, 60));
        colors.add(Color.RED);
        shapes.add(new Rectangle(200, 300, 70, 70));
        colors.add(Color.GREEN);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
                for (int i = shapes.size() - 1; i >= 0; i--) {
                    if (shapes.get(i).contains(e.getPoint())) {
                        selected = i;
                        break;
                    }
                }
                repaint();
            }
        });
    }

    public void move(int keyCode) {
        if (mover.move(shapes.get(selected), keyCode, getWidth(), getHeight())) {
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < shapes.size(); i++) {
            Rectangle r = shapes.get(i);
            g.setColor(colors.get(i));
            g.fillRect(r.x, r.y, r.width, r.height);
            if (i == selected) {
                g.setColor(Color.BLACK);
                g.drawRect(r.x, r.y, r.width, r.height);
            }
        }
    }
}
