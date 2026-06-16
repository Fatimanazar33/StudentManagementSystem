package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import manager.StudentManager;
import model.Student;

public class SearchStudentFrame extends JFrame implements ActionListener {

    JTextField txtRoll;
    JButton btnSearch;

    public SearchStudentFrame() {

        setTitle("Search Student");
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);

        // Dark Blue Background
        getContentPane().setBackground(new Color(13, 27, 62));

        JLabel heading = new JLabel("Search Student");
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

        btnSearch = new JButton("Search");
        btnSearch.setBounds(135, 150, 120, 40);

        btnSearch.setBackground(new Color(255, 143, 0));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        btnSearch.setFocusPainted(false);

        btnSearch.addActionListener(this);

        add(heading);
        add(lbl);
        add(txtRoll);
        add(btnSearch);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            int roll = Integer.parseInt(txtRoll.getText());

            Student s =
                    StudentManager.instance.searchStudent(roll);

            if (s != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Name: " + s.getName()
                                + "\nDepartment: " + s.getDepartment()
                                + "\nCGPA: " + s.getCgpa(),
                        "Student Found",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Student Not Found",
                        "Search Result",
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