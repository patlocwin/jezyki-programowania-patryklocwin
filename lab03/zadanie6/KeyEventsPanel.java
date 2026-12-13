package lab03.zadanie6;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class KeyEventsPanel extends JPanel {
    private final ShapeStyle style;

    public KeyEventsPanel() {
        style = new ShapeStyle();
        setBackground(Color.WHITE);
    }

    public void pressed(int keyCode) {
        if (style.pressed(keyCode)) {
            repaint();
        }
    }

    public void released(int keyCode) {
        if (style.released(keyCode)) {
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int w = 160;
        int h = 120;
        int x = (getWidth() - w) / 2;
        int y = (getHeight() - h) / 2;

        g.setColor(style.getColor());
        if (style.getShape() == ShapeStyle.OVAL) {
            g.fillOval(x, y, w, h);
        } else if (style.getShape() == ShapeStyle.TRIANGLE) {
            g.fillPolygon(new int[]{x, x + w / 2, x + w}, new int[]{y + h, y, y + h}, 3);
        } else {
            g.fillRect(x, y, w, h);
        }
    }
}
