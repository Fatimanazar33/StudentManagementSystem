package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import manager.StudentManager;

public class DeleteStudentFrame extends JFrame implements ActionListener {

    JTextField txtRoll;
    JButton btnDelete;

    public DeleteStudentFrame() {

        setTitle("Delete Student");
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);

        // Dark Blue Background
        getContentPane().setBackground(new Color(13, 27, 62));

        JLabel heading = new JLabel("Delete Student");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setBounds(110, 20, 200, 30);

        JLabel lbl = new JLabel("Roll No:");
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(50, 90, 100, 25);

        txtRoll = new JTextField();
        txtRoll.setBounds(150, 90, 180, 30);
        txtRoll.setFont(new Font("Arial", Font.PLAIN, 14));

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(135, 150, 120, 40);

        btnDelete.setBackground(new Color(198, 40, 40));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Arial", Font.BOLD, 14));
        btnDelete.setFocusPainted(false);

        btnDelete.addActionListener(this);

        add(heading);
        add(lbl);
        add(txtRoll);
        add(btnDelete);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            int roll = Integer.parseInt(txtRoll.getText());

            boolean deleted =
                    StudentManager.instance.deleteStudent(roll);

            if (deleted) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student Deleted Successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                txtRoll.setText("");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Student Not Found",
                        "Delete Result",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Roll Number",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}