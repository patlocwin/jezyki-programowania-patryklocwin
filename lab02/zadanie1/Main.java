package lab02.zadanie1;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ColorChangerFrame frame = new ColorChangerFrame();
                frame.setVisible(true);
            }
        });
    }
}
