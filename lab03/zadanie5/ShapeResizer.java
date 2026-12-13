package lab03.zadanie5;

public class ShapeResizer {
    private static final int MIN = 10;
    private static final int MAX = 400;
    private static final int STEP = 10;

    public int resize(int size, int rotation) {
        size = size - rotation * STEP;
        if (size < MIN) {
            size = MIN;
        }
        if (size > MAX) {
            size = MAX;
        }
        return size;
    }
}
