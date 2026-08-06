import java.awt.*;
import javax.swing.*;

public class MainWindow extends JFrame {

    public MainWindow() {

        // Window Settings
        setTitle("Hospital Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(10, 35, 66));
        mainPanel.setLayout(new BorderLayout());

        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(10, 35, 66));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel titleLabel = new JLabel("HOSPITAL MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitleLabel = new JLabel("-- DS-102 Database Project --");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(135, 206, 235));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        titlePanel.setLayout(new GridLayout(2, 1));
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(10, 35, 66));
        buttonPanel.setLayout(new GridLayout(3, 2, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Buttons
        JButton patientBtn = createButton("[ 1 ] Patient Management", new Color(0, 102, 204));
        JButton doctorBtn = createButton("[ 2 ] Doctor Management", new Color(0, 153, 76));
        JButton staffBtn = createButton("[ 3 ] Staff Management", new Color(153, 0, 76));
        JButton roomBtn = createButton("[ 4 ] Room Management", new Color(204, 102, 0));
        JButton cashierBtn = createButton("[ 5 ] Cashier Management", new Color(0, 153, 153));
        JButton billingBtn = createButton("[ 6 ] Billing Management", new Color(102, 0, 204));

        // Add Buttons to Panel
        buttonPanel.add(patientBtn);
        buttonPanel.add(doctorBtn);
        buttonPanel.add(staffBtn);
        buttonPanel.add(roomBtn);
        buttonPanel.add(cashierBtn);
        buttonPanel.add(billingBtn);

        // Exit Button Panel
        JPanel exitPanel = new JPanel();
        exitPanel.setBackground(new Color(10, 35, 66));
        exitPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 20, 50));

        JButton exitBtn = createButton("[ 7 ] EXIT", new Color(204, 0, 0));
        exitBtn.setPreferredSize(new Dimension(200, 45));
        exitPanel.add(exitBtn);

        // Add to Main Panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(exitPanel, BorderLayout.SOUTH);

        // Add Actions to Buttons
        patientBtn.addActionListener(e -> new PatientForm().setVisible(true));
        doctorBtn.addActionListener(e -> new DoctorForm().setVisible(true));
        staffBtn.addActionListener(e -> new StaffForm().setVisible(true));
        roomBtn.addActionListener(e -> new RoomForm().setVisible(true));
        cashierBtn.addActionListener(e -> new CashierForm().setVisible(true));
        billingBtn.addActionListener(e -> new BillingForm().setVisible(true));
        exitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?",
                "Exit", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        add(mainPanel);
    }

    // Create Button Method
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 45));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainWindow().setVisible(true);
        });
    }
}
