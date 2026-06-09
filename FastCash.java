package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.HashMap;

public class FastCash extends JFrame implements ActionListener {
    private JButton b1, b2, b3, b4, b5, b6, b7;
    private String pin;

    public FastCash(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 1550, 830);
        add(background);

        JLabel label = new JLabel("SELECT WITHDRAWAL AMOUNT");
        label.setBounds(445, 180, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 23));
        background.add(label);

        b1 = new JButton("Rs. 100");
        b2 = new JButton("Rs. 500");
        b3 = new JButton("Rs. 1000");
        b4 = new JButton("Rs. 2000");
        b5 = new JButton("Rs. 5000");
        b6 = new JButton("Rs. 10000");
        b7 = new JButton("BACK");

        JButton[] buttons = {b1, b2, b3, b4, b5, b6, b7};
        int y = 274;
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setBackground(new Color(65, 125, 128));
            buttons[i].addActionListener(this);
            if (i < 6) {
                buttons[i].setBounds(i % 2 == 0 ? 410 : 700, y, 150, 35);
                if (i % 2 == 1) y += 44;
            } else {
                buttons[i].setBounds(700, y, 150, 35);
            }
            background.add(buttons[i]);
        }

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    private int getBalance(String pin) {
        try (BufferedReader reader = new BufferedReader(new FileReader("balances.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(pin)) {
                    return Integer.parseInt(data[1]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private void updateBalance(String pin, int newBalance) {
        File file = new File("balances.txt");
        HashMap<String, Integer> balances = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                balances.put(data[0], Integer.parseInt(data[1]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        balances.put(pin, newBalance);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String key : balances.keySet()) {
                writer.write(key + "," + balances.get(key));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b7) {
            setVisible(false);
            return;
        }
        JButton sourceButton = (JButton) e.getSource();
        int withdrawalAmount = Integer.parseInt(sourceButton.getText().replace("Rs. ", ""));
        int currentBalance = getBalance(pin);
        if (currentBalance < withdrawalAmount) {
            JOptionPane.showMessageDialog(null, "Insufficient Balance");
        } else {
            currentBalance -= withdrawalAmount;
            updateBalance(pin, currentBalance);
            JOptionPane.showMessageDialog(null, "Rs. " + withdrawalAmount + " Debited Successfully\nRemaining Balance: Rs. " + currentBalance);
        }
    }

    public static void main(String[] args) {
        new FastCash("1234");
    }
}
