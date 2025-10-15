import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.sql.*;

public class Registeremployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField t1, t2, t3, t4;

    public Registeremployee() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel l1 = new JLabel("New Employee Onboarding", SwingConstants.CENTER);
        l1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        l1.setBounds(90, 10, 320, 30);
        contentPane.add(l1);

        JLabel l2 = new JLabel("NAME:");
        l2.setBounds(50, 70, 80, 25);
        contentPane.add(l2);

        t1 = new JTextField();
        t1.setBounds(150, 70, 250, 25);
        contentPane.add(t1);

        JLabel l3 = new JLabel("SALARY:");
        l3.setBounds(50, 110, 80, 25);
        contentPane.add(l3);

        t2 = new JTextField();
        t2.setBounds(150, 110, 250, 25);
        contentPane.add(t2);

        JLabel l4 = new JLabel("DEPARTMENT:");
        l4.setBounds(50, 150, 100, 25);
        contentPane.add(l4);

        t3 = new JTextField();
        t3.setBounds(150, 150, 250, 25);
        contentPane.add(t3);

        JLabel l5 = new JLabel("ROLE:");
        l5.setBounds(50, 190, 80, 25);
        contentPane.add(l5);

        t4 = new JTextField();
        t4.setBounds(150, 190, 250, 25);
        contentPane.add(t4);

        JButton b1 = new JButton("BACK");
        b1.setFont(new Font("Lucida Grande", Font.BOLD, 15));
        b1.setForeground(new Color(216, 16, 0));
        b1.setBounds(65, 286, 120, 40);
        contentPane.add(b1);

        JButton b2 = new JButton("ONBOARD");
        b2.setFont(new Font("Lucida Grande", Font.BOLD, 15));
        b2.setForeground(new Color(89, 189, 58));
        b2.setBounds(326, 286, 120, 40);
        contentPane.add(b2);

        // BACK Action
        b1.addActionListener(e -> {
            dispose();
            new Demo().setVisible(true);
        });

        // ONBOARD Action
        b2.addActionListener(e -> {
            String name = t1.getText().trim();
            String salaryStr = t2.getText().trim();
            String dept = t3.getText().trim();
            String role = t4.getText().trim();

            if (name.isEmpty() || salaryStr.isEmpty() || dept.isEmpty() || role.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Missing Data", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                double salary = Double.parseDouble(salaryStr);

                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "kbhk3631");

                // Find smallest unused ID
                int newId = 1;
                PreparedStatement ps = con.prepareStatement("SELECT id FROM Details ORDER BY id ASC");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    if (rs.getInt("id") == newId) {
                        newId++;
                    } else {
                        break;
                    }
                }

                // Insert employee with chosen ID
                String query = "INSERT INTO Details (id, name, salary, department, role) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, newId);
                pst.setString(2, name);
                pst.setDouble(3, salary);
                pst.setString(4, dept);
                pst.setString(5, role);

                int result = pst.executeUpdate();
                con.close();

                if (result > 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "🎉 Congratulations! Employee onboarded successfully with ID: " + newId,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    // Clear fields
                    t1.setText("");
                    t2.setText("");
                    t3.setText("");
                    t4.setText("");
                }

            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Salary must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Registeremployee frame = new Registeremployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}