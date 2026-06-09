package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Signup2 extends JFrame implements ActionListener {
    private JComboBox<String> comboBoxReligion, comboBoxCategory, comboBoxIncome, comboBoxEducation, comboBoxOccupation;
    private JTextField textCNIC, textNTN;
    private JRadioButton seniorYes, seniorNo, existingYes, existingNo;
    private JButton next;
    private String formNumber;

    public Signup2(String formNumber) {
        super("Additional Details");
        this.formNumber = formNumber;

        JLabel pageLabel = new JLabel("Form : 02");
        pageLabel.setBounds(320, 70, 600, 30);
        pageLabel.setFont(new Font("Arial", Font.BOLD, 32));
        pageLabel.setForeground(new Color(19, 25, 35));
        add(pageLabel);

        JLabel labelReligion = new JLabel("Religion:");
        labelReligion.setBounds(100, 120, 150, 30);
        add(labelReligion);
        String[] religions = {"Muslim", "Christian", "Sikh", "Other"};
        comboBoxReligion = new JComboBox<>(religions);
        comboBoxReligion.setBounds(350, 120, 320, 30);
        add(comboBoxReligion);

        JLabel labelCategory = new JLabel("Category:");
        labelCategory.setBounds(100, 170, 150, 30);
        add(labelCategory);
        String[] categories = {"General", "OBC", "SC", "ST", "Other"};
        comboBoxCategory = new JComboBox<>(categories);
        comboBoxCategory.setBounds(350, 170, 320, 30);
        add(comboBoxCategory);

        JLabel labelIncome = new JLabel("Income:");
        labelIncome.setBounds(100, 220, 150, 30);
        add(labelIncome);
        String[] incomes = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Up to 10,00,000", "Above 10,00,000"};
        comboBoxIncome = new JComboBox<>(incomes);
        comboBoxIncome.setBounds(350, 220, 320, 30);
        add(comboBoxIncome);

        JLabel labelEducation = new JLabel("Education:");
        labelEducation.setBounds(100, 270, 150, 30);
        add(labelEducation);
        String[] educationLevels = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Others"};
        comboBoxEducation = new JComboBox<>(educationLevels);
        comboBoxEducation.setBounds(350, 270, 320, 30);
        add(comboBoxEducation);

        JLabel labelOccupation = new JLabel("Occupation:");
        labelOccupation.setBounds(100, 320, 150, 30);
        add(labelOccupation);
        String[] occupations = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        comboBoxOccupation = new JComboBox<>(occupations);
        comboBoxOccupation.setBounds(350, 320, 320, 30);
        add(comboBoxOccupation);

        JLabel labelCNIC = new JLabel("CNIC NUMBER:");
        labelCNIC.setBounds(100, 370, 150, 30);
        add(labelCNIC);
        textCNIC = new JTextField();
        textCNIC.setBounds(350, 370, 320, 30);
        add(textCNIC);

        JLabel labelNTN = new JLabel("NTN NUMBER:");
        labelNTN.setBounds(100, 420, 150, 30);
        add(labelNTN);
        textNTN = new JTextField();
        textNTN.setBounds(350, 420, 320, 30);
        add(textNTN);

        JLabel labelSenior = new JLabel("Senior Citizen:");
        labelSenior.setBounds(100, 470, 150, 30);
        add(labelSenior);
        seniorYes = new JRadioButton("Yes");
        seniorYes.setBounds(350, 470, 100, 30);
        seniorYes.setBackground(Color.WHITE);
        add(seniorYes);
        seniorNo = new JRadioButton("No");
        seniorNo.setBounds(460, 470, 100, 30);
        seniorNo.setBackground(Color.WHITE);
        add(seniorNo);
        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(seniorYes);
        seniorGroup.add(seniorNo);

        JLabel labelExisting = new JLabel("Existing Account:");
        labelExisting.setBounds(100, 520, 150, 30);
        add(labelExisting);
        existingYes = new JRadioButton("Yes");
        existingYes.setBounds(350, 520, 100, 30);
        existingYes.setBackground(Color.WHITE);
        add(existingYes);
        existingNo = new JRadioButton("No");
        existingNo.setBounds(460, 520, 100, 30);
        existingNo.setBackground(Color.WHITE);
        add(existingNo);
        ButtonGroup existingGroup = new ButtonGroup();
        existingGroup.add(existingYes);
        existingGroup.add(existingNo);

        next = new JButton("Next");
        next.setBounds(570, 580, 100, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(850, 700);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void saveAdditionalDetails() {
        String senior = seniorYes.isSelected() ? "Yes" : "No";
        String existing = existingYes.isSelected() ? "Yes" : "No";
        String data = formNumber + "," + comboBoxReligion.getSelectedItem() + "," +
                comboBoxCategory.getSelectedItem() + "," + comboBoxIncome.getSelectedItem() + "," +
                comboBoxEducation.getSelectedItem() + "," + comboBoxOccupation.getSelectedItem() + "," +
                textCNIC.getText() + "," + textNTN.getText() + "," + senior + "," + existing;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("signup2_data.txt", true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == next) {
            if (textCNIC.getText().isEmpty() || textNTN.getText().isEmpty() ||
                    (!seniorYes.isSelected() && !seniorNo.isSelected()) ||
                    (!existingYes.isSelected() && !existingNo.isSelected())) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields.");
            } else {
                saveAdditionalDetails();
                JOptionPane.showMessageDialog(null, "Details Submitted Successfully.");
                setVisible(false);
                new Signup3(formNumber);
            }
        }
    }

    public static void main(String[] args) {
        new Signup2("1234");
    }
}
