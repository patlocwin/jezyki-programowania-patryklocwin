package lab03.zadanie1;

import java.awt.Color;
import java.awt.Graphics;

public class ClickPoint {
    private int x = -1;
    private int y = -1;

    public void set(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String toText() {
        return "x = " + x + ", y = " + y;
    }

    public void draw(Graphics g) {
        if (x < 0) {
            return;
        }
        g.setColor(Color.RED);
        g.fillOval(x - 4, y - 4, 8, 8);
    }
}
