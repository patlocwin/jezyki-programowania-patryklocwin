package lab03.zadanie6;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                KeyEventsFrame frame = new KeyEventsFrame();
                frame.setVisible(true);
            }
        });
    }
}
