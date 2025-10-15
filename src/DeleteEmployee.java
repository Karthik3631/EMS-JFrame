import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

public class DeleteEmployee extends JFrame {

    private JPanel contentPane;
    private JTextField t1;
    private JTable table;
    private DefaultTableModel model;

    public DeleteEmployee() {
        setTitle("Deboard Employee");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 600, 420);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setForeground(new Color(0, 0, 0));
        contentPane.setBackground(new Color(204, 204, 204));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel heading = new JLabel("EMPLOYEE EXIT", SwingConstants.CENTER);
        heading.setFont(new Font("Monospaced", Font.BOLD, 20));
        heading.setForeground(new Color(0, 0, 0));
        heading.setBounds(180, 10, 240, 30);
        contentPane.add(heading);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setFont(new Font("Monospaced", Font.PLAIN, 16));
        idLabel.setForeground(new Color(0, 0, 0));
        idLabel.setBounds(60, 60, 120, 30);
        contentPane.add(idLabel);

        t1 = new JTextField();
        t1.setFont(new Font("Monospaced", Font.BOLD, 16));
        t1.setBounds(180, 60, 150, 30);
        contentPane.add(t1);

        JButton submitBtn = new JButton("SUBMIT");
        submitBtn.setFont(new Font("Monospaced", Font.BOLD, 14));
        submitBtn.setBackground(new Color(40, 40, 40));
        submitBtn.setForeground(new Color(255, 146, 0));
        submitBtn.setBounds(350, 60, 100, 30);
        contentPane.add(submitBtn);

        String[] columnNames = {"id", "name", "Salary", "Department", "Position"};
        model = new DefaultTableModel(null, columnNames);
        table = new JTable(model);

        table.setFont(new Font("Monospaced", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.setEnabled(false); // Disable editing
        table.getTableHeader().setFont(new Font("Monospaced", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 128, 0));
        table.getTableHeader().setForeground(Color.WHITE);

        // Alternate row coloring
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setForeground(Color.WHITE);
                c.setFont(new Font("Monospaced", Font.PLAIN, 14));
                if (row % 2 == 0) {
                    c.setBackground(new Color(128, 0, 0)); // Red shade
                } else {
                    c.setBackground(new Color(150, 50, 50)); // Slightly different red
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(40, 110, 500, 150);
        contentPane.add(scrollPane);

        JButton backBtn = new JButton("BACK");
        backBtn.setFont(new Font("Monospaced", Font.BOLD, 14));
        backBtn.setBackground(new Color(20, 20, 20));
        backBtn.setForeground(new Color(255, 38, 0));
        backBtn.setBounds(60, 300, 160, 40);
        contentPane.add(backBtn);

        JButton confirmBtn = new JButton("CONFIRM DEBOARD");
        confirmBtn.setFont(new Font("Monospaced", Font.BOLD, 14));
        confirmBtn.setBackground(new Color(180, 0, 0));
        confirmBtn.setForeground(new Color(255, 38, 0));
        confirmBtn.setBounds(360, 300, 180, 40);
        contentPane.add(confirmBtn);

        // SUBMIT action
        submitBtn.addActionListener(e -> {
            String id = t1.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an Employee ID.");
                return;
            }
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "kbhk3631");
                PreparedStatement pst = con.prepareStatement("SELECT * FROM Details WHERE id = ?");
                pst.setString(1, id);
                ResultSet rs = pst.executeQuery();
                model.setRowCount(0); // Clear previous data

                if (rs.next()) {
                    model.addRow(new Object[] {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getString("department"),
                        rs.getString("role")
                    });
                } else {
                    JOptionPane.showMessageDialog(this, "Employee not found.");
                }
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // CONFIRM DEBOARD action
        confirmBtn.addActionListener(e -> {
            String id = t1.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an Employee ID.");
                return;
            }

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "kbhk3631");

                // Delete employee
                PreparedStatement pst = con.prepareStatement("DELETE FROM Details WHERE id = ?");
                pst.setString(1, id);
                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0) {
                    // Check if table is empty
                    Statement checkStmt = con.createStatement();
                    ResultSet rs = checkStmt.executeQuery("SELECT COUNT(*) AS total FROM Details");
                    rs.next();
                    int total = rs.getInt("total");

                    if (total == 0) {
                        Statement resetStmt = con.createStatement();
                        resetStmt.execute("ALTER TABLE Details AUTO_INCREMENT = 1");
                    }

                    JOptionPane.showMessageDialog(this, "🎉 DEBOARDING SUCCESSFUL 🎉");
                    model.setRowCount(0);
                    t1.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Employee not found.");
                }

                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // BACK action
        backBtn.addActionListener(e -> {
            dispose();
            new Demo().setVisible(true);
        });
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new DeleteEmployee().setVisible(true);
        });
    }
}