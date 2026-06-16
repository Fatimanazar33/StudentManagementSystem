package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame implements ActionListener {

    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin;

    public LoginFrame() {

        setTitle("Student Management System");
        setSize(450, 320);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Dark Blue Background
        getContentPane().setBackground(new Color(13, 27, 62));

        JLabel title = new JLabel("Student Management System");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(65, 25, 320, 30);

        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));
        lblUser.setForeground(Color.WHITE);
        lblUser.setBounds(50, 90, 100, 25);

        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(new Font("Arial", Font.BOLD, 14));
        lblPass.setForeground(Color.WHITE);
        lblPass.setBounds(50, 140, 100, 25);

        txtUser = new JTextField();
        txtUser.setBounds(170, 90, 180, 30);
        txtUser.setBackground(Color.WHITE);
        txtUser.setFont(new Font("Arial", Font.PLAIN, 14));

        txtPass = new JPasswordField();
        txtPass.setBounds(170, 140, 180, 30);
        txtPass.setBackground(Color.WHITE);
        txtPass.setFont(new Font("Arial", Font.PLAIN, 14));

        btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 210, 130, 40);

        btnLogin.setBackground(new Color(0, 102, 204));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 15));
        btnLogin.setFocusPainted(false);

        btnLogin.addActionListener(this);

        add(title);
        add(lblUser);
        add(lblPass);
        add(txtUser);
        add(txtPass);
        add(btnLogin);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = txtUser.getText();
        String password = String.valueOf(txtPass.getPassword());

        if (username.equals("ucp") &&
            password.equals("ucp123")) {

            new DashboardFrame();
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}