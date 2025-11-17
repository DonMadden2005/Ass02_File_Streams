import javax.swing.*;
import java.awt.*;
import java.io.*;

public class RandProductSearch extends JFrame {

    private JTextField searchField;
    private JTextArea displayArea;

    public RandProductSearch() {
        super("Random Access Product Search");

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter partial product name:"));
        searchField = new JTextField(15);
        topPanel.add(searchField);
        JButton searchBtn = new JButton("Search");
        topPanel.add(searchBtn);

        add(topPanel, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JButton quitBtn = new JButton("Quit");
        add(quitBtn, BorderLayout.SOUTH);

        searchBtn.addActionListener(e -> search());
        quitBtn.addActionListener(e -> System.exit(0));

        setSize(500, 350);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void search() {
        displayArea.setText("");
        String search = searchField.getText().toLowerCase();

        if(search.isBlank()){
            displayArea.setText("Please enter a search term.");
            return;
        }

        try (RandomAccessFile raf = new RandomAccessFile("products.dat", "r")) {
            long records = raf.length() / Product.RECORD_SIZE;

            for (int i = 0; i < records; i++) {
                raf.seek(i * Product.RECORD_SIZE);
                Product p = new Product();
                p.read(raf);
                if (p.getName().toLowerCase().contains(search)) {
                    displayArea.append(p.toString() + "\n");
                }
            }
        } catch (IOException e) {
            displayArea.setText("Error reading file.");
        }
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}
