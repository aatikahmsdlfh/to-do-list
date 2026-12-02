/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author Asus
 */
public class DashboardController {
     private Connection conn;

    public DashboardController() {
        conn = Koneksi.getKoneksi();
    }
public int getTotalMatkul() {
    int total = 0;

    try {
        String sql = "SELECT COUNT(*) FROM matakuliah";
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            total = rs.getInt(1);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return total;
}
public int getTotalTugas() {
    int total = 0;

    try {
        String sql = "SELECT COUNT(*) FROM tugas";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            total = rs.getInt(1);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return total;
}
public ResultSet getDeadlineTerdekat() {
    try {
        String sql = "SELECT judul, deadline, status, prioritas "
                   + "FROM tugas "
                   + "ORDER BY CASE WHEN status = 'Selesai' THEN 1 ELSE 0 END, deadline ASC "
                   + "LIMIT 4";

        PreparedStatement ps = conn.prepareStatement(sql);
        return ps.executeQuery();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}
}
