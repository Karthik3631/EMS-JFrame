import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Demo extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Demo frame = new Demo();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Demo() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 350);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255)); 
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel label1 = new JLabel("EMPLOYEE MANAGEMENT SYSTEM", SwingConstants.CENTER);
        label1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        label1.setForeground(new Color(50, 50, 50)); 
        label1.setBounds(50, 20, 400, 40);
        contentPane.add(label1);

        Font buttonFont = new Font("Segoe UI", Font.PLAIN, 14);

        JButton b1 = new JButton("View All Employee");
        b1.setFont(buttonFont);
        b1.setBounds(60, 90, 160, 40);
        b1.addActionListener(e -> {
            new viewall().setVisible(true);
        });
        contentPane.add(b1);

        JButton b2 = new JButton("View Employee");
        b2.setFont(buttonFont);
        b2.setBounds(270, 90, 160, 40);
        b2.addActionListener(e -> {
            new View().setVisible(true);
        });
        contentPane.add(b2);

        JButton b3 = new JButton("Register Employee");
        b3.setFont(buttonFont);
        b3.setBounds(60, 170, 160, 40);
        b3.addActionListener(e -> {
            new Registeremployee().setVisible(true);
        });
        contentPane.add(b3);

        JButton b4 = new JButton("Delete Employee");
        b4.setFont(buttonFont);
        b4.setBounds(270, 170, 160, 40);
        b4.addActionListener(e -> {
            new DeleteEmployee().setVisible(true);
        });
        contentPane.add(b4);
        
        JButton b5 = new JButton("Update Employee");
        b5.setFont(buttonFont);
        b5.setBounds(165, 250, 160, 40);
        b5.addActionListener(e -> {
        	new Update().setVisible(true);
        });
        contentPane.add(b5);
    }
}