package lab03.zadanie4;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MoveFrame frame = new MoveFrame();
                frame.setVisible(true);
            }
        });
    }
}
