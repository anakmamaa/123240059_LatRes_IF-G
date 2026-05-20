/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author tataa
 */
public class kendaraan {

    int id;
    String plat_nomor;
    String jenis;
    String merk;

    public kendaraan(int id, String plat_nomor,
            String jenis, String merk) {

        this.id = id;
        this.plat_nomor = plat_nomor;
        this.jenis = jenis;
        this.merk = merk;
    }

    public int getId() {
        return id;
    }

    public String getPlat_nomor() {
        return plat_nomor;
    }

    public String getJenis() {
        return jenis;
    }

    public String getMerk() {
        return merk;
    }
}
