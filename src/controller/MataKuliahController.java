package controller;

import database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.MataKuliah;
import javax.swing.JComboBox;

public class MataKuliahController {

    private Connection conn = Koneksi.getKoneksi();

    // Tampilkan Data
public void tampilData(JTable table) {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("No");
    model.addColumn("ID");
    model.addColumn("Mata Kuliah");
    model.addColumn("Dosen");

    try {

        String sql = "SELECT * FROM matakuliah";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        int no = 1;

        while (rs.next()) {

            model.addRow(new Object[]{
                no++,
                rs.getInt("id_matkul"),
                rs.getString("nama_matkul"),
                rs.getString("dosen")
            });

        }

        table.setModel(model);

// Atur lebar kolom
table.getColumnModel().getColumn(0).setMinWidth(40);
table.getColumnModel().getColumn(0).setMaxWidth(40);

table.getColumnModel().getColumn(1).setMinWidth(50);
table.getColumnModel().getColumn(1).setMaxWidth(50);

// Kolom No
table.getColumnModel().getColumn(0).setMinWidth(40);
table.getColumnModel().getColumn(0).setMaxWidth(40);

// Sembunyikan kolom ID
table.getColumnModel().getColumn(1).setMinWidth(0);
table.getColumnModel().getColumn(1).setMaxWidth(0);
table.getColumnModel().getColumn(1).setPreferredWidth(0);
        
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
    // Simpan
    public void simpan(MataKuliah mk) {

        try {

            String sql = "INSERT INTO matakuliah(nama_matkul,dosen) VALUES (?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, mk.getNamaMatkul());
            ps.setString(2, mk.getDosen());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // Edit
    public void edit(MataKuliah mk) {

        try {

            String sql = "UPDATE matakuliah SET nama_matkul=?, dosen=? WHERE id_matkul=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, mk.getNamaMatkul());
            ps.setString(2, mk.getDosen());
            ps.setInt(3, mk.getIdMatkul());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // Hapus
    public void hapus(int id) {

        try {

            String sql = "DELETE FROM matakuliah WHERE id_matkul=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // Cari
    public void cari(String keyword, JTable table) {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("No");
    model.addColumn("ID");
    model.addColumn("Mata Kuliah");
    model.addColumn("Dosen");

    try {

        String sql = "SELECT * FROM matakuliah WHERE nama_matkul LIKE ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        int no = 1;

        while (rs.next()) {

            model.addRow(new Object[]{
                no++,
                rs.getInt("id_matkul"),
                rs.getString("nama_matkul"),
                rs.getString("dosen")
            });

        }

        table.setModel(model);

        table.getColumnModel().getColumn(1).setMinWidth(0);
        table.getColumnModel().getColumn(1).setMaxWidth(0);
        table.getColumnModel().getColumn(1).setPreferredWidth(0);

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
    
    public void tampilCombo(JComboBox<String> combo) {

    try {

        combo.removeAllItems();
        combo.addItem("Pilih Mata Kuliah");

        String sql = "SELECT * FROM matakuliah ORDER BY nama_matkul";

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            combo.addItem(rs.getString("nama_matkul"));

        }

    } catch (Exception e) {

        System.out.println(e.getMessage());

    }

}
    // Isi combo box filter (item pertama "Semua", bukan "Pilih Mata Kuliah")
    public void tampilComboFilter(JComboBox<String> combo) {

    try {

        combo.removeAllItems();
        combo.addItem("Semua");

        String sql = "SELECT * FROM matakuliah ORDER BY nama_matkul";

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            combo.addItem(rs.getString("nama_matkul"));

        }

    } catch (Exception e) {

        System.out.println(e.getMessage());

    }

}

    public int getIdMatkul(String namaMatkul) {

    int id = 0;

    try {

        String sql = "SELECT id_matkul FROM matakuliah WHERE nama_matkul=?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, namaMatkul);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            id = rs.getInt("id_matkul");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

    return id;
}
    
}