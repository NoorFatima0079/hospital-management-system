import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class BillingForm extends JFrame {

    private final JTextField patientIdField;
    private final JTextField cashierIdField;
    private final JTextField roomChargesField;
    private final JTextField medicineChargesField;
    private final JTextField doctorChargesField;
    private final JTextField testChargesField;
    private final JTextField otherChargesField;
    private final JTextField paidAmountField;
    private final JTextField paymentMethodField;
    private final JTextField searchField;
    private final JTable table;
    private final DefaultTableModel tableModel;
    private final JLabel totalAmountLabel;
    private final JComboBox<String> billTypeCombo;

    public BillingForm() {
        setTitle("Billing Management");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(10, 35, 66));

        JLabel title = new JLabel("** BILLING MANAGEMENT **");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        formPanel.setBackground(new Color(10, 35, 66));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Bill Type
        JLabel typeLabel = new JLabel("Bill Type:");
        typeLabel.setForeground(Color.WHITE);
        typeLabel.setFont(new Font("Arial", Font.BOLD, 13));
        billTypeCombo = new JComboBox<>(new String[]{"InPatient Bill", "OutPatient Bill"});
        billTypeCombo.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(typeLabel);
        formPanel.add(billTypeCombo);

        patientIdField = createField(formPanel, "Patient ID:");
        cashierIdField = createField(formPanel, "Cashier ID:");
        roomChargesField = createField(formPanel, "Room Charges:");
        medicineChargesField = createField(formPanel, "Medicine Charges:");
        doctorChargesField = createField(formPanel, "Doctor Charges:");
        testChargesField = createField(formPanel, "Test Charges:");
        otherChargesField = createField(formPanel, "Other Charges:");
        paidAmountField = createField(formPanel, "Paid Amount:");
        paymentMethodField = createField(formPanel, "Payment Method:");

        // Total Amount Label
        JLabel totalLabel = new JLabel("Total Amount:");
        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 13));
        totalAmountLabel = new JLabel("0.0");
        totalAmountLabel.setForeground(new Color(0, 255, 0));
        totalAmountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(totalLabel);
        formPanel.add(totalAmountLabel);

        // Calculate Total Button
        JButton calcBtn = createButton("[ = ] CALCULATE", new Color(0, 153, 76));

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(10, 35, 66));

        JButton addBtn = createButton("[ + ] ADD BILL", new Color(0, 102, 204));
        JButton viewInBtn = createButton("[ * ] VIEW INPATIENT", new Color(102, 0, 204));
        JButton viewOutBtn = createButton("[ * ] VIEW OUTPATIENT", new Color(153, 0, 76));
        JButton deleteBtn = createButton("[ X ] DELETE", new Color(204, 0, 0));
        JButton clearBtn = createButton("[ 0 ] CLEAR", new Color(100, 100, 100));

        btnPanel.add(calcBtn);
        btnPanel.add(addBtn);
        btnPanel.add(viewInBtn);
        btnPanel.add(viewOutBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(clearBtn);

        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.setBackground(new Color(10, 35, 66));

        JLabel searchLabel = new JLabel("Search by Patient ID:");
        searchLabel.setForeground(Color.WHITE);
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));

        searchField = new JTextField(10);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton searchBtn = createButton("[ ? ] SEARCH", new Color(0, 153, 153));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        String[] columns = {"BillID", "PatientID", "Total", "Paid", "Remaining", "Status", "Method"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(102, 0, 204));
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

        addBtn.addActionListener(e -> addBill());
        viewInBtn.addActionListener(e -> viewInPatientBills());
        viewOutBtn.addActionListener(e -> viewOutPatientBills());
        deleteBtn.addActionListener(e -> deleteBill());
        searchBtn.addActionListener(e -> searchBill());
        clearBtn.addActionListener(e -> clearFields());

        viewInPatientBills();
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

    private void calculateTotal() {
        try {
            double room = Double.parseDouble(roomChargesField.getText().isEmpty() ? "0" : roomChargesField.getText());
            double medicine = Double.parseDouble(medicineChargesField.getText().isEmpty() ? "0" : medicineChargesField.getText());
            double doctor = Double.parseDouble(doctorChargesField.getText().isEmpty() ? "0" : doctorChargesField.getText());
            double test = Double.parseDouble(testChargesField.getText().isEmpty() ? "0" : testChargesField.getText());
            double other = Double.parseDouble(otherChargesField.getText().isEmpty() ? "0" : otherChargesField.getText());
            double total = room + medicine + doctor + test + other;
            totalAmountLabel.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid numbers!",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addBill() {
        try {
            int patientId = Integer.parseInt(patientIdField.getText());
            int cashierId = Integer.parseInt(cashierIdField.getText());
            double roomCharges = Double.parseDouble(roomChargesField.getText().isEmpty() ? "0" : roomChargesField.getText());
            double medicineCharges = Double.parseDouble(medicineChargesField.getText().isEmpty() ? "0" : medicineChargesField.getText());
            double doctorCharges = Double.parseDouble(doctorChargesField.getText().isEmpty() ? "0" : doctorChargesField.getText());
            double testCharges = Double.parseDouble(testChargesField.getText().isEmpty() ? "0" : testChargesField.getText());
            double otherCharges = Double.parseDouble(otherChargesField.getText().isEmpty() ? "0" : otherChargesField.getText());
            double paidAmount = Double.parseDouble(paidAmountField.getText().isEmpty() ? "0" : paidAmountField.getText());
            double totalAmount = roomCharges + medicineCharges + doctorCharges + testCharges + otherCharges;
            double remainingAmount = totalAmount - paidAmount;
            String paymentStatus = remainingAmount <= 0 ? "Paid" : "Unpaid";
            String paymentMethod = paymentMethodField.getText();

            String query;
            if(billTypeCombo.getSelectedIndex() == 0) {
                query = "INSERT INTO InPatientBilling "
                        + "(InPatientID, CashierID, RoomCharges, MedicineCharges, DoctorCharges, "
                        + "TestCharges, OtherCharges, TotalAmount, PaidAmount, RemainingAmount, "
                        + "PaymentStatus, PaymentMethod) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            } else {
                query = "INSERT INTO OutPatientBilling "
                        + "(OutPatientID, CashierID, ConsultationCharges, MedicineCharges, DoctorCharges, "
                        + "TestCharges, OtherCharges, TotalAmount, PaidAmount, RemainingAmount, "
                        + "PaymentStatus, PaymentMethod) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            }

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setInt(1, patientId);
                stmt.setInt(2, cashierId);
                stmt.setDouble(3, roomCharges);
                stmt.setDouble(4, medicineCharges);
                stmt.setDouble(5, doctorCharges);
                stmt.setDouble(6, testCharges);
                stmt.setDouble(7, otherCharges);
                stmt.setDouble(8, totalAmount);
                stmt.setDouble(9, paidAmount);
                stmt.setDouble(10, remainingAmount);
                stmt.setString(11, paymentStatus);
                stmt.setString(12, paymentMethod);

                int rows = stmt.executeUpdate();
                if(rows > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Bill Added Successfully!");
                    clearFields();
                    viewInPatientBills();
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Please fill all required fields correctly!",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewInPatientBills() {}
    private void viewOutPatientBills() {}
    private void searchBill() {}
    private void deleteBill() {}
    private void clearFields() {}
}
