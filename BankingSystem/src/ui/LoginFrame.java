package ui;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import service.LoginService;

public class LoginFrame extends JFrame {

    private JTextField txtAccountNo;
    private JPasswordField txtPin;

    public LoginFrame() {

        setTitle("Bank Management System");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblTitle =
                new JLabel("BANK LOGIN");

        lblTitle.setHorizontalAlignment(
                SwingConstants.CENTER);

        panel.add(new JLabel(""));
        panel.add(lblTitle);

        panel.add(new JLabel("Account Number"));

        txtAccountNo = new JTextField();
        panel.add(txtAccountNo);

        panel.add(new JLabel("PIN"));

        txtPin = new JPasswordField();
        panel.add(txtPin);

        JButton btnLogin =
                new JButton("User Login");

        JButton btnAdmin =
                new JButton("Admin Login");

        panel.add(btnLogin);
        panel.add(btnAdmin);

        JButton btnExit =
                new JButton("Exit");

        panel.add(new JLabel(""));
        panel.add(btnExit);

        add(panel);

        btnLogin.addActionListener(e -> userLogin());

        btnAdmin.addActionListener(e -> adminLogin());

        btnExit.addActionListener(
                e -> System.exit(0));

        setVisible(true);
    }

    private void userLogin() {

        try {

            long accountNo =
                    Long.parseLong(
                            txtAccountNo.getText());

            int pin =
                    Integer.parseInt(
                            String.valueOf(
                                    txtPin.getPassword()));

            LoginService service =
                    new LoginService();

            if (service.userLogin(
                    accountNo,
                    pin)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful");

                new UserDashboard(accountNo);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Account Number or PIN");
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Enter Valid Data");
        }
    }

    private void adminLogin() {

        String id =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Admin ID");

        String password =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Password");

        LoginService service =
                new LoginService();

        if (service.adminLogin(
                id,
                password)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Admin Login Successful");

            new AdminDashboard();

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Admin Credentials");
        }
    }
}
