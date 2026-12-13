package lab03.zadanie2;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                DrawingFrame frame = new DrawingFrame();
                frame.setVisible(true);
            }
        });
    }
}
