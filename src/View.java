import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

public class View extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField idField;
    private JTable table;
    private DefaultTableModel model;

    public View() {
        setTitle("View Employee");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 600, 450); // Increased height for Back button
        setLocationRelativeTo(null);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel title = new JLabel("EMPLOYEE DETAILS", SwingConstants.CENTER);
        title.setFont(new Font("Monospaced", Font.BOLD, 18));
        title.setBounds(180, 10, 240, 30);
        contentPane.add(title);

        JLabel idLabel = new JLabel("EMPLOYEE ID:");
        idLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        idLabel.setBounds(80, 60, 120, 25);
        contentPane.add(idLabel);

        idField = new JTextField();
        idField.setFont(new Font("Monospaced", Font.BOLD, 14));
        idField.setBounds(210, 60, 160, 25);
        contentPane.add(idField);

        JButton searchButton = new JButton("SEARCH");
        searchButton.setForeground(new Color(255, 146, 0));
        searchButton.setFont(new Font("Monospaced", Font.BOLD, 12));
        searchButton.setBounds(390, 60, 100, 25);
        contentPane.add(searchButton);

        String[] columnNames = {"ID", "NAME", "SALARY", "DEPARTMENT", "ROLE"};
        model = new DefaultTableModel(null, columnNames) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Monospaced", Font.PLAIN, 14));
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
        table.getTableHeader().setFont(new Font("Monospaced", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 128, 0));
        table.getTableHeader().setForeground(Color.WHITE);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(new Color(205, 92, 92));
                c.setForeground(Color.WHITE);
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(40, 110, 500, 230);
        contentPane.add(scrollPane);

        // Back Button
        JButton backButton = new JButton("BACK");
        backButton.setFont(new Font("Monospaced", Font.BOLD, 13));
        backButton.setBackground(new Color(30, 60, 120));
        backButton.setForeground(new Color(255, 38, 0));
        backButton.setBounds(240, 360, 100, 35);
        backButton.addActionListener(e -> dispose());
        contentPane.add(backButton);

        // Action
        searchButton.addActionListener(e -> {
            String idText = idField.getText().trim();
            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Employee ID", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int id = Integer.parseInt(idText);
                fetchEmployeeById(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void fetchEmployeeById(int id) {
        model.setRowCount(0);

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "kbhk3631");
            String query = "SELECT * FROM Details WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("salary"),
                        rs.getString("department"),
                        rs.getString("role")
                };
                model.addRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "No employee found for ID: " + id,
                        "Not Found", JOptionPane.INFORMATION_MESSAGE);
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
