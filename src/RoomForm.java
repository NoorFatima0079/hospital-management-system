import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class RoomForm extends JFrame {

    private final JTextField roomNumberField;
    private final JTextField roomTypeField;
    private final JTextField capacityField;
    private final JTextField availableBedsField;
    private final JTextField chargesField;
    private final JTextField floorField;
    private final JTextField descriptionField;
    private final JTextField searchField;
    private final JTable table;
    private final DefaultTableModel tableModel;

    public RoomForm() {
        setTitle("Room Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(10, 35, 66));

        JLabel title = new JLabel("** ROOM MANAGEMENT **");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        formPanel.setBackground(new Color(10, 35, 66));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        roomNumberField = createField(formPanel, "Room Number:");
        roomTypeField = createField(formPanel, "Room Type:");
        capacityField = createField(formPanel, "Capacity:");
        availableBedsField = createField(formPanel, "Available Beds:");
        chargesField = createField(formPanel, "Charges Per Day:");
        floorField = createField(formPanel, "Floor Number:");
        descriptionField = createField(formPanel, "Description:");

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

        String[] columns = {"ID", "Room No", "Type", "Capacity", "Available Beds", "Charges/Day", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(204, 102, 0));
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

        addBtn.addActionListener(e -> addRoom());
        viewBtn.addActionListener(e -> viewRooms());
        deleteBtn.addActionListener(e -> deleteRoom());
        searchBtn.addActionListener(e -> searchRoom());
        clearBtn.addActionListener(e -> clearFields());
        updateBtn.addActionListener(e -> updateRoom());

        viewRooms();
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

    private void addRoom() {
        String query = "INSERT INTO Room "
                + "(RoomNumber, RoomType, Capacity, AvailableBeds, RoomStatus, RoomChargesPerDay, FloorNumber, Description) "
                + "VALUES (?, ?, ?, ?, 'Available', ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, roomNumberField.getText());
            stmt.setString(2, roomTypeField.getText());
            stmt.setInt(3, Integer.parseInt(capacityField.getText()));
            stmt.setInt(4, Integer.parseInt(availableBedsField.getText()));
            stmt.setDouble(5, Double.parseDouble(chargesField.getText()));
            stmt.setInt(6, Integer.parseInt(floorField.getText()));
            stmt.setString(7, descriptionField.getText());

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                JOptionPane.showMessageDialog(this,
                    "Room Added Successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                viewRooms();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewRooms() {
        tableModel.setRowCount(0);
        String query = "SELECT * FROM Room";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while(rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("RoomID"),
                    rs.getString("RoomNumber"),
                    rs.getString("RoomType"),
                    rs.getInt("Capacity"),
                    rs.getInt("AvailableBeds"),
                    rs.getDouble("RoomChargesPerDay"),
                    rs.getString("RoomStatus")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchRoom() {
        tableModel.setRowCount(0);
        String query = "SELECT * FROM Room WHERE RoomType LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + searchField.getText() + "%");
            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("RoomID"),
                    rs.getString("RoomNumber"),
                    rs.getString("RoomType"),
                    rs.getInt("Capacity"),
                    rs.getInt("AvailableBeds"),
                    rs.getDouble("RoomChargesPerDay"),
                    rs.getString("RoomStatus")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateRoom() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a room from table!",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String query = "UPDATE Room SET RoomNumber=?, RoomType=?, Capacity=?, "
                + "AvailableBeds=?, RoomChargesPerDay=?, FloorNumber=?, Description=? "
                + "WHERE RoomID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, roomNumberField.getText());
            stmt.setString(2, roomTypeField.getText());
            stmt.setInt(3, Integer.parseInt(capacityField.getText()));
            stmt.setInt(4, Integer.parseInt(availableBedsField.getText()));
            stmt.setDouble(5, Double.parseDouble(chargesField.getText()));
            stmt.setInt(6, Integer.parseInt(floorField.getText()));
            stmt.setString(7, descriptionField.getText());
            stmt.setInt(8, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                JOptionPane.showMessageDialog(this,
                    "Room Updated Successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                viewRooms();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteRoom() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a room from table!",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this room?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {
            String query = "DELETE FROM Room WHERE RoomID=?";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setInt(1, id);
                int rows = stmt.executeUpdate();
                if(rows > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Room Deleted Successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    viewRooms();
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearFields() {
        roomNumberField.setText("");
        roomTypeField.setText("");
        capacityField.setText("");
        availableBedsField.setText("");
        chargesField.setText("");
        floorField.setText("");
        descriptionField.setText("");
    }
}
