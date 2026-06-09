package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Signup3 extends JFrame implements ActionListener {
    private JRadioButton r1, r2, r3, r4;
    private JCheckBox c1, c2, c3, c4, c5, c6;
    private JButton submitButton, cancelButton;
    private JTextField cardNumberField, pinField;
    private String formNumber;

    public Signup3(String formNumber) {
        super("Account Details");
        this.formNumber = formNumber;

        JLabel pageLabel = new JLabel("Form :03");
        pageLabel.setBounds(320, 70, 600, 30);
        pageLabel.setFont(new Font("Arial", Font.BOLD, 32));
        pageLabel.setForeground(new Color(19, 25, 35));
        add(pageLabel);

        JLabel accountTypeLabel = new JLabel("Account Type:");
        accountTypeLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        accountTypeLabel.setBounds(100, 140, 200, 30);
        add(accountTypeLabel);

        r1 = new JRadioButton("Saving Account");
        r2 = new JRadioButton("Fixed Deposit Account");
        r3 = new JRadioButton("Current Account");
        r4 = new JRadioButton("Recurring Deposit Account");
        ButtonGroup accountTypeGroup = new ButtonGroup();
        accountTypeGroup.add(r1); accountTypeGroup.add(r2);
        accountTypeGroup.add(r3); accountTypeGroup.add(r4);
        r1.setBounds(100, 180, 200, 30); r2.setBounds(350, 180, 200, 30);
        r3.setBounds(100, 220, 200, 30); r4.setBounds(350, 220, 200, 30);
        add(r1); add(r2); add(r3); add(r4);

        JLabel servicesLabel = new JLabel("Services Required:");
        servicesLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        servicesLabel.setBounds(100, 300, 200, 30);
        add(servicesLabel);

        c1 = new JCheckBox("ATM Card"); c2 = new JCheckBox("Internet Banking");
        c3 = new JCheckBox("Mobile Banking"); c4 = new JCheckBox("Email Alerts");
        c5 = new JCheckBox("Cheque Book"); c6 = new JCheckBox("E-Statement");
        c1.setBounds(100, 350, 200, 30); c2.setBounds(350, 350, 200, 30);
        c3.setBounds(100, 400, 200, 30); c4.setBounds(350, 400, 200, 30);
        c5.setBounds(100, 450, 200, 30); c6.setBounds(350, 450, 200, 30);
        add(c1); add(c2); add(c3); add(c4); add(c5); add(c6);

        JLabel cardNumberLabel = new JLabel("Card Number:");
        cardNumberLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        cardNumberLabel.setBounds(100, 500, 200, 30);
        add(cardNumberLabel);
        cardNumberField = new JTextField();
        cardNumberField.setFont(new Font("Arial", Font.PLAIN, 16));
        cardNumberField.setBounds(300, 500, 400, 30);
        add(cardNumberField);

        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        pinLabel.setBounds(100, 550, 200, 30);
        add(pinLabel);
        pinField = new JTextField();
        pinField.setFont(new Font("Arial", Font.PLAIN, 16));
        pinField.setBounds(300, 550, 400, 30);
        add(pinField);

        submitButton = new JButton("Submit");
        submitButton.setBounds(250, 600, 100, 30);
        submitButton.addActionListener(this);
        add(submitButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(420, 600, 100, 30);
        cancelButton.addActionListener(this);
        add(cancelButton);

        getContentPane().setBackground(Color.ORANGE);
        setLayout(null);
        setSize(850, 700);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void saveAccountDetails() {
        String accountType = "";
        if (r1.isSelected()) accountType = "Saving Account";
        else if (r2.isSelected()) accountType = "Fixed Deposit Account";
        else if (r3.isSelected()) accountType = "Current Account";
        else if (r4.isSelected()) accountType = "Recurring Deposit Account";

        StringBuilder services = new StringBuilder();
        if (c1.isSelected()) services.append("ATM Card, ");
        if (c2.isSelected()) services.append("Internet Banking, ");
        if (c3.isSelected()) services.append("Mobile Banking, ");
        if (c4.isSelected()) services.append("Email Alerts, ");
        if (c5.isSelected()) services.append("Cheque Book, ");
        if (c6.isSelected()) services.append("E-Statement, ");
        if (services.length() > 0) services.setLength(services.length() - 2);

        String data = formNumber + "," + accountType + "," + services + "," +
                cardNumberField.getText() + "," + pinField.getText();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("signup3_data.txt", true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            if (!r1.isSelected() && !r2.isSelected() && !r3.isSelected() && !r4.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please select an account type.");
            } else if (cardNumberField.getText().isEmpty() || pinField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter card number and PIN.");
            } else {
                saveAccountDetails();
                JOptionPane.showMessageDialog(null, "Account Created Successfully.");
                setVisible(false);
                new Login();
            }
        } else if (e.getSource() == cancelButton) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Signup3("1234");
    }
}
