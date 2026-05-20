/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;

/**
 *
 * @author tataa
 */


public class KendaraanView extends JFrame {

    public JTextField tfPlat = new JTextField();
    public JTextField tfJenis = new JTextField();
    public JTextField tfMerk = new JTextField();
    public JTextField tfCari = new JTextField();

    public JButton btnTambah = new JButton("Tambah");
    public JButton btnEdit = new JButton("Edit");
    public JButton btnHapus = new JButton("Hapus");
    public JButton btnCari = new JButton("Cari");

    public JTable table;

    public KendaraanView() {

        setTitle("Data Kendaraan");

        setSize(700,500);

        setLocationRelativeTo(null);

        setVisible(true);
    }
}
