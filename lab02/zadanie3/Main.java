package lab02.zadanie3;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ShoppingListFrame frame = new ShoppingListFrame();
                frame.setVisible(true);
            }
        });
    }
}
