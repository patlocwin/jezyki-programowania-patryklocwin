package lab02.zadanie2;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                NotepadFrame frame = new NotepadFrame();
                frame.setVisible(true);
            }
        });
    }
}
