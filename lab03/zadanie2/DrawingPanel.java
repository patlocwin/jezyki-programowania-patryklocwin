package lab03.zadanie2;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

public class DrawingPanel extends JPanel {
    private final DrawingCanvas canvas;

    private Point lastPoint;
    private Point selectionStart;
    private Rectangle selectionRect;
    private Point dragOffset;

    public DrawingPanel() {
        canvas = new DrawingCanvas();
        setBackground(Color.WHITE);

        MouseAdapter listener = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                canvas.ensureSize(getWidth(), getHeight());
                if (e.isShiftDown()) {
                    canvas.commitSelection();
                    selectionStart = e.getPoint();
                    selectionRect = new Rectangle(e.getPoint());
                } else if (canvas.selectionContains(e.getPoint())) {
                    Rectangle b = canvas.getSelectionBounds();
                    dragOffset = new Point(e.getX() - b.x, e.getY() - b.y);
                } else {
                    canvas.commitSelection();
                    lastPoint = e.getPoint();
                }
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (selectionStart != null) {
                    selectionRect = DrawingCanvas.rectangleBetween(selectionStart, e.getPoint());
                } else if (dragOffset != null) {
                    canvas.moveSelectionTo(e.getX() - dragOffset.x, e.getY() - dragOffset.y);
                } else if (lastPoint != null) {
                    canvas.drawLine(lastPoint, e.getPoint());
                    lastPoint = e.getPoint();
                }
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (selectionStart != null) {
                    canvas.select(selectionRect);
                    selectionRect = null;
                    selectionStart = null;
                }
                dragOffset = null;
                lastPoint = null;
                repaint();
            }
        };
        addMouseListener(listener);
        addMouseMotionListener(listener);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(canvas.getImage(), 0, 0, null);

        Rectangle frame = selectionRect;
        if (canvas.hasSelection()) {
            frame = canvas.getSelectionBounds();
            g.drawImage(canvas.getSelectionImage(), frame.x, frame.y, null);
        }
        if (frame != null) {
            g.setColor(Color.BLUE);
            g.drawRect(frame.x, frame.y, frame.width, frame.height);
        }
    }
}
