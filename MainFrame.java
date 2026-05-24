package assign3;
import javax.swing.border.EmptyBorder;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.Font;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;   // Name
    private JTextField textField_1; // Roll Number
    private JTextArea textArea;     // Remarks
    private JComboBox<String> comboBox;
    private JRadioButton rdbtnNewRadioButton, rdbtnNewRadioButton_1;
    private ButtonGroup group;

    // --- Custom Exceptions ---
    class EmptyFieldException extends Exception {
        public EmptyFieldException(String msg) { super(msg); }
    }
    class InvalidRollNumberException extends Exception {
        public InvalidRollNumberException(String msg) { super(msg); }
    }
    class InvalidDateException extends Exception {
        public InvalidDateException(String msg) { super(msg); }
    }
    class NullSelectionException extends Exception {
        public NullSelectionException(String msg) { super(msg); }
    }
    // Mandatory Custom Exception
    class CustomLibraryException extends Exception {
        public CustomLibraryException(String msg) { super(msg); }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                MainFrame frame = new MainFrame();
                frame.setTitle("Library Book Management System");
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public MainFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 561, 450);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("NAME:");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel.setBounds(112, 33, 80, 14);
        contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Roll Number:");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel_1.setBounds(112, 87, 102, 14);
        contentPane.add(lblNewLabel_1);

        JLabel lblNewLabel_2 = new JLabel("Remarks:");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel_2.setBounds(112, 135, 84, 14);
        contentPane.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("Book Selection:");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel_3.setBounds(112, 210, 102, 14);
        contentPane.add(lblNewLabel_3);

        JLabel lblNewLabel_4 = new JLabel("Book Type:");
        lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel_4.setBounds(112, 251, 102, 14);
        contentPane.add(lblNewLabel_4);

        JButton btnNewButton = new JButton("Issue");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    issueBook();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(contentPane, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                    JOptionPane.showMessageDialog(contentPane, "Operation Completed", "Info", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        btnNewButton.setBounds(107, 331, 89, 23);
        contentPane.add(btnNewButton);

        JButton btnNewButton_1 = new JButton("Reset");
        btnNewButton_1.addActionListener(e -> {
            textField.setText("");
            textField_1.setText("");
            textArea.setText("");
            comboBox.setSelectedIndex(-1);
            group.clearSelection();
        });
        btnNewButton_1.setBounds(220, 331, 89, 23);
        contentPane.add(btnNewButton_1);

        JButton btnNewButton_2 = new JButton("Exit");
        btnNewButton_2.addActionListener(e -> System.exit(0));
        btnNewButton_2.setBounds(333, 331, 89, 23);
        contentPane.add(btnNewButton_2);

        textField = new JTextField();
        textField.setBounds(204, 32, 150, 20);
        contentPane.add(textField);

        textField_1 = new JTextField();
        textField_1.setBounds(204, 86, 150, 20);
        contentPane.add(textField_1);

        textArea = new JTextArea();
        textArea.setBounds(206, 132, 270, 43);
        contentPane.add(textArea);

        comboBox = new JComboBox<>();
        comboBox.setModel(new DefaultComboBoxModel<>(new String[] {"Programming", "AI", "Databases", "Networking"}));
        comboBox.setSelectedIndex(-1); // no default selection
        comboBox.setBounds(241, 208, 183, 22);
        contentPane.add(comboBox);

        rdbtnNewRadioButton = new JRadioButton("New Book");
        rdbtnNewRadioButton.setBounds(220, 249, 84, 23);
        contentPane.add(rdbtnNewRadioButton);

        rdbtnNewRadioButton_1 = new JRadioButton("Old Edition");
        rdbtnNewRadioButton_1.setBounds(333, 249, 102, 23);
        contentPane.add(rdbtnNewRadioButton_1);

        group = new ButtonGroup();
        group.add(rdbtnNewRadioButton_1);
        group.add(rdbtnNewRadioButton);
    }

    private void issueBook() throws Exception {
        String name = textField.getText().trim();
        String roll = textField_1.getText().trim();
        String remarks = textArea.getText().trim();
        String category = (String) comboBox.getSelectedItem();
        String bookType = rdbtnNewRadioButton.isSelected() ? "New" :
                          rdbtnNewRadioButton_1.isSelected() ? "Old" : null;

        // --- Exception Handling ---
        if (name.isEmpty() || roll.isEmpty()) throw new EmptyFieldException("Name or Roll Number cannot be empty.");
        if (!roll.matches("\\d+")) throw new InvalidRollNumberException("Roll Number must be numeric only.");
        if (category == null) throw new NullSelectionException("Please select a book category.");
        if (bookType == null) throw new NullSelectionException("Please select a book type.");

        try {
            int rollNum = Integer.parseInt(roll); // may throw NumberFormatException
            // Simulate date validation (Issue vs Return date)
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date issueDate = sdf.parse("20/05/2026"); // fixed for demo
            Date returnDate = sdf.parse("19/05/2026"); // invalid for demo
            if (returnDate.before(issueDate)) throw new InvalidDateException("Return date cannot be earlier than issue date.");

            // Custom Exception Example
            if (rollNum < 0) throw new CustomLibraryException("Roll number cannot be negative.");

            JOptionPane.showMessageDialog(contentPane, "Book Issued Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException nfe) {
            throw new NumberFormatException("Invalid number format for Roll Number.");
        } catch (ParseException pe) {
            throw new InvalidDateException("Date parsing error.");
        }
    }
}
