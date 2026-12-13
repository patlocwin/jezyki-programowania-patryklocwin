package lab03.zadanie2;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class DrawingCanvas {
    private BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
    private Rectangle selectionBounds;
    private BufferedImage selectionImage;

    public BufferedImage getImage() {
        return image;
    }

    public void ensureSize(int width, int height) {
        if (image.getWidth() >= width && image.getHeight() >= height) {
            return;
        }
        BufferedImage bigger = new BufferedImage(
                Math.max(width, image.getWidth()), Math.max(height, image.getHeight()),
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = bigger.createGraphics();
        g.drawImage(image, 0, 0, null);
        g.dispose();
        image = bigger;
    }

    public void drawLine(Point from, Point to) {
        Graphics2D g = image.createGraphics();
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(3));
        g.drawLine(from.x, from.y, to.x, to.y);
        g.dispose();
    }

    public static Rectangle rectangleBetween(Point a, Point b) {
        return new Rectangle(Math.min(a.x, b.x), Math.min(a.y, b.y), Math.abs(a.x - b.x), Math.abs(a.y - b.y));
    }

    public void select(Rectangle area) {
        Rectangle b = area.intersection(new Rectangle(0, 0, image.getWidth(), image.getHeight()));
        if (b.isEmpty()) {
            return;
        }

        selectionImage = new BufferedImage(b.width, b.height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = selectionImage.createGraphics();
        g.drawImage(image, 0, 0, b.width, b.height, b.x, b.y, b.x + b.width, b.y + b.height, null);
        g.dispose();

        Graphics2D c = image.createGraphics();
        c.setComposite(AlphaComposite.Clear);
        c.fillRect(b.x, b.y, b.width, b.height);
        c.dispose();
        selectionBounds = b;
    }

    public boolean hasSelection() {
        return selectionBounds != null;
    }

    public boolean selectionContains(Point p) {
        return selectionBounds != null && selectionBounds.contains(p);
    }

    public Rectangle getSelectionBounds() {
        return selectionBounds;
    }

    public BufferedImage getSelectionImage() {
        return selectionImage;
    }

    public void moveSelectionTo(int x, int y) {
        selectionBounds.setLocation(x, y);
    }

    public void commitSelection() {
        if (selectionBounds == null) {
            return;
        }
        Graphics2D g = image.createGraphics();
        g.drawImage(selectionImage, selectionBounds.x, selectionBounds.y, null);
        g.dispose();
        selectionBounds = null;
        selectionImage = null;
    }
}
