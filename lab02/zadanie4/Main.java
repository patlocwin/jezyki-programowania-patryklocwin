package lab02.zadanie4;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                BmiCalculatorFrame frame = new BmiCalculatorFrame();
                frame.setVisible(true);
            }
        });
    }
}
