import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BankGUI extends JFrame {

    private ArrayList<Account> accounts = new ArrayList<>();

    private JTextField accNoField, nameField, amountField;
    private JTextArea outputArea;

    public BankGUI() {

        setTitle("Banking Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Account Number:"));
        accNoField = new JTextField(15);
        add(accNoField);

        add(new JLabel("Holder Name:"));
        nameField = new JTextField(15);
        add(nameField);

        add(new JLabel("Amount:"));
        amountField = new JTextField(15);
        add(amountField);

        JButton createBtn = new JButton("Create Account");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton balanceBtn = new JButton("Check Balance");
        JButton displayBtn = new JButton("Display Accounts");

        add(createBtn);
        add(depositBtn);
        add(withdrawBtn);
        add(balanceBtn);
        add(displayBtn);

        outputArea = new JTextArea(15, 45);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea));

        createBtn.addActionListener(e -> createAccount());
        depositBtn.addActionListener(e -> depositMoney());
        withdrawBtn.addActionListener(e -> withdrawMoney());
        balanceBtn.addActionListener(e -> checkBalance());
        displayBtn.addActionListener(e -> displayAccounts());

        setVisible(true);
    }

    private Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    private void createAccount() {
        try {
            int accNo = Integer.parseInt(accNoField.getText());
            String name = nameField.getText();
            double balance = Double.parseDouble(amountField.getText());

            accounts.add(new Account(accNo, name, balance));
            outputArea.setText("Account Created Successfully!");
        } catch (Exception e) {
            outputArea.setText("Invalid Input!");
        }
    }

    private void depositMoney() {
        try {
            int accNo = Integer.parseInt(accNoField.getText());
            double amount = Double.parseDouble(amountField.getText());

            Account acc = findAccount(accNo);

            if (acc != null) {
                acc.deposit(amount);
                outputArea.setText("Deposit Successful!");
            } else {
                outputArea.setText("Account Not Found!");
            }
        } catch (Exception e) {
            outputArea.setText("Invalid Input!");
        }
    }

    private void withdrawMoney() {
        try {
            int accNo = Integer.parseInt(accNoField.getText());
            double amount = Double.parseDouble(amountField.getText());

            Account acc = findAccount(accNo);

            if (acc != null) {
                if (acc.withdraw(amount))
                    outputArea.setText("Withdrawal Successful!");
                else
                    outputArea.setText("Insufficient Balance!");
            } else {
                outputArea.setText("Account Not Found!");
            }
        } catch (Exception e) {
            outputArea.setText("Invalid Input!");
        }
    }

    private void checkBalance() {
        try {
            int accNo = Integer.parseInt(accNoField.getText());

            Account acc = findAccount(accNo);

            if (acc != null)
                outputArea.setText("Balance: ₹" + acc.getBalance());
            else
                outputArea.setText("Account Not Found!");

        } catch (Exception e) {
            outputArea.setText("Invalid Input!");
        }
    }

    private void displayAccounts() {

        StringBuilder sb = new StringBuilder();

        for (Account acc : accounts) {
            sb.append("Account No: ").append(acc.getAccountNumber())
              .append("\nName: ").append(acc.getHolderName())
              .append("\nBalance: ₹").append(acc.getBalance())
              .append("\n----------------------\n");
        }

        outputArea.setText(sb.toString());
    }
}