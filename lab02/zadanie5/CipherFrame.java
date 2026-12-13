package lab02.zadanie5;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CipherFrame extends JFrame {
    private static final String CAESAR_OPTION = "Szyfr Cezara";
    private static final String ROT13_OPTION = "ROT13";

    private final JTextField inputField;
    private final JComboBox<String> cipherBox;
    private final JTextField outputField;
    private final TextCipher textCipher;

    public CipherFrame() {
        super("Szyfrowanie tekstu");
        this.textCipher = new TextCipher();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 230);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        inputField = new JTextField();
        cipherBox = new JComboBox<>(new String[]{CAESAR_OPTION, ROT13_OPTION});
        JButton encryptButton = new JButton("Szyfruj");
        outputField = new JTextField();
        outputField.setEditable(false);

        encryptButton.addActionListener(e -> encryptText());
//        inputField.addActionListener(e -> encryptText());

        panel.add(new JLabel("Tekst wejściowy:"));
        panel.add(inputField);
        panel.add(new JLabel("Rodzaj szyfrowania:"));
        panel.add(cipherBox);
        panel.add(new JLabel());
        panel.add(encryptButton);
        panel.add(new JLabel("Zaszyfrowany tekst:"));
        panel.add(outputField);

        add(panel, BorderLayout.CENTER);
    }

    private void encryptText() {
        String text = inputField.getText();
        String selected = (String) cipherBox.getSelectedItem();

        if (ROT13_OPTION.equals(selected)) {
            outputField.setText(textCipher.encryptRot13(text));
        } else {
            outputField.setText(textCipher.encryptCaesar(text, 3));
        }
    }
}
