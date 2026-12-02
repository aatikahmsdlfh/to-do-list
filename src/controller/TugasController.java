/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import database.Koneksi;
import model.Tugas;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author thinkpad
 */
public class TugasController {
    Connection conn = Koneksi.getKoneksi();
    
public void simpan(Tugas t){

    try{

        String sql = "INSERT INTO tugas(id_matkul,judul,deskripsi,tanggal_diberikan,deadline,prioritas,status) VALUES(?,?,?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1,t.getIdMatkul());
        ps.setString(2,t.getJudul());
        ps.setString(3,t.getDeskripsi());
        ps.setDate(4,t.getTanggalDiberikan());
        ps.setDate(5,t.getDeadline());
        ps.setString(6,t.getPrioritas());
        ps.setString(7,t.getStatus());
        

        ps.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }

}
public List<Tugas> getAll(){

    List<Tugas> list = new ArrayList<>();

    try{

        Statement st = conn.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM tugas");

        while(rs.next()){

            Tugas t = new Tugas();

            t.setIdTugas(rs.getInt("id_tugas"));
            t.setIdMatkul(rs.getInt("id_matkul"));
            t.setJudul(rs.getString("judul"));
            t.setDeskripsi(rs.getString("deskripsi"));
            t.setTanggalDiberikan(rs.getDate("tanggal_diberikan"));
            t.setDeadline(rs.getDate("deadline"));
            t.setPrioritas(rs.getString("prioritas"));
            t.setStatus(rs.getString("status"));

            list.add(t);

        }

    }catch(Exception e){
        e.printStackTrace();
    }

    return list;

}
public void delete(int id){

    try{

        PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM tugas WHERE id_tugas=?");

        ps.setInt(1,id);
        ps.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }

}
public void update(Tugas t){

    try{

        String sql="UPDATE tugas SET id_matkul=?,judul=?,deskripsi=?,tanggal_diberikan=?,deadline=?,prioritas=?,status=? WHERE id_tugas=?";

        PreparedStatement ps=conn.prepareStatement(sql);

        ps.setInt(1,t.getIdMatkul());
        ps.setString(2,t.getJudul());
        ps.setString(3,t.getDeskripsi());
        ps.setDate(4,t.getTanggalDiberikan());
        ps.setDate(5,t.getDeadline());
        ps.setString(6,t.getPrioritas());
        ps.setString(7,t.getStatus());
        ps.setInt(8,t.getIdTugas());

        ps.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }

}
public List<Tugas> search(String keyword){

    List<Tugas> list = new ArrayList<>();

    try{

        String sql="SELECT * FROM tugas WHERE judul LIKE ?";

        PreparedStatement ps=conn.prepareStatement(sql);

        ps.setString(1,"%"+keyword+"%");

        ResultSet rs=ps.executeQuery();

        while(rs.next()){

            Tugas t=new Tugas();

            t.setIdTugas(rs.getInt("id_tugas"));
            t.setIdMatkul(rs.getInt("id_matkul"));
            t.setJudul(rs.getString("judul"));
            t.setDeskripsi(rs.getString("deskripsi"));
            t.setTanggalDiberikan(rs.getDate("tanggal_diberikan"));
            t.setDeadline(rs.getDate("deadline"));
            t.setPrioritas(rs.getString("prioritas"));
            t.setStatus(rs.getString("status"));
           
            list.add(t);

        }

    }catch(Exception e){
        e.printStackTrace();
    }

    return list;

}
/**
 * Menampilkan hasil pencarian tugas (berdasarkan judul) di tabel,
 * dengan format kolom yang sama seperti tampilData()/tampilDataFilter(),
 * termasuk menampilkan NAMA mata kuliah (bukan ID mata kuliah).
 */
public void tampilDataSearch(JTable table, String keyword) {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Judul");
    model.addColumn("Mata Kuliah");
    model.addColumn("Deadline");
    model.addColumn("Prioritas");
    model.addColumn("Status");
    model.addColumn("Deskripsi");

    try {

        String sql = "SELECT t.id_tugas, t.judul, m.nama_matkul, t.deadline, " +
                "t.prioritas, t.status, t.deskripsi " +
                "FROM tugas t JOIN matakuliah m ON t.id_matkul = m.id_matkul " +
                "WHERE t.judul LIKE ? ORDER BY t.deadline ASC";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getInt("id_tugas"),
                rs.getString("judul"),
                rs.getString("nama_matkul"),
                rs.getDate("deadline"),
                rs.getString("prioritas"),
                rs.getString("status"),
                rs.getString("deskripsi")
            });

        }

        table.setModel(model);
        aturLebarKolomTugas(table);

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}

