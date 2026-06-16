package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardFrame extends JFrame implements ActionListener {

    JButton btnAdd, btnView, btnSearch, btnDelete, btnLogout;

    public DashboardFrame() {

        setTitle("Dashboard");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Dark Blue Background
        getContentPane().setBackground(new Color(13, 27, 62));

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setBounds(180, 20, 200, 30);

        btnAdd = new JButton("Add Student");
        btnView = new JButton("View Students");
        btnSearch = new JButton("Search Student");
        btnDelete = new JButton("Delete Student");
        btnLogout = new JButton("Logout");

        btnAdd.setBounds(150, 80, 200, 40);
        btnView.setBounds(150, 130, 200, 40);
        btnSearch.setBounds(150, 180, 200, 40);
        btnDelete.setBounds(150, 230, 200, 40);
        btnLogout.setBounds(150, 280, 200, 40);

        // Button Colors
        btnAdd.setBackground(new Color(46, 125, 50));
        btnView.setBackground(new Color(21, 101, 192));
        btnSearch.setBackground(new Color(255, 143, 0));
        btnDelete.setBackground(new Color(198, 40, 40));
        btnLogout.setBackground(new Color(97, 97, 97));

        btnAdd.setForeground(Color.WHITE);
        btnView.setForeground(Color.WHITE);
        btnSearch.setForeground(Color.WHITE);
        btnDelete.setForeground(Color.WHITE);
        btnLogout.setForeground(Color.WHITE);

        btnAdd.setFont(new Font("Arial", Font.BOLD, 14));
        btnView.setFont(new Font("Arial", Font.BOLD, 14));
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        btnDelete.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));

        btnAdd.setFocusPainted(false);
        btnView.setFocusPainted(false);
        btnSearch.setFocusPainted(false);
        btnDelete.setFocusPainted(false);
        btnLogout.setFocusPainted(false);

        add(heading);
        add(btnAdd);
        add(btnView);
        add(btnSearch);
        add(btnDelete);
        add(btnLogout);

        btnAdd.addActionListener(this);
        btnView.addActionListener(this);
        btnSearch.addActionListener(this);
        btnDelete.addActionListener(this);
        btnLogout.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAdd)
            new AddStudentFrame();

        if (e.getSource() == btnView)
            new ViewStudentsFrame();

        if (e.getSource() == btnSearch)
            new SearchStudentFrame();

        if (e.getSource() == btnDelete)
            new DeleteStudentFrame();

        if (e.getSource() == btnLogout) {
            new LoginFrame();
            dispose();
        }
    }
}