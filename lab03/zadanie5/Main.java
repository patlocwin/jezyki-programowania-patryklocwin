package lab03.zadanie5;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MouseEventsFrame frame = new MouseEventsFrame();
                frame.setVisible(true);
            }
        });
    }
}
