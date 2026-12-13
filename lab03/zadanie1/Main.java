package lab03.zadanie1;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                CoordinatesFrame frame = new CoordinatesFrame();
                frame.setVisible(true);
            }
        });
    }
}
