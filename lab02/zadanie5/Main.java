package lab02.zadanie5;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                CipherFrame frame = new CipherFrame();
                frame.setVisible(true);
            }
        });
    }
}
