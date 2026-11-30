package lab02.zadanie3;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

public class ShoppingListFrame extends JFrame {
    private final JTextField itemField;
    private final DefaultListModel<String> listModel;
    private final JList<String> shoppingList;

    public ShoppingListFrame() {
        super("Lista zakupów");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        JLabel label = new JLabel("Produkt:");
        itemField = new JTextField(16);
        JButton addButton = new JButton("Dodaj");

        addButton.addActionListener(e -> addItem());
        itemField.addActionListener(e -> addItem());

        topPanel.add(label);
        topPanel.add(itemField);
        topPanel.add(addButton);

        listModel = new DefaultListModel<>();
        shoppingList = new JList<>(listModel);
        shoppingList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(shoppingList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        JButton removeButton = new JButton("Usuń zaznaczony");
        removeButton.addActionListener(e -> removeSelectedItem());
        bottomPanel.add(removeButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addItem() {
        String item = itemField.getText().trim();
        if (item.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Podaj nazwę produktu.",
                    "Uwaga",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        listModel.addElement(item);
        itemField.setText("");
        itemField.requestFocusInWindow();
    }

    private void removeSelectedItem() {
        int selectedIndex = shoppingList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Zaznacz produkt do usunięcia.",
                    "Uwaga",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        listModel.remove(selectedIndex);
    }
}
