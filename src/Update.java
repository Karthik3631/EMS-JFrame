import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Update extends JFrame {

    private JPanel contentPane;
    private JTextField tIdInput, tId, tName, tSalary, tDept, tRole;
    private JButton submitBtn, updateBtn;
    private JLabel lId, lName, lSalary, lDept, lRole;
    private JLabel labelIdDisplay, labelName, labelSalary, labelDept, labelRole;

    public Update() {
        setTitle("Update Employee Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 500);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(213, 213, 213));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel heading = new JLabel("UPDATE EMPLOYEE DETAILS", SwingConstants.CENTER);
        heading.setFont(new Font("Monospaced", Font.BOLD, 18));
        heading.setForeground(new Color(0, 0, 0));
        heading.setBounds(90, 10, 320, 30);
        contentPane.add(heading);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setFont(new Font("Monospaced", Font.PLAIN, 16));
        idLabel.setForeground(new Color(0, 0, 0));
        idLabel.setBounds(60, 60, 120, 25);
        contentPane.add(idLabel);

        tIdInput = new JTextField();
        tIdInput.setBounds(180, 60, 100, 25);
        contentPane.add(tIdInput);

        submitBtn = new JButton("SUBMIT");
        submitBtn.setForeground(new Color(255, 146, 0));
        submitBtn.setBounds(300, 60, 100, 25);
        contentPane.add(submitBtn);

        // Hidden components until ID is submitted
        lId = new JLabel("ID:");
        lId.setFont(new Font("Monospaced", Font.PLAIN, 14));
        lId.setForeground(new Color(0, 0, 0));
        lId.setBounds(60, 110, 150, 25);
        contentPane.add(lId);

        tId = new JTextField();
        tId.setBounds(180, 110, 100, 25);
        tId.setEditable(false);
        contentPane.add(tId);

        lName = new JLabel("NAME:");
        lName.setFont(new Font("Monospaced", Font.PLAIN, 14));
        lName.setForeground(new Color(0, 0, 0));
        lName.setBounds(60, 150, 100, 25);
        contentPane.add(lName);

        tName = new JTextField();
        tName.setBounds(180, 150, 200, 25);
        contentPane.add(tName);

        lSalary = new JLabel("SALARY:");
        lSalary.setFont(new Font("Monospaced", Font.PLAIN, 14));
        lSalary.setForeground(new Color(0, 0, 0));
        lSalary.setBounds(60, 190, 100, 25);
        contentPane.add(lSalary);

        tSalary = new JTextField();
        tSalary.setBounds(180, 190, 200, 25);
        contentPane.add(tSalary);

        lDept = new JLabel("DEPARTMENT:");
        lDept.setFont(new Font("Monospaced", Font.PLAIN, 14));
        lDept.setForeground(new Color(0, 0, 0));
        lDept.setBounds(60, 230, 100, 25);
        contentPane.add(lDept);

        tDept = new JTextField();
        tDept.setBounds(180, 230, 200, 25);
        contentPane.add(tDept);

        lRole = new JLabel("ROLE:");
        lRole.setFont(new Font("Monospaced", Font.PLAIN, 14));
        lRole.setForeground(new Color(0, 0, 0));
        lRole.setBounds(60, 270, 100, 25);
        contentPane.add(lRole);

        tRole = new JTextField();
        tRole.setBounds(180, 270, 200, 25);
        contentPane.add(tRole);

        updateBtn = new JButton("UPDATE");
        updateBtn.setForeground(new Color(0, 249, 0));
        updateBtn.setBounds(300, 330, 120, 35);
        contentPane.add(updateBtn);

        JButton backBtn = new JButton("BACK");
        backBtn.setForeground(new Color(255, 38, 0));
        backBtn.setBounds(60, 330, 120, 35);
        contentPane.add(backBtn);

        // Hide fields initially
        toggleDetailsVisibility(false);

        // BACK action
        backBtn.addActionListener(e -> {
            dispose();
            new Demo().setVisible(true);
        });

        // SUBMIT action
        submitBtn.addActionListener(e -> {
            String idText = tIdInput.getText().trim();
            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Employee ID");
                return;
            }

            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "kbhk3631");
                PreparedStatement pst = con.prepareStatement("SELECT * FROM Details WHERE id = ?");
                pst.setInt(1, Integer.parseInt(idText));
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    tId.setText(String.valueOf(rs.getInt("id")));
                    tName.setText(rs.getString("name"));
                    tSalary.setText(String.valueOf(rs.getDouble("salary")));
                    tDept.setText(rs.getString("department"));
                    tRole.setText(rs.getString("role"));
                    toggleDetailsVisibility(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Employee not found.");
                }

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // UPDATE action
        updateBtn.addActionListener(e -> {
            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "kbhk3631");
                String query = "UPDATE Details SET name = ?, salary = ?, department = ?, role = ? WHERE id = ?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, tName.getText());
                pst.setDouble(2, Double.parseDouble(tSalary.getText()));
                pst.setString(3, tDept.getText());
                pst.setString(4, tRole.getText());
                pst.setInt(5, Integer.parseInt(tId.getText()));

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "✅ Update successful!");
                } else {
                    JOptionPane.showMessageDialog(this, "Update failed.");
                }

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    private void toggleDetailsVisibility(boolean visible) {
        lId.setVisible(visible);
        tId.setVisible(visible);
        lName.setVisible(visible);
        tName.setVisible(visible);
        lSalary.setVisible(visible);
        tSalary.setVisible(visible);
        lDept.setVisible(visible);
        tDept.setVisible(visible);
        lRole.setVisible(visible);
        tRole.setVisible(visible);
        updateBtn.setVisible(visible);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new Update().setVisible(true));
    }
}