package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Login extends JFrame implements ActionListener {
    JLabel label1, label2, label3;
    JTextField textField2;
    JPasswordField passwordField3;
    JButton button1, button2, button3;

    public Login() {
        super("Bank Management System");
        ImageIcon i1 = new ImageIcon(getClass().getResource("/icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(350, 10, 100, 100);
        add(image);

        label1 = new JLabel("WELCOME TO OUR ATM");
        label1.setForeground(Color.white);
        label1.setFont(new Font("Time New Roman", Font.BOLD, 28));
        label1.setBounds(230, 125, 450, 40);
        add(label1);

        label2 = new JLabel("CARD NUMBER");
        label2.setForeground(Color.white);
        label2.setFont(new Font("Time New Roman", Font.BOLD, 18));
        label2.setBounds(150, 190, 375, 30);
        add(label2);

        textField2 = new JTextField(15);
        textField2.setBounds(325, 190, 230, 30);
        textField2.setFont(new Font("Time New Roman", Font.BOLD, 18));
        add(textField2);

        label3 = new JLabel("PIN NUMBER");
        label3.setForeground(Color.white);
        label3.setFont(new Font("Time New Roman", Font.BOLD, 18));
        label3.setBounds(150, 250, 375, 40);
        add(label3);

        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(325, 250, 230, 30);
        passwordField3.setFont(new Font("Time New Roman", Font.BOLD, 18));
        add(passwordField3);

        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Time New Roman", Font.BOLD, 14));
        button1.setForeground(Color.white);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300, 300, 100, 30);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Time New Roman", Font.BOLD, 14));
        button2.setForeground(Color.white);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430, 300, 100, 30);
        button2.addActionListener(this);
        add(button2);

        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Time New Roman", Font.BOLD, 14));
        button3.setForeground(Color.white);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        add(button3);

        ImageIcon iii1 = new ImageIcon(getClass().getResource("/icon/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        JLabel iiimage = new JLabel(new ImageIcon(iii2));
        iiimage.setBounds(0, 0, 850, 480);
        add(iiimage);

        setLayout(null);
        setSize(850, 480);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private boolean authenticate(String cardNumber, String pin) {
        try (BufferedReader reader = new BufferedReader(new FileReader("signup3_data.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 5) {
                    String savedCardNumber = data[3];
                    String savedPin = data[4];
                    if (savedCardNumber.equals(cardNumber) && savedPin.equals(pin)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button1) {
            String cardNumber = textField2.getText();
            String pin = new String(passwordField3.getPassword());
            if (authenticate(cardNumber, pin)) {
                JOptionPane.showMessageDialog(null, "Login Successful");
                new MainClass(cardNumber);
                setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Card Number or PIN");
            }
        } else if (e.getSource() == button2) {
            textField2.setText("");
            passwordField3.setText("");
        } else if (e.getSource() == button3) {
            new Signup();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
