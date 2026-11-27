package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Kategori {
    private static final String SELECT = "SELECT idkategori, nama, keterangan FROM kategori ";

    private int idkategori;
    private String nama;
    private String keterangan;

    public Kategori() {
    }

    public Kategori(String nama, String keterangan) {
        this.nama = nama;
        this.keterangan = keterangan;
    }

    public int getIdkategori() {
        return idkategori;
    }

    public void setIdkategori(int idkategori) {
        this.idkategori = idkategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Dipakai JComboBox untuk mencocokkan item yang terpilih (dua kategori sama bila id-nya sama).
    @Override
    public boolean equals(Object obj) {
        return obj instanceof Kategori k && k.idkategori == idkategori;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idkategori);
    }

    private static Kategori fromRow(ResultSet rs) throws SQLException {
        Kategori data = new Kategori(rs.getString("nama"), rs.getString("keterangan"));
        data.idkategori = rs.getInt("idkategori");
        return data;
    }

    public Kategori getById(int id) {
        String sql = SELECT + "WHERE idkategori = ?";
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return fromRow(rs);
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Gagal membaca kategori.", ex);
        }
        return new Kategori();
    }

    public ArrayList<Kategori> getAll() {
        return query(SELECT + "ORDER BY idkategori");
    }

    public ArrayList<Kategori> search(String keyword) {
        String sql = SELECT + "WHERE nama LIKE ? OR keterangan LIKE ? ORDER BY idkategori";
        String like = "%" + keyword + "%";
        return query(sql, like, like);
    }

    private ArrayList<Kategori> query(String sql, String... params) {
        ArrayList<Kategori> data = new ArrayList<>();
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    data.add(fromRow(rs));
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Gagal membaca kategori.", ex);
        }
        return data;
    }

    public void save() {
        try (Connection con = DBHelper.getConnection()) {
            if (idkategori == 0) {
                String sql = "INSERT INTO kategori (nama, keterangan) VALUES (?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    isiNilai(ps);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            idkategori = keys.getInt(1);
                        }
                    }
                }
            } else {
                String sql = "UPDATE kategori SET nama = ?, keterangan = ? WHERE idkategori = ?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    isiNilai(ps);
                    ps.setInt(3, idkategori);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Gagal menyimpan kategori.", ex);
        }
    }

    private void isiNilai(PreparedStatement ps) throws SQLException {
        ps.setString(1, nama);
        ps.setString(2, keterangan);
    }

    public void delete() {
        String sql = "DELETE FROM kategori WHERE idkategori = ?";
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idkategori);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Gagal menghapus kategori.", ex);
        }
    }

    @Override
    public String toString() {
        return nama;
    }
}
