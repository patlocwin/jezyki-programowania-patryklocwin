package lab03.zadanie3;

import java.awt.Point;
import java.awt.Shape;
import java.awt.geom.AffineTransform;

public class ShapeAnimator {
    public double secondsSince(long startTime) {
        return (System.currentTimeMillis() - startTime) / 1000.0;
    }

    public double progress(long startTime, double durationSeconds) {
        if (durationSeconds <= 0) {
            return 1.0;
        }
        return Math.min(1.0, secondsSince(startTime) / durationSeconds);
    }

    public Shape shapeAt(Shape start, Point target, double progress) {
        double dx = (target.x - start.getBounds2D().getCenterX()) * progress;
        double dy = (target.y - start.getBounds2D().getCenterY()) * progress;
        return AffineTransform.getTranslateInstance(dx, dy).createTransformedShape(start);
    }
}
