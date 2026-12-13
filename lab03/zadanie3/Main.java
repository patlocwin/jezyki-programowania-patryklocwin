package lab03.zadanie3;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                AnimationFrame frame = new AnimationFrame();
                frame.setVisible(true);
            }
        });
    }
}
