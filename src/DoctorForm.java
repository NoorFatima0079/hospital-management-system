import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class DoctorForm extends JFrame {

    private final JTextField nameField;
    private final JTextField genderField;
    private final JTextField specializationField;
    private final JTextField phoneField;
    private final JTextField emailField;
    private final JTextField addressField;
    private final JTextField salaryField;
    private final JTextField qualificationField;
    private final JTextField experienceField;
    private final JTextField searchField;
    private final JTable table;
    private final DefaultTableModel tableModel;

    public DoctorForm() {
        setTitle("Doctor Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(10, 35, 66));

        JLabel title = new JLabel("** DOCTOR MANAGEMENT **");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        formPanel.setBackground(new Color(10, 35, 66));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        nameField = createField(formPanel, "Doctor Name:");
        genderField = createField(formPanel, "Gender:");
        specializationField = createField(formPanel, "Specialization:");
        phoneField = createField(formPanel, "Phone:");
        emailField = createField(formPanel, "Email:");
        addressField = createField(formPanel, "Address:");
        salaryField = createField(formPanel, "Salary:");
        qualificationField = createField(formPanel, "Qualification:");
        experienceField = createField(formPanel, "Experience(years):");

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

        String[] columns = {"ID", "Name", "Gender", "Specialization", "Phone", "Qualification", "Experience"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(0, 153, 76));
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

        addBtn.addActionListener(e -> addDoctor());
        viewBtn.addActionListener(e -> viewDoctors());
        deleteBtn.addActionListener(e -> deleteDoctor());
        searchBtn.addActionListener(e -> searchDoctor());
        clearBtn.addActionListener(e -> clearFields());
        updateBtn.addActionListener(e -> updateDoctor());

        viewDoctors();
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

    private void addDoctor() {
        String query = "INSERT INTO Doctor "
                + "(AdminID, DoctorName, Gender, Specialization, PhoneNumber, Email, Address, Salary, Qualification, Experience) "
                + "VALUES (1, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, nameField.getText());
            stmt.setString(2, genderField.getText());
            stmt.setString(3, specializationField.getText());
            stmt.setString(4, phoneField.getText());
            stmt.setString(5, emailField.getText());
            stmt.setString(6, addressField.getText());
            stmt.setDouble(7, Double.parseDouble(salaryField.getText()));
            stmt.setString(8, qualificationField.getText());
            stmt.setInt(9, Integer.parseInt(experienceField.getText()));

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                JOptionPane.showMessageDialog(this,
                    "Doctor Added Successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                viewDoctors();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewDoctors() {
        tableModel.setRowCount(0);
        String query = "SELECT * FROM Doctor";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while(rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("DoctorID"),
                    rs.getString("DoctorName"),
                    rs.getString("Gender"),
                    rs.getString("Specialization"),
                    rs.getString("PhoneNumber"),
                    rs.getString("Qualification"),
                    rs.getInt("Experience")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchDoctor() {
        tableModel.setRowCount(0);
        String query = "SELECT * FROM Doctor WHERE DoctorName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + searchField.getText() + "%");
            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("DoctorID"),
                    rs.getString("DoctorName"),
                    rs.getString("Gender"),
                    rs.getString("Specialization"),
                    rs.getString("PhoneNumber"),
                    rs.getString("Qualification"),
                    rs.getInt("Experience")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateDoctor() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a doctor from table!",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String query = "UPDATE Doctor SET DoctorName=?, Gender=?, Specialization=?, "
                + "PhoneNumber=?, Email=?, Address=?, Salary=?, Qualification=?, Experience=? "
                + "WHERE DoctorID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, nameField.getText());
            stmt.setString(2, genderField.getText());
            stmt.setString(3, specializationField.getText());
            stmt.setString(4, phoneField.getText());
            stmt.setString(5, emailField.getText());
            stmt.setString(6, addressField.getText());
            stmt.setDouble(7, Double.parseDouble(salaryField.getText()));
            stmt.setString(8, qualificationField.getText());
            stmt.setInt(9, Integer.parseInt(experienceField.getText()));
            stmt.setInt(10, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                JOptionPane.showMessageDialog(this,
                    "Doctor Updated Successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                viewDoctors();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteDoctor() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a doctor from table!",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this doctor?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {
            String query = "DELETE FROM Doctor WHERE DoctorID=?";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setInt(1, id);
                int rows = stmt.executeUpdate();
                if(rows > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Doctor Deleted Successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    viewDoctors();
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
        specializationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
        salaryField.setText("");
        qualificationField.setText("");
        experienceField.setText("");
    }
}
