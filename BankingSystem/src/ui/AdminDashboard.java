package ui;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import service.AccountService;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(4, 1, 10, 10));

        JButton btnCreate =
                new JButton("Create Account");

        JButton btnDelete =
                new JButton("Delete Account");

        JButton btnLogout =
                new JButton("Logout");

        panel.add(btnCreate);
        panel.add(btnDelete);
        panel.add(btnLogout);

        add(panel);

        btnCreate.addActionListener(e -> {

            new CreateAccountFrame();
        });

        btnDelete.addActionListener(e -> {

            String accountNoText =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Account Number");

            try {

                long accountNo =
                        Long.parseLong(
                                accountNoText);

                AccountService service =
                        new AccountService();

                if(service.deleteAccount(
                        accountNo)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Account Deleted Successfully");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Account Not Found");
                }

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Account Number");
            }
        });

        btnLogout.addActionListener(e -> {

            new LoginFrame();

            dispose();
        });

        setVisible(true);
    }
}
