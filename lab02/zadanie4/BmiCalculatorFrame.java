package lab02.zadanie4;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class BmiCalculatorFrame extends JFrame {
    private final JTextField weightField;
    private final JTextField heightField;
    private final JLabel resultLabel;
    private final BmiCalculator calculator;

    public BmiCalculatorFrame() {
        super("Kalkulator BMI");
        this.calculator = new BmiCalculator();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 220);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        weightField = new JTextField();
        heightField = new JTextField();
        JButton calculateButton = new JButton("Oblicz");

        calculateButton.addActionListener(e -> calculateBmi());
        heightField.addActionListener(e -> calculateBmi());

        formPanel.add(new JLabel("Waga (kg):"));
        formPanel.add(weightField);
        formPanel.add(new JLabel("Wzrost (cm):"));
        formPanel.add(heightField);
        formPanel.add(new JLabel());
        formPanel.add(calculateButton);

        resultLabel = new JLabel("Wynik BMI: -", SwingConstants.CENTER);
        resultLabel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        add(formPanel, BorderLayout.CENTER);
        add(resultLabel, BorderLayout.SOUTH);
    }

    private void calculateBmi() {
        try {
            double weight = Double.parseDouble(weightField.getText().trim().replace(',', '.'));
            double height = Double.parseDouble(heightField.getText().trim().replace(',', '.'));

            if (weight <= 0 || height <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Waga i wzrost muszą być większe od zera.",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            double bmi = calculator.calculate(weight, height);
            String category = calculator.getCategory(bmi);
            resultLabel.setText(String.format("Wynik BMI: %.2f (%s)", bmi, category));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Wprowadź poprawne wartości liczbowe.",
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
