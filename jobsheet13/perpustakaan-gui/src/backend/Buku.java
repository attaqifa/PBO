package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Buku {
    private static final String SELECT = "SELECT b.idbuku, b.judul, b.penerbit, b.penulis, "
            + "k.idkategori, k.nama, k.keterangan "
            + "FROM buku b JOIN kategori k ON b.idkategori = k.idkategori ";

    private int idbuku;
    private Kategori kategori = new Kategori();
    private String judul;
    private String penerbit;
    private String penulis;

    public Buku() {
    }

    public Buku(Kategori kategori, String judul, String penerbit, String penulis) {
        this.kategori = kategori;
        this.judul = judul;
        this.penerbit = penerbit;
        this.penulis = penulis;
    }

    public int getIdbuku() {
        return idbuku;
    }

    public void setIdbuku(int idbuku) {
        this.idbuku = idbuku;
    }

    public Kategori getKategori() {
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    private static Buku fromRow(ResultSet rs) throws SQLException {
        Kategori kategori = new Kategori(rs.getString("nama"), rs.getString("keterangan"));
        kategori.setIdkategori(rs.getInt("idkategori"));
        Buku data = new Buku(kategori, rs.getString("judul"), rs.getString("penerbit"),
                rs.getString("penulis"));
        data.idbuku = rs.getInt("idbuku");
        return data;
    }

    public Buku getById(int id) {
        String sql = SELECT + "WHERE b.idbuku = ?";
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return fromRow(rs);
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Gagal membaca buku.", ex);
        }
        return new Buku();
    }

    public ArrayList<Buku> getAll() {
        return query(SELECT + "ORDER BY b.idbuku");
    }

    public ArrayList<Buku> search(String keyword) {
        String sql = SELECT + "WHERE b.judul LIKE ? OR b.penerbit LIKE ? OR b.penulis LIKE ? ORDER BY b.idbuku";
        String like = "%" + keyword + "%";
        return query(sql, like, like, like);
    }

    private ArrayList<Buku> query(String sql, String... params) {
        ArrayList<Buku> data = new ArrayList<>();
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
            throw new RuntimeException("Gagal membaca buku.", ex);
        }
        return data;
    }

    public void save() {
        try (Connection con = DBHelper.getConnection()) {
            if (idbuku == 0) {
                String sql = "INSERT INTO buku (idkategori, judul, penerbit, penulis) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    isiNilai(ps);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            idbuku = keys.getInt(1);
                        }
                    }
                }
            } else {
                String sql = "UPDATE buku SET idkategori = ?, judul = ?, penerbit = ?, penulis = ? WHERE idbuku = ?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    isiNilai(ps);
                    ps.setInt(5, idbuku);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Gagal menyimpan buku.", ex);
        }
    }

    private void isiNilai(PreparedStatement ps) throws SQLException {
        ps.setInt(1, kategori.getIdkategori());
        ps.setString(2, judul);
        ps.setString(3, penerbit);
        ps.setString(4, penulis);
    }

    public void delete() {
        String sql = "DELETE FROM buku WHERE idbuku = ?";
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idbuku);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Gagal menghapus buku.", ex);
        }
    }
}
