package ui;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import service.AccountService;

public class UserDashboard extends JFrame {

    private long accountNo;

    public UserDashboard(long accountNo) {

        this.accountNo = accountNo;

        setTitle("User Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(6, 1, 10, 10));

        JButton btnBalance =
                new JButton("Check Balance");

        JButton btnDeposit =
                new JButton("Deposit");

        JButton btnWithdraw =
                new JButton("Withdraw");

        JButton btnTransfer =
                new JButton("Transfer");

        JButton btnLogout =
                new JButton("Logout");

        panel.add(btnBalance);
        panel.add(btnDeposit);
        panel.add(btnWithdraw);
        panel.add(btnTransfer);
        panel.add(btnLogout);

        add(panel);

        btnBalance.addActionListener(
                e -> checkBalance());

        btnDeposit.addActionListener(
                e -> deposit());

        btnWithdraw.addActionListener(
                e -> withdraw());

        btnTransfer.addActionListener(
                e -> transfer());

        btnLogout.addActionListener(e -> {

            new LoginFrame();

            dispose();
        });

        setVisible(true);
    }

    private void checkBalance() {

        AccountService service =
                new AccountService();

        double balance =
                service.getBalance(accountNo);

        JOptionPane.showMessageDialog(
                this,
                "Current Balance : ₹" + balance);
    }

    private void deposit() {

        try {

            String input =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Amount");

            double amount =
                    Double.parseDouble(input);

            AccountService service =
                    new AccountService();

            if (service.deposit(
                    accountNo,
                    amount)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Deposit Successful");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Deposit Failed");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Amount");
        }
    }

    private void withdraw() {

        try {

            String input =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Amount");

            double amount =
                    Double.parseDouble(input);

            AccountService service =
                    new AccountService();

            if (service.withdraw(
                    accountNo,
                    amount)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Withdrawal Successful");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Insufficient Balance");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Amount");
        }
    }

    private void transfer() {

        try {

            String receiver =
                    JOptionPane.showInputDialog(
                            this,
                            "Receiver Account No");

            String amountText =
                    JOptionPane.showInputDialog(
                            this,
                            "Transfer Amount");

            long toAccount =
                    Long.parseLong(receiver);

            double amount =
                    Double.parseDouble(amountText);

            AccountService service =
                    new AccountService();

            if (service.transfer(
                    accountNo,
                    toAccount,
                    amount)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Transfer Successful");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Transfer Failed");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input");
        }
    }
}
