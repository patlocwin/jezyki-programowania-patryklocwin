package lab03.zadanie6;

import java.awt.Color;
import java.awt.event.KeyEvent;

public class ShapeStyle {
    public static final int RECTANGLE = 0;
    public static final int OVAL = 1;
    public static final int TRIANGLE = 2;

    private Color color = Color.ORANGE;
    private int shape = RECTANGLE;

    public Color getColor() {
        return color;
    }

    public int getShape() {
        return shape;
    }

    public boolean pressed(int keyCode) {
        if (keyCode == KeyEvent.VK_R) {
            color = Color.RED;
        } else if (keyCode == KeyEvent.VK_G) {
            color = Color.GREEN;
        } else if (keyCode == KeyEvent.VK_B) {
            color = Color.BLUE;
        } else if (keyCode == KeyEvent.VK_SHIFT) {
            shape = OVAL;
        } else if (keyCode == KeyEvent.VK_CONTROL) {
            shape = TRIANGLE;
        } else {
            return false;
        }
        return true;
    }

    public boolean released(int keyCode) {
        if (keyCode == KeyEvent.VK_R || keyCode == KeyEvent.VK_G || keyCode == KeyEvent.VK_B) {
            color = Color.ORANGE;
        } else if (keyCode == KeyEvent.VK_SHIFT || keyCode == KeyEvent.VK_CONTROL) {
            shape = RECTANGLE;
        } else {
            return false;
        }
        return true;
    }
}
