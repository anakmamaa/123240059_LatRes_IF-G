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

public class MenuView extends JFrame {

    JButton btnKendaraan = new JButton("Data Kendaraan");
    JButton btnSopir = new JButton("Data Sopir");
    JButton btnLogout = new JButton("Logout");

    public MenuView(String username) {

        setTitle("MENU");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(4,1));

        add(new JLabel("Selamat Datang, " + username + "!"));

        add(btnKendaraan);
        add(btnSopir);
        add(btnLogout);

        setVisible(true);

        btnKendaraan.addActionListener(e -> {

            new KendaraanView();
        });

        btnSopir.addActionListener(e -> {

            new SopirView();
        });

        btnLogout.addActionListener(e -> {

            dispose();

            new LoginView();
        });
    }
}