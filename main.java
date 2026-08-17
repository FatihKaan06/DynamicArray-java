package DynamicArray;

import java.awt.*;
import javax.swing.*;

public class main extends JFrame {

    private final DynamicArray<String> dynamicArray;
    private final JTextArea displayArea;

    public main() {
        dynamicArray = new DynamicArray<>();

        setTitle("Dynamic Array Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5));
        JButton btnShow = new JButton("Show");
        JButton btnAdd = new JButton("Add");
        JButton btnInsert = new JButton("Insert");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");

        buttonPanel.add(btnShow);
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnInsert);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        add(buttonPanel, BorderLayout.SOUTH);

        // 1- Diziyi göster
        btnShow.addActionListener(e -> refreshDisplay(""));

        // 2- Sona veri ekle (metin veya sayı, hepsi metin olarak saklanır)
        btnAdd.addActionListener(e -> {
            String value = askForText("Enter the data in order to add:");
            if (value != null) {
                dynamicArray.add(value);
                refreshDisplay("Data has been added!");
            }
        });

        // 3- Araya veri ekle
        btnInsert.addActionListener(e -> {
            Integer index = askForInt("Enter index which will add (0.." + dynamicArray.size() + "):");
            if (index == null) return;
            String value = askForText("Enter data whivh will add:");
            if (value == null) return;

            boolean ok = dynamicArray.insert(index, value);
            refreshDisplay(ok ? "Data has been inserted!" : "Invalid index!");
        });

        // 4- Veri sil
        btnDelete.addActionListener(e -> {
            String value = askForText("Enter data in order to delete:");
            if (value == null) return;

            boolean ok = dynamicArray.deleteValue(value);
            refreshDisplay(ok ? "Data has been deleted" : "Value not found!");
        });

        // 5- Veri ara
        btnSearch.addActionListener(e -> {
            String value = askForText("Enter data to search:");
            if (value == null) return;

            int index = dynamicArray.search(value);
            String message = (index == -1)
                    ? "\"" + value + "\" Not found in array"
                    : "\"" + value + "\" value found in index: " + index ;
            refreshDisplay(message);
        });
    }

    // Kullanıcıdan metin girdisi al, boşsa/iptal edilirse null döner
    private String askForText(String message) {
        String input = JOptionPane.showInputDialog(this, message);
        if (input == null || input.trim().isEmpty()) return null;
        return input.trim();
    }

    // Kullanıcıdan tam sayı girdisi al (sadece index için kullanılıyor)
    private Integer askForInt(String message) {
        String input = JOptionPane.showInputDialog(this, message);
        if (input == null || input.trim().isEmpty()) return null;
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid number!");
            return null;
        }
    }

    private void refreshDisplay(String message) {
        String prefix = message.isEmpty() ? "" : message + "\n";
        displayArea.setText(prefix + dynamicArray.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new main().setVisible(true));
    }
}
