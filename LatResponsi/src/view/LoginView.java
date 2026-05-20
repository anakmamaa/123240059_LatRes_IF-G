/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author tataa
 */

public class LoginView extends JFrame {

    public JTextField tfUsername = new JTextField();
    public JPasswordField pfPassword = new JPasswordField();
    public JButton btnLogin = new JButton("LOGIN");

    public LoginView() {

        setTitle("LOGIN");
        setSize(300,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Username"));
        add(tfUsername);

        add(new JLabel("Password"));
        add(pfPassword);

        add(new JLabel());
        add(btnLogin);

        setVisible(true);
    }

}
