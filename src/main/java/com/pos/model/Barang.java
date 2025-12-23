package com.pos.model;

public class Barang {
    public int id;
    public String nama;
    public double harga;
    public int stok;

    public Barang(int id, String nama, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }
}