/**
 * Mengatur lebar kolom tabel Tugas: kolom ID dibuat kecil (karena cuma
 * angka referensi internal), kolom lain diberi porsi lebih besar.
 * Menggunakan setPreferredWidth saja (bukan setMinWidth/setMaxWidth),
 * jadi user tetap bisa menarik/menggeser border kolom untuk mengubah
 * ukurannya secara manual kalau mau.
 */
private void aturLebarKolomTugas(JTable table) {

    if (table.getColumnModel().getColumnCount() < 7) {
        return;
    }

    table.getColumnModel().getColumn(0).setPreferredWidth(40);   // ID
    table.getColumnModel().getColumn(0).setMaxWidth(60);         // ID: dibatasi maksimal juga, cukup kecil
    table.getColumnModel().getColumn(1).setPreferredWidth(150);  // Judul
    table.getColumnModel().getColumn(2).setPreferredWidth(160);  // Mata Kuliah
    table.getColumnModel().getColumn(3).setPreferredWidth(90);   // Deadline
    table.getColumnModel().getColumn(4).setPreferredWidth(80);   // Prioritas
    table.getColumnModel().getColumn(5).setPreferredWidth(80);   // Status
    table.getColumnModel().getColumn(6).setPreferredWidth(250);  // Deskripsi
}

public void tampilData(JTable table) {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Judul");
    model.addColumn("Mata Kuliah");
    model.addColumn("Deadline");
    model.addColumn("Prioritas");
    model.addColumn("Status");
    model.addColumn("Deskripsi");

    try {

       String sql = "SELECT t.id_tugas, t.judul, m.nama_matkul, t.deadline, " +
             "t.prioritas, t.status, t.deskripsi " +
             "FROM tugas t JOIN matakuliah m ON t.id_matkul = m.id_matkul " +
             "ORDER BY t.deadline ASC";

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        int no = 1;

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getInt("id_tugas"),
                rs.getString("judul"),
                rs.getString("nama_matkul"),
                rs.getDate("deadline"),
                rs.getString("prioritas"),
                rs.getString("status"),
                rs.getString("deskripsi")
            });

        }

        table.setModel(model);
        aturLebarKolomTugas(table);
        
        System.out.println("Jumlah data = " + model.getRowCount());

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}

/**
 * Menampilkan data tugas dengan filter mata kuliah, filter status,
 * dan urutan deadline sesuai pilihan combo box di FormTugas.
 */
public void tampilDataFilter(JTable table, String filterMatkul, String filterStatus, String urutan) {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Judul");
    model.addColumn("Mata Kuliah");
    model.addColumn("Deadline");
    model.addColumn("Prioritas");
    model.addColumn("Status");
    model.addColumn("Deskripsi");

    try {

        StringBuilder sql = new StringBuilder(
            "SELECT t.id_tugas, t.judul, m.nama_matkul, t.deadline, " +
            "t.prioritas, t.status, t.deskripsi " +
            "FROM tugas t JOIN matakuliah m ON t.id_matkul = m.id_matkul WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (filterMatkul != null && !filterMatkul.equals("Semua")) {
            sql.append(" AND m.nama_matkul = ?");
            params.add(filterMatkul);
        }

        if (filterStatus != null && !filterStatus.equals("Semua")) {
            sql.append(" AND t.status = ?");
            params.add(filterStatus);
        }

        if ("Deadline Terjauh".equals(urutan)) {
            sql.append(" ORDER BY t.deadline DESC");
        } else {
            sql.append(" ORDER BY t.deadline ASC");
        }

        PreparedStatement ps = conn.prepareStatement(sql.toString());

        for (int i = 0; i < params.size(); i++) {
            ps.setString(i + 1, params.get(i));
        }

        ResultSet rs = ps.executeQuery();

        int no = 1;

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getInt("id_tugas"),
                rs.getString("judul"),
                rs.getString("nama_matkul"),
                rs.getDate("deadline"),
                rs.getString("prioritas"),
                rs.getString("status"),
                rs.getString("deskripsi")
            });

        }

        table.setModel(model);
        aturLebarKolomTugas(table);

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
}
