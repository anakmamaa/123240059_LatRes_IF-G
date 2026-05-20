/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.koneksi;
import view.LoginView;
import view.MenuView;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author tataa
 */

public class LoginController {

    LoginView view;

    public LoginController(LoginView view) {

        this.view = view;

        view.btnLogin.addActionListener(e -> login());
    }

    public void login() {

        try {

            String username = view.tfUsername.getText();
            String password = view.pfPassword.getText();

            if(username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(null,
                        "Field tidak boleh kosong");
                return;
            }

            Connection con = new koneksi().getConnection();

            String query =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(null,
                        "Login Berhasil");

                new MenuView(username);

                view.dispose();

            } else {

                JOptionPane.showMessageDialog(null,
                        "Username atau Password salah");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}