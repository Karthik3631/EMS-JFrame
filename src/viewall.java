import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

public class viewall extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;
    private DefaultTableModel model;
    private String[] columnNames = {"S.No", "ID", "Name", "Salary", "Department", "Role"};

    public viewall() {
        setTitle("All Employees");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 700, 450);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel title = new JLabel("LIST OF ALL EMPLOYEES");
        title.setFont(new Font("Monospaced", Font.BOLD, 20));
        title.setBounds(190, 10, 350, 30);
        contentPane.add(title);

        model = new DefaultTableModel(columnNames, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 128, 0));
        table.getTableHeader().setForeground(Color.WHITE);
 
        TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground((row % 2 == 0) ? new Color(173, 216, 230) : new Color(255, 182, 193));
                } else {
                    c.setBackground(Color.YELLOW);
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 60, 620, 260);
        contentPane.add(scrollPane);

        JButton backButton = new JButton("BACK");
        backButton.setForeground(new Color(255, 38, 0));
        backButton.setBounds(150, 340, 100, 30);
        backButton.addActionListener(e -> dispose());
        contentPane.add(backButton);

        JButton refreshButton = new JButton("REFRESH");
        refreshButton.setForeground(new Color(147, 32, 146));
        refreshButton.setBounds(370, 340, 100, 30);
        refreshButton.addActionListener(e -> loadEmployeeData());
        contentPane.add(refreshButton);

        loadEmployeeData(); 
    }

    private void loadEmployeeData() {
        model.setRowCount(0); 
        String url = "jdbc:mysql://localhost:3306/employee";
        String user = "root";
        String password = "kbhk3631";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Details")) {

            int serial = 1; 
            while (rs.next()) {
                Object[] row = {
                        serial++,
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getString("department"),
                        rs.getString("role")
                };
                model.addRow(row);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Failed to load data:\n" + e.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new viewall().setVisible(true);
        });
    }
}
