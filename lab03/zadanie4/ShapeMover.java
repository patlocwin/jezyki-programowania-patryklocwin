package lab03.zadanie4;

import java.awt.Rectangle;
import java.awt.event.KeyEvent;

public class ShapeMover {
    private static final int STEP = 10;

    public boolean move(Rectangle shape, int keyCode, int width, int height) {
        if (keyCode == KeyEvent.VK_UP) {
            shape.y -= STEP;
        } else if (keyCode == KeyEvent.VK_DOWN) {
            shape.y += STEP;
        } else if (keyCode == KeyEvent.VK_LEFT) {
            shape.x -= STEP;
        } else if (keyCode == KeyEvent.VK_RIGHT) {
            shape.x += STEP;
        } else {
            return false;
        }

        shape.x = Math.max(0, Math.min(shape.x, width - shape.width));
        shape.y = Math.max(0, Math.min(shape.y, height - shape.height));
        return true;
    }
}
