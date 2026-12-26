package dao;

import database.KoneksiDB;
import model.Barang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) untuk operasi CRUD tabel barang disertai transaksi log.
 */
public class BarangDAO {

    public List<Barang> ambilSemua() throws SQLException {
        String sql = "SELECT id, kode, nama, kategori, stok, harga FROM barang ORDER BY id DESC";
        List<Barang> daftar = new ArrayList<>();

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Barang b = new Barang(
                        rs.getInt("id"),
                        rs.getString("kode"),
                        rs.getString("nama"),
                        rs.getString("kategori"),
                        rs.getInt("stok"),
                        rs.getLong("harga")
                );
                daftar.add(b);
            }
        }
        return daftar;
    }

    public void tambahBarang(Barang b) throws SQLException {
        String sqlInsert = "INSERT INTO barang (kode, nama, kategori, stok, harga) VALUES (?, ?, ?, ?, ?)";
        String sqlLog = "INSERT INTO log_transaksi (kode_barang, aksi, keterangan) VALUES (?, 'CREATE', ?)";

        try (Connection conn = KoneksiDB.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                    ps.setString(1, b.getKode());
                    ps.setString(2, b.getNama());
                    ps.setString(3, b.getKategori());
                    ps.setInt(4, b.getStok());
                    ps.setLong(5, b.getHarga());
                    ps.executeUpdate();
                }

                try (PreparedStatement psLog = conn.prepareStatement(sqlLog)) {
                    psLog.setString(1, b.getKode());
                    psLog.setString(2, "Tambah barang: " + b.getNama() + " (stok " + b.getStok() + ")");
                    psLog.executeUpdate();
                }

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void ubahBarang(Barang b) throws SQLException {
        String sqlUpdate = "UPDATE barang SET kode = ?, nama = ?, kategori = ?, stok = ?, harga = ? WHERE id = ?";
        String sqlLog = "INSERT INTO log_transaksi (kode_barang, aksi, keterangan) VALUES (?, 'UPDATE', ?)";

        try (Connection conn = KoneksiDB.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int affected;
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                    ps.setString(1, b.getKode());
                    ps.setString(2, b.getNama());
                    ps.setString(3, b.getKategori());
                    ps.setInt(4, b.getStok());
                    ps.setLong(5, b.getHarga());
                    ps.setInt(6, b.getId());
                    affected = ps.executeUpdate();
                }

                if (affected == 0) {
                    throw new SQLException("Data barang dengan ID " + b.getId() + " tidak ditemukan.");
                }

                try (PreparedStatement psLog = conn.prepareStatement(sqlLog)) {
                    psLog.setString(1, b.getKode());
                    psLog.setString(2, "Ubah data barang ID " + b.getId() + ": " + b.getNama());
                    psLog.executeUpdate();
                }

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void hapusBarang(int id, String kode) throws SQLException {
        String sqlDelete = "DELETE FROM barang WHERE id = ?";
        String sqlLog = "INSERT INTO log_transaksi (kode_barang, aksi, keterangan) VALUES (?, 'DELETE', ?)";

        try (Connection conn = KoneksiDB.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int affected;
                try (PreparedStatement ps = conn.prepareStatement(sqlDelete)) {
                    ps.setInt(1, id);
                    affected = ps.executeUpdate();
                }

                if (affected == 0) {
                    throw new SQLException("Data barang dengan ID " + id + " tidak ditemukan.");
                }

                try (PreparedStatement psLog = conn.prepareStatement(sqlLog)) {
                    psLog.setString(1, kode);
                    psLog.setString(2, "Hapus barang ID " + id);
                    psLog.executeUpdate();
                }

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}
