package bank.management.system;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {
    private JTextField textName, textFname, textAddress, textCity, textEmail, textPhonenum, textCountry;
    private JRadioButton male, female;
    private JButton next;
    private JDateChooser dateChooser;
    private long applicationNumber;

    public Signup() {
        super("Bank Application Form");
        Random ran = new Random();
        applicationNumber = Math.abs((ran.nextLong() % 9000L) + 1000L);
        setLayout(null);
        getContentPane().setBackground(new Color(255, 228, 225));
        setSize(850, 750);
        setLocationRelativeTo(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(25, 10, 100, 100);
        add(image);

        JLabel title = new JLabel("Welcome to XYZ Bank");
        title.setBounds(220, 20, 600, 40);
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(new Color(19, 25, 35));
        add(title);

        JLabel pageLabel = new JLabel("Form : 01");
        pageLabel.setBounds(320, 70, 600, 30);
        pageLabel.setFont(new Font("Arial", Font.BOLD, 22));
        pageLabel.setForeground(new Color(19, 25, 35));
        add(pageLabel);

        JLabel formNumber = new JLabel("Application Form Number: " + applicationNumber);
        formNumber.setBounds(240, 110, 600, 30);
        formNumber.setFont(new Font("Arial", Font.BOLD, 20));
        formNumber.setForeground(new Color(19, 25, 35));
        add(formNumber);

        JLabel personalDetails = new JLabel("Personal Details");
        personalDetails.setBounds(290, 150, 600, 30);
        personalDetails.setFont(new Font("Arial", Font.BOLD, 22));
        personalDetails.setForeground(new Color(19, 25, 35));
        add(personalDetails);

        addLabelAndTextField("Full Name:", 190, textName = new JTextField());
        addLabelAndTextField("Father's Name:", 250, textFname = new JTextField());

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(100, 300, 200, 30);
        genderLabel.setFont(new Font("Arial", Font.BOLD, 18));
        genderLabel.setForeground(new Color(255, 140, 0));
        add(genderLabel);

        male = new JRadioButton("Male");
        male.setBounds(300, 300, 100, 30);
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(450, 300, 100, 30);
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        addLabelAndTextField("Address:", 350, textAddress = new JTextField());
        addLabelAndTextField("City:", 400, textCity = new JTextField());
        addLabelAndTextField("Email Address:", 450, textEmail = new JTextField());
        addLabelAndTextField("Phone num:", 500, textPhonenum = new JTextField());
        addLabelAndTextField("Country:", 550, textCountry = new JTextField());

        JLabel dobLabel = new JLabel("Date of Birth:");
        dobLabel.setBounds(100, 600, 200, 30);
        dobLabel.setFont(new Font("Arial", Font.BOLD, 18));
        dobLabel.setForeground(new Color(255, 140, 0));
        add(dobLabel);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 600, 400, 30);
        add(dateChooser);

        next = new JButton("Next");
        next.setFont(new Font("Arial", Font.PLAIN, 14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(620, 650, 100, 30);
        next.addActionListener(this);
        add(next);

        setVisible(true);
    }

    private void addLabelAndTextField(String labelText, int y, JTextField textField) {
        JLabel label = new JLabel(labelText);
        label.setBounds(100, y, 200, 30);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(new Color(255, 140, 0));
        add(label);
        textField.setBounds(300, y, 400, 30);
        textField.setFont(new Font("Arial", Font.PLAIN, 16));
        add(textField);
    }

    private void saveFormData() {
        String gender = male.isSelected() ? "Male" : (female.isSelected() ? "Female" : "");
        String data = applicationNumber + "," + textName.getText() + "," + textFname.getText() + "," +
                gender + "," + textAddress.getText() + "," + textCity.getText() + "," +
                textEmail.getText() + "," + textPhonenum.getText() + "," + textCountry.getText();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("signup_data.txt", true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == next) {
            if (textName.getText().isEmpty() || textFname.getText().isEmpty() ||
                    textAddress.getText().isEmpty() || textCity.getText().isEmpty() ||
                    textEmail.getText().isEmpty() || textPhonenum.getText().isEmpty() ||
                    textCountry.getText().isEmpty() || (!male.isSelected() && !female.isSelected())) {
                JOptionPane.showMessageDialog(this, "Please fill all the fields.");
            } else {
                saveFormData();
                JOptionPane.showMessageDialog(this, "Form Submitted Successfully.");
                setVisible(false);
                new Signup2(String.valueOf(applicationNumber));
            }
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
