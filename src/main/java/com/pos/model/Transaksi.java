package com.pos.model;

import java.util.ArrayList;
import java.util.List;

public class Transaksi {
    public List<Barang> items = new ArrayList<>();
    public double total = 0;

    public void tambah(Barang b) {
        items.add(b);
        total += b.harga;
    }
}
