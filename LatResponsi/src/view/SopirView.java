/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*; 
/**
 *
 * @author tataa
 */
public class SopirView extends JFrame {
    
    public JTextField tfNama = new JTextField();
    public JTextField tfSim = new JTextField();
    public JTextField tfHp = new JTextField();
    public JTextField tfCari = new JTextField();

    public JButton btnTambah = new JButton("Tambah");
    public JButton btnEdit = new JButton("Edit");
    public JButton btnHapus = new JButton("Hapus");
    public JButton btnCari = new JButton("Cari");

    public JTable table;

    public DefaultTableModel model;
    

    

    public SopirView() {

        setTitle("Data Sopir");

        setSize(700,500);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel atas = new JPanel(new GridLayout(4,2));

        atas.add(new JLabel("Nama"));
        atas.add(tfNama);

        atas.add(new JLabel("No SIM"));
        atas.add(tfSim);

        atas.add(new JLabel("No HP"));
        atas.add(tfHp);

        atas.add(btnTambah);
        atas.add(btnEdit);

        add(atas, BorderLayout.NORTH);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("No SIM");
        model.addColumn("No HP");

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bawah = new JPanel(new GridLayout(1,3));

        bawah.add(tfCari);
        bawah.add(btnCari);
        bawah.add(btnHapus);

        add(bawah, BorderLayout.SOUTH);

        setVisible(true);
    }
}
