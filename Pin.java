package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.HashMap;

public class Pin extends JFrame implements ActionListener {
    private JButton changeButton, backButton;
    private JPasswordField newPinField, confirmPinField;
    private String pin;

    public Pin(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setBounds(0, 0, 1550, 830);
        add(background);

        JLabel label1 = new JLabel("CHANGE YOUR PIN");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(430, 180, 400, 35);
        background.add(label1);

        JLabel label2 = new JLabel("New PIN: ");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(430, 220, 150, 35);
        background.add(label2);

        newPinField = new JPasswordField();
        newPinField.setBackground(new Color(65, 125, 128));
        newPinField.setForeground(Color.WHITE);
        newPinField.setBounds(600, 220, 180, 25);
        newPinField.setFont(new Font("Raleway", Font.BOLD, 22));
        background.add(newPinField);

        JLabel label3 = new JLabel("Re-Enter New PIN: ");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("System", Font.BOLD, 16));
        label3.setBounds(430, 250, 400, 35);
        background.add(label3);

        confirmPinField = new JPasswordField();
        confirmPinField.setBackground(new Color(65, 125, 128));
        confirmPinField.setForeground(Color.WHITE);
        confirmPinField.setBounds(600, 255, 180, 25);
        confirmPinField.setFont(new Font("Raleway", Font.BOLD, 22));
        background.add(confirmPinField);

        changeButton = new JButton("CHANGE");
        changeButton.setBounds(700, 362, 150, 35);
        changeButton.setBackground(new Color(65, 125, 128));
        changeButton.setForeground(Color.WHITE);
        changeButton.addActionListener(this);
        background.add(changeButton);

        backButton = new JButton("BACK");
        backButton.setBounds(700, 406, 150, 35);
        backButton.setBackground(new Color(65, 125, 128));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);
        background.add(backButton);

        setSize(1550, 1080);
        setLayout(null);
        setLocation(0, 0);
        setVisible(true);
    }

    private void updatePin(String oldPin, String newPin) {
        File file = new File("users.txt");
        HashMap<String, String> userData = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                userData.put(data[0], data[1]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (userData.containsKey(oldPin)) {
            userData.put(oldPin, newPin);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String key : userData.keySet()) {
                writer.write(key + "," + userData.get(key));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String newPin = new String(newPinField.getPassword());
        String confirmPin = new String(confirmPinField.getPassword());
        if (e.getSource() == changeButton) {
            if (newPin.isEmpty() || confirmPin.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter and confirm the new PIN");
                return;
            }
            if (!newPin.equals(confirmPin)) {
                JOptionPane.showMessageDialog(null, "Entered PINs do not match");
                return;
            }
            updatePin(pin, newPin);
            JOptionPane.showMessageDialog(null, "PIN changed successfully");
            setVisible(false);
        } else if (e.getSource() == backButton) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Pin("1234");
    }
}
