package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import manager.StudentManager;

public class UpdateStudentFrame extends JFrame implements ActionListener {

    JTextField txtRoll, txtName, txtDept, txtCgpa;
    JButton btnUpdate;

    public UpdateStudentFrame() {

        setTitle("Update Student");
        setSize(400,350);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(232,245,233));

        JLabel heading = new JLabel("Update Student");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(100,15,220,25);

        JLabel l1 = new JLabel("Roll No:");
        JLabel l2 = new JLabel("Name:");
        JLabel l3 = new JLabel("Department:");
        JLabel l4 = new JLabel("CGPA:");

        l1.setBounds(40,70,100,25);
        l2.setBounds(40,110,100,25);
        l3.setBounds(40,150,100,25);
        l4.setBounds(40,190,100,25);

        txtRoll = new JTextField();
        txtName = new JTextField();
        txtDept = new JTextField();
        txtCgpa = new JTextField();

        txtRoll.setBounds(150,70,180,25);
        txtName.setBounds(150,110,180,25);
        txtDept.setBounds(150,150,180,25);
        txtCgpa.setBounds(150,190,180,25);

        btnUpdate = new JButton("Update");

        btnUpdate.setBounds(130,250,120,35);
        btnUpdate.setBackground(new Color(33,150,243));
        btnUpdate.setForeground(Color.WHITE);

        btnUpdate.addActionListener(this);

        add(heading);
        add(l1); add(txtRoll);
        add(l2); add(txtName);
        add(l3); add(txtDept);
        add(l4); add(txtCgpa);
        add(btnUpdate);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int roll = Integer.parseInt(txtRoll.getText());
            String name = txtName.getText();
            String dept = txtDept.getText();
            double cgpa = Double.parseDouble(txtCgpa.getText());

            boolean updated =
                StudentManager.instance.updateStudent(
                        roll,name,dept,cgpa);

            if(updated)
                JOptionPane.showMessageDialog(this,
                        "Student Updated Successfully");
            else
                JOptionPane.showMessageDialog(this,
                        "Student Not Found");

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input");
        }
    }
}