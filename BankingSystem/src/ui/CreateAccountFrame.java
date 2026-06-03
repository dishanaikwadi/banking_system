package ui;



import model.Account;
import service.AccountService;

import javax.swing.*;
import java.awt.*;

public class CreateAccountFrame extends JFrame {

    private JTextField txtAccountNo;
    private JTextField txtName;
    private JTextField txtPin;
    private JTextField txtBalance;
    private JTextField txtType;

    public CreateAccountFrame() {

        setTitle("Create Account");
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(6, 2, 10, 10));

        panel.add(new JLabel("Account No"));

        txtAccountNo = new JTextField();
        panel.add(txtAccountNo);

        panel.add(new JLabel("Name"));

        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("PIN"));

        txtPin = new JTextField();
        panel.add(txtPin);

        panel.add(new JLabel("Balance"));

        txtBalance = new JTextField();
        panel.add(txtBalance);

        panel.add(new JLabel("Account Type"));

        txtType = new JTextField();
        panel.add(txtType);

        JButton btnCreate =
                new JButton("Create");

        panel.add(btnCreate);

        add(panel);

        btnCreate.addActionListener(e -> {

            try {

                long accountNo =
                        Long.parseLong(
                                txtAccountNo.getText());

                String name =
                        txtName.getText();

                int pin =
                        Integer.parseInt(
                                txtPin.getText());

                double balance =
                        Double.parseDouble(
                                txtBalance.getText());

                String type =
                        txtType.getText();

                Account account =
                        new Account(
                                accountNo,
                                name,
                                pin,
                                balance,
                                type);

                AccountService service =
                        new AccountService();

                if(service.createAccount(
                        account)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Account Created Successfully");

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Failed To Create Account");
                }

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Data");
            }
        });

        setVisible(true);
    }
}