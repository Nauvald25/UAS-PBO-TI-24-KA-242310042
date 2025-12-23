package com.pos.ui;

import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;
import com.pos.service.*;

public class AdminMemberFrame extends JFrame {

    DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID","RFID","Nama","Poin"},0);

    public AdminMemberFrame(){
        setTitle("KELOLA MEMBER");
        setSize(500,300);
        setLocationRelativeTo(null);

        JTable table = new JTable(model);
        load();

        JButton tambah = new JButton("Tambah Member");
        tambah.addActionListener(e -> tambah());

        add(new JScrollPane(table));
        add(tambah,"South");
        setVisible(true);
    }

    void load(){
        try {
            model.setRowCount(0);
            ResultSet rs = MemberService.all();
            while(rs.next()){
                model.addRow(new Object[]{
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getInt(4)
                });
            }
        } catch(Exception e){}
    }

    void tambah(){
        try {
            MemberService.tambah(
                JOptionPane.showInputDialog("RFID Member"),
                JOptionPane.showInputDialog("Nama Member")
            );
            load();
        } catch(Exception e){}
    }
}
