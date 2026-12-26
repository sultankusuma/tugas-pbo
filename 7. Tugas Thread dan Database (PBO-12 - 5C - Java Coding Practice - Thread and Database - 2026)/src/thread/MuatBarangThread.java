package thread;

import dao.BarangDAO;
import model.Barang;
import view.InventarisFrame;

import javax.swing.SwingUtilities;
import java.sql.SQLException;
import java.util.List;

/**
 * Thread background untuk membaca seluruh data barang dari database tanpa memblokir GUI.
 */
public class MuatBarangThread extends Thread {
    private final InventarisFrame frame;
    private final BarangDAO dao;
    private final int requestId;

    public MuatBarangThread(InventarisFrame frame, BarangDAO dao, int requestId) {
        this.frame = frame;
        this.dao = dao;
        this.requestId = requestId;
    }

    @Override
    public void run() {
        try {
            List<Barang> daftar = dao.ambilSemua();
            SwingUtilities.invokeLater(() -> frame.selesaiMuat(requestId, daftar, null));
        } catch (SQLException ex) {
            SwingUtilities.invokeLater(() -> frame.selesaiMuat(requestId, null, ex.getMessage()));
        }
    }
}
