import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShoppingListApp extends JFrame {

    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> itemsList;
    private DefaultListModel<String> listModel;
    private JScrollPane scroll;

    public ShoppingListApp() {
        setTitle("Shopping List App");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());

        itemInput = new JTextField();
        addButton = new JButton("Dodaj");

        topPanel.add(itemInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();

        itemsList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(itemsList);

        add(scrollPane, BorderLayout.CENTER);

        deleteButton = new JButton("Usuń zaznaczone");
        add(deleteButton, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String item = itemInput.getText().trim();
                if (!item.isEmpty()) {
                    listModel.addElement(item);
                    itemInput.setText("");
                }
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = itemsList.getSelectedIndex();
                if (selectedIndex != -1) {
                    listModel.remove(selectedIndex);
                } else {
                    JOptionPane.showMessageDialog(
                            ShoppingListApp.this,
                            "Nie zaznaczono żadnego elementu!",
                            "Błąd",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ShoppingListApp().setVisible(true);
        });
    }
}
