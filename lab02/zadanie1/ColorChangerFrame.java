package lab02.zadanie1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ColorChangerFrame extends JFrame {
    private final JTextField colorField;
    private final JPanel colorPanel;
    private final ColorMapper colorMapper;

    public ColorChangerFrame() {
        super("Zmiana koloru tła");
        this.colorMapper = new ColorMapper();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel label = new JLabel("Nazwa koloru:");
        colorField = new JTextField(15);
        JButton changeButton = new JButton("Zmień kolor");

        changeButton.addActionListener(e -> changeBackgroundColor());
        colorField.addActionListener(e -> changeBackgroundColor());

        topPanel.add(label);
        topPanel.add(colorField);
        topPanel.add(changeButton);

        colorPanel = new JPanel();
        colorPanel.setBackground(Color.WHITE);

        add(topPanel, BorderLayout.NORTH);
        add(colorPanel, BorderLayout.CENTER);
    }

    private void changeBackgroundColor() {
        String input = colorField.getText();
        Color color = colorMapper.findColor(input);

        if (color == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nieznany kolor: \"" + input + "\".\nDostępne kolory: czerwony, zielony, niebieski, żółty, czarny, biały, szary, pomarańczowy, różowy, fioletowy, cyjan, magenta.",
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        colorPanel.setBackground(color);
    }
}
