package thread;

import dao.BarangDAO;
import model.Barang;
import view.InventarisFrame;

import javax.swing.SwingUtilities;
import java.sql.SQLException;

/**
 * Task background (Runnable) untuk menjalankan Create, Update, atau Delete ke database,
 * lalu mengembalikan pembaruan ke Event Dispatch Thread lewat SwingUtilities.invokeLater.
 */
public class ProsesCrudTask implements Runnable {

    public enum Operasi {
        CREATE, UPDATE, DELETE
    }

    private final InventarisFrame frame;
    private final BarangDAO dao;
    private final Operasi operasi;
    private final Barang barang;

    public ProsesCrudTask(InventarisFrame frame, BarangDAO dao, Operasi operasi, Barang barang) {
        this.frame = frame;
        this.dao = dao;
        this.operasi = operasi;
        this.barang = barang;
    }

    @Override
    public void run() {
        try {
            String pesanSukses;
            switch (operasi) {
                case CREATE:
                    dao.tambahBarang(barang);
                    pesanSukses = "Data barang \"" + barang.getNama() + "\" berhasil disimpan.";
                    break;
                case UPDATE:
                    dao.ubahBarang(barang);
                    pesanSukses = "Data barang \"" + barang.getNama() + "\" berhasil diperbarui.";
                    break;
                case DELETE:
                    dao.hapusBarang(barang.getId(), barang.getKode());
                    pesanSukses = "Data barang \"" + barang.getKode() + "\" berhasil dihapus.";
                    break;
                default:
                    pesanSukses = "Operasi selesai.";
            }
            SwingUtilities.invokeLater(() -> frame.selesaiOperasiCrud(true, pesanSukses));
        } catch (SQLException ex) {
            SwingUtilities.invokeLater(() ->
                    frame.selesaiOperasiCrud(false, "Operasi database gagal: " + ex.getMessage()));
        }
    }
}
