/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.koneksi;
import view.SopirView;

import javax.swing.*;
import java.sql.*;

/**
 *
 * @author tataa
 */

public class SopirController {

    SopirView view;

    public SopirController(SopirView view) {

        this.view = view;

        tampilData();

        view.btnTambah.addActionListener(e -> tambah());

        view.btnEdit.addActionListener(e -> edit());

        view.btnHapus.addActionListener(e -> hapus());

        view.btnCari.addActionListener(e -> cari());

        view.table.getSelectionModel().addListSelectionListener(e -> pilihData());
    }

    public void tampilData() {

        try {

            view.model.setRowCount(0);

            Connection con = new koneksi().getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM sopir");

            while(rs.next()) {

                Object[] data = {

                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("no_sim"),
                        rs.getString("no_hp")
                };

                view.model.addRow(data);
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void tambah() {

        try {

            Connection con = new koneksi().getConnection();

            String query =
                    "INSERT INTO sopir VALUES(NULL,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, view.tfNama.getText());
            ps.setString(2, view.tfSim.getText());
            ps.setString(3, view.tfHp.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Data Berhasil Ditambah");

            tampilData();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void edit() {

        try {

            int baris = view.table.getSelectedRow();

            int id = Integer.parseInt(
                    view.model.getValueAt(baris,0).toString()
            );

            Connection con = new koneksi().getConnection();

            String query =
                    "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, view.tfNama.getText());
            ps.setString(2, view.tfSim.getText());
            ps.setString(3, view.tfHp.getText());
            ps.setInt(4,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Data Berhasil Diubah");

            tampilData();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void hapus() {

        try {

            int baris = view.table.getSelectedRow();

            int id = Integer.parseInt(
                    view.model.getValueAt(baris,0).toString()
            );

            Connection con = new koneksi().getConnection();

            String query =
                    "DELETE FROM sopir WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Data Berhasil Dihapus");

            tampilData();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void cari() {

        try {

            view.model.setRowCount(0);

            Connection con = new koneksi().getConnection();

            String query =
                    "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1,"%" + view.tfCari.getText() + "%");
            ps.setString(2,"%" + view.tfCari.getText() + "%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Object[] data = {

                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("no_sim"),
                        rs.getString("no_hp")
                };

                view.model.addRow(data);
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void pilihData() {

        int baris = view.table.getSelectedRow();

        view.tfNama.setText(
                view.model.getValueAt(baris,1).toString()
        );

        view.tfSim.setText(
                view.model.getValueAt(baris,2).toString()
        );

        view.tfHp.setText(
                view.model.getValueAt(baris,3).toString()
        );
    }
}
