package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import model.Student;
import manager.StudentManager;

public class AddStudentFrame extends JFrame implements ActionListener {

    JTextField txtRoll, txtName, txtDept, txtCgpa;
    JButton btnSave;

    public AddStudentFrame() {

        setTitle("Add Student");
        setSize(450, 380);
        setLayout(null);
        setLocationRelativeTo(null);

        // Dark Blue Background
        getContentPane().setBackground(new Color(13, 27, 62));

        JLabel heading = new JLabel("Add Student");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBounds(150, 20, 200, 30);

        JLabel l1 = new JLabel("Roll No:");
        JLabel l2 = new JLabel("Name:");
        JLabel l3 = new JLabel("Department:");
        JLabel l4 = new JLabel("CGPA:");

        l1.setForeground(Color.WHITE);
        l2.setForeground(Color.WHITE);
        l3.setForeground(Color.WHITE);
        l4.setForeground(Color.WHITE);

        l1.setFont(new Font("Arial", Font.BOLD, 14));
        l2.setFont(new Font("Arial", Font.BOLD, 14));
        l3.setFont(new Font("Arial", Font.BOLD, 14));
        l4.setFont(new Font("Arial", Font.BOLD, 14));

        l1.setBounds(50, 80, 100, 25);
        l2.setBounds(50, 125, 100, 25);
        l3.setBounds(50, 170, 100, 25);
        l4.setBounds(50, 215, 100, 25);

        txtRoll = new JTextField();
        txtName = new JTextField();
        txtDept = new JTextField();
        txtCgpa = new JTextField();

        txtRoll.setBounds(170, 80, 200, 30);
        txtName.setBounds(170, 125, 200, 30);
        txtDept.setBounds(170, 170, 200, 30);
        txtCgpa.setBounds(170, 215, 200, 30);

        btnSave = new JButton("Save Student");
        btnSave.setBounds(140, 285, 150, 40);

        btnSave.setBackground(new Color(46, 125, 50));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        btnSave.setFocusPainted(false);

        btnSave.addActionListener(this);

        add(heading);

        add(l1);
        add(txtRoll);

        add(l2);
        add(txtName);

        add(l3);
        add(txtDept);

        add(l4);
        add(txtCgpa);

        add(btnSave);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            int roll = Integer.parseInt(txtRoll.getText());
            String name = txtName.getText();
            String dept = txtDept.getText();
            double cgpa = Double.parseDouble(txtCgpa.getText());

            Student s = new Student(roll, name, dept, cgpa);

            StudentManager.instance.addStudent(s);

            JOptionPane.showMessageDialog(
                    this,
                    "Student Added Successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            txtRoll.setText("");
            txtName.setText("");
            txtDept.setText("");
            txtCgpa.setText("");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}