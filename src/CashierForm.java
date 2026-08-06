import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class CashierForm extends JFrame {

    private final JTextField nameField;
    private final JTextField genderField;
    private final JTextField phoneField;
    private final JTextField emailField;
    private final JTextField addressField;
    private final JTextField salaryField;
    private final JTextField shiftField;
    private final JTextField searchField;
    private final JTable table;
    private final DefaultTableModel tableModel;

    public CashierForm() {
        setTitle("Cashier Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(10, 35, 66));

        JLabel title = new JLabel("** CASHIER MANAGEMENT **");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        formPanel.setBackground(new Color(10, 35, 66));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        nameField = createField(formPanel, "Cashier Name:");
        genderField = createField(formPanel, "Gender:");
        phoneField = createField(formPanel, "Phone:");
        emailField = createField(formPanel, "Email:");
        addressField = createField(formPanel, "Address:");
        salaryField = createField(formPanel, "Salary:");
        shiftField = createField(formPanel, "Shift Time:");

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(10, 35, 66));

        JButton addBtn = createButton("[ + ] ADD", new Color(0, 153, 76));
        JButton viewBtn = createButton("[ * ] VIEW ALL", new Color(0, 102, 204));
        JButton updateBtn = createButton("[ ~ ] UPDATE", new Color(204, 102, 0));
        JButton deleteBtn = createButton("[ X ] DELETE", new Color(204, 0, 0));
        JButton clearBtn = createButton("[ 0 ] CLEAR", new Color(100, 100, 100));

        btnPanel.add(addBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(clearBtn);

        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.setBackground(new Color(10, 35, 66));

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setForeground(Color.WHITE);
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));

        searchField = new JTextField(20);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton searchBtn = createButton("[ ? ] SEARCH", new Color(0, 153, 153));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        String[] columns = {"ID", "Name", "Gender", "Phone", "Salary", "Shift"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(0, 153, 153));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(10, 35, 66));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(btnPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(searchPanel, BorderLayout.CENTER);
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);

        addBtn.addActionListener(e -> addCashier());
        viewBtn.addActionListener(e -> viewCashiers());
        deleteBtn.addActionListener(e -> deleteCashier());
        searchBtn.addActionListener(e -> searchCashier());
        clearBtn.addActionListener(e -> clearFields());
        updateBtn.addActionListener(e -> updateCashier());

        viewCashiers();
    }

    private JTextField createField(JPanel panel, String label) {
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        panel.add(lbl);
        panel.add(field);
        return field;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void addCashier() {
        String query = "INSERT INTO Cashier "
                + "(AdminID, CashierName, Gender, PhoneNumber, Email, Address, Salary, ShiftTime) "
                + "VALUES (1, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, nameField.getText());
            stmt.setString(2, genderField.getText());
            stmt.setString(3, phoneField.getText());
            stmt.setString(4, emailField.getText());
            stmt.setString(5, addressField.getText());
            stmt.setDouble(6, Double.parseDouble(salaryField.getText()));
            stmt.setString(7, shiftField.getText());

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                JOptionPane.showMessageDialog(this,
                    "Cashier Added Successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                viewCashiers();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewCashiers() {
        tableModel.setRowCount(0);
        String query = "SELECT * FROM Cashier";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while(rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("CashierID"),
                    rs.getString("CashierName"),
                    rs.getString("Gender"),
                    rs.getString("PhoneNumber"),
                    rs.getDouble("Salary"),
                    rs.getString("ShiftTime")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchCashier() {
        tableModel.setRowCount(0);
        String query = "SELECT * FROM Cashier WHERE CashierName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + searchField.getText() + "%");
            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("CashierID"),
                    rs.getString("CashierName"),
                    rs.getString("Gender"),
                    rs.getString("PhoneNumber"),
                    rs.getDouble("Salary"),
                    rs.getString("ShiftTime")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateCashier() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a cashier from table!",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String query = "UPDATE Cashier SET CashierName=?, Gender=?, PhoneNumber=?, "
                + "Email=?, Address=?, Salary=?, ShiftTime=? WHERE CashierID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, nameField.getText());
            stmt.setString(2, genderField.getText());
            stmt.setString(3, phoneField.getText());
            stmt.setString(4, emailField.getText());
            stmt.setString(5, addressField.getText());
            stmt.setDouble(6, Double.parseDouble(salaryField.getText()));
            stmt.setString(7, shiftField.getText());
            stmt.setInt(8, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                JOptionPane.showMessageDialog(this,
                    "Cashier Updated Successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                viewCashiers();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCashier() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a cashier from table!",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this cashier?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {
            String query = "DELETE FROM Cashier WHERE CashierID=?";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setInt(1, id);
                int rows = stmt.executeUpdate();
                if(rows > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Cashier Deleted Successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    viewCashiers();
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearFields() {
        nameField.setText("");
        genderField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
        salaryField.setText("");
        shiftField.setText("");
    }
}
