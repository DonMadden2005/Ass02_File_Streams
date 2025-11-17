import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RandProductMaker extends JFrame {

    private JTextField nameField, descField, idField, costField, countField;
    private RandomAccessFile raf;
    private int recordCount = 0;

    public RandProductMaker() {
        super("Random Access Product Maker");

        try {
            raf = new RandomAccessFile("products.dat", "rw");
            recordCount = (int)(raf.length() / Product.RECORD_SIZE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error opening file!");
        }

        // GUI layout
        setLayout(new GridLayout(6, 2, 5, 5));
        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Description:"));
        descField = new JTextField();
        add(descField);

        add(new JLabel("ID (6 chars):"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Cost:"));
        costField = new JTextField();
        add(costField);

        add(new JLabel("Record Count:"));
        countField = new JTextField("" + recordCount);
        countField.setEditable(false);
        add(countField);

        JButton addBtn = new JButton("Add Product");
        JButton quitBtn = new JButton("Quit");
        add(addBtn);
        add(quitBtn);

        addBtn.addActionListener(e -> addRecord());
        quitBtn.addActionListener(e -> System.exit(0));

        setSize(350, 260);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void addRecord() {
        try {
            // validation
            if(nameField.getText().isBlank() || descField.getText().isBlank() ||
                    idField.getText().isBlank() || costField.getText().isBlank()) {
                JOptionPane.showMessageDialog(this, "All fields required");
                return;
            }

            if(idField.getText().length() > Product.ID_LEN){
                JOptionPane.showMessageDialog(this, "ID too long!");
                return;
            }

            double cost = Double.parseDouble(costField.getText());

            Product prod = new Product(nameField.getText(),
                    descField.getText(),
                    idField.getText(),
                    cost);

            raf.seek(raf.length());
            prod.write(raf);

            recordCount++;
            countField.setText("" + recordCount);

            // clear screen
            nameField.setText("");
            descField.setText("");
            idField.setText("");
            costField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid entry.");
        }
    }

    public static void main(String[] args) {
        new RandProductMaker();
    }
}
