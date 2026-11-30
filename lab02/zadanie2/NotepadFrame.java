package lab02.zadanie2;

import java.awt.BorderLayout;
import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class NotepadFrame extends JFrame {
    private final JTextArea textArea;
    private final FileService fileService;
    private final JFileChooser fileChooser = new JFileChooser(".");
    private File currentFile;

    public NotepadFrame() {
        super("Notatnik");
        this.fileService = new FileService();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        setJMenuBar(createMenuBar());
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Plik");

        JMenuItem newItem = new JMenuItem("Nowy");
        JMenuItem openItem = new JMenuItem("Otwórz");
        JMenuItem saveItem = new JMenuItem("Zapisz");
        JMenuItem exitItem = new JMenuItem("Zamknij");

        newItem.addActionListener(e -> newDocument());
        openItem.addActionListener(e -> openFile());
        saveItem.addActionListener(e -> saveFile());
        exitItem.addActionListener(e -> dispose());

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        return menuBar;
    }

    private void newDocument() {
        textArea.setText("");
        currentFile = null;
        setTitle("Notatnik");
    }

    private void openFile() {
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                String content = fileService.readFile(file);
                textArea.setText(content);
                currentFile = file;
                setTitle("Notatnik - " + file.getName());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Nie udało się otworzyć pliku: " + ex.getMessage(),
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void saveFile() {
        File targetFile = currentFile;
        if (targetFile == null) {
            int result = fileChooser.showSaveDialog(this);
            if (result != JFileChooser.APPROVE_OPTION) {
                return;
            }
            targetFile = fileChooser.getSelectedFile();
        }

        try {
            fileService.writeFile(targetFile, textArea.getText());
            currentFile = targetFile;
            setTitle("Notatnik - " + targetFile.getName());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nie udało się zapisać pliku: " + ex.getMessage(),
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
