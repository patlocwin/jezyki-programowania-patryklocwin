package lab03.zadanie3;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Shape;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class AnimationPanel extends JPanel {
    private final List<Shape> shapes;
    private final List<Color> colors;
    private final ShapeAnimator animator;
    private final JLabel info;

    private int selected = -1;
    private long clickTime;

    public AnimationPanel(JLabel info) {
        shapes = new ArrayList<>();
        colors = new ArrayList<>();
        animator = new ShapeAnimator();
        this.info = info;
        setBackground(Color.WHITE);

        shapes.add(new Rectangle2D.Double(50, 60, 80, 60));
        colors.add(Color.BLUE);
        shapes.add(new Ellipse2D.Double(250, 100, 90, 90));
        colors.add(Color.RED);
        shapes.add(new Rectangle2D.Double(450, 200, 70, 70));
        colors.add(Color.GREEN);
        shapes.add(new Ellipse2D.Double(150, 300, 100, 60));
        colors.add(Color.ORANGE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (selected < 0) {
                    selectAt(e.getPoint());
                } else {
                    startMove(e.getPoint());
                }
            }
        });
    }

    private void selectAt(Point p) {
        for (int i = shapes.size() - 1; i >= 0; i--) {
            if (shapes.get(i).contains(p)) {
                selected = i;
                clickTime = System.currentTimeMillis();
                info.setText("Wybrano figurę, kliknij w miejsce docelowe");
                repaint();
                return;
            }
        }
    }

    private void startMove(Point target) {
        double duration = animator.secondsSince(clickTime);
        Shape startShape = shapes.get(selected);
        long moveStart = System.currentTimeMillis();
        info.setText("Czas: " + duration + " s");

        double progress = 0;
        while (progress < 1.0) {
            progress = animator.progress(moveStart, duration);
            shapes.set(selected, animator.shapeAt(startShape, target, progress));
            paintImmediately(0, 0, getWidth(), getHeight());
            try {
                Thread.sleep(15);
            } catch (InterruptedException ex) {
                return;
            }
        }
        selected = -1;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        for (int i = 0; i < shapes.size(); i++) {
            g2.setColor(colors.get(i));
            g2.fill(shapes.get(i));
            if (i == selected) {
                g2.setColor(Color.BLACK);
                g2.draw(shapes.get(i));
            }
        }
    }
}
