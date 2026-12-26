package view;

import dao.BarangDAO;
import model.Barang;
import thread.MuatBarangThread;
import thread.ProsesCrudTask;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * GUI utama Manajemen Inventaris Barang (Swing + Thread + MySQL DAO).
 */
public class InventarisFrame extends JFrame {

    private final BarangDAO dao = new BarangDAO();

    private final JTextField txtKode = new JTextField(14);
    private final JTextField txtNama = new JTextField(14);
    private final JComboBox<String> cbKategori = new JComboBox<>(new String[]{
        "Aksesoris", "Penyimpanan", "Kabel", "Elektronik", "Lainnya"
    });
    private final JTextField txtStok = new JTextField(14);
    private final JTextField txtHarga = new JTextField(14);

    private final JButton btnSimpan = new JButton("Simpan Baru");
    private final JButton btnUbah = new JButton("Ubah Data");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnReset = new JButton("Reset");
    private final JButton btnMuatUlang = new JButton("Muat Ulang");

    private final JLabel lblStatus = new JLabel("Siap.");
    private DefaultTableModel tableModel;
    private JTable tabelBarang;

    private int selectedId = 0;
    private int currentRequestId = 0;

    public InventarisFrame() {
        super("Manajemen Inventaris Barang - Thread & Database (PBO-12)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 520);
        setLocationRelativeTo(null);

        susunTampilan();
        muatDataDariDatabase();
    }

    private void susunTampilan() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(new Color(245, 247, 250));
        root.setBorder(new EmptyBorder(12, 14, 12, 14));
        setContentPane(root);

        // Header
        JPanel panelHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        panelHeader.setBackground(new Color(32, 78, 120));
        JLabel lblJudul = new JLabel("SISTEM INVENTARIS BARANG (CRUD + THREAD + MYSQL)");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblJudul.setForeground(Color.WHITE);
        panelHeader.add(lblJudul);
        root.add(panelHeader, BorderLayout.NORTH);

        // Form input (kiri)
        JPanel panelKiri = new JPanel(new BorderLayout(0, 10));
        panelKiri.setBackground(Color.WHITE);
        panelKiri.setPreferredSize(new Dimension(300, 0));
        panelKiri.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Form Data Barang"),
                new EmptyBorder(8, 10, 8, 10)
        ));

        JPanel panelForm = new JPanel(new GridLayout(5, 2, 6, 10));
        panelForm.setBackground(Color.WHITE);
        panelForm.add(new JLabel("Kode Barang:"));
        panelForm.add(txtKode);
        panelForm.add(new JLabel("Nama Barang:"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Kategori:"));
        panelForm.add(cbKategori);
        panelForm.add(new JLabel("Stok:"));
        panelForm.add(txtStok);
        panelForm.add(new JLabel("Harga (Rp):"));
        panelForm.add(txtHarga);
        panelKiri.add(panelForm, BorderLayout.NORTH);

        JPanel panelTombolCrud = new JPanel(new GridLayout(2, 2, 8, 8));
        panelTombolCrud.setBackground(Color.WHITE);
        aturTombol(btnSimpan, new Color(39, 134, 82));
        aturTombol(btnUbah, new Color(41, 128, 185));
        aturTombol(btnHapus, new Color(192, 57, 43));
        aturTombol(btnReset, new Color(127, 140, 141));

        panelTombolCrud.add(btnSimpan);
        panelTombolCrud.add(btnUbah);
        panelTombolCrud.add(btnHapus);
        panelTombolCrud.add(btnReset);
        panelKiri.add(panelTombolCrud, BorderLayout.SOUTH);

        root.add(panelKiri, BorderLayout.WEST);

        // Tabel data barang (tengah)
        JPanel panelTabel = new JPanel(new BorderLayout(6, 6));
        panelTabel.setBackground(Color.WHITE);
        panelTabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Daftar Barang di Database"),
                new EmptyBorder(6, 8, 6, 8)
        ));

        String[] kolom = {"ID", "Kode", "Nama Barang", "Kategori", "Stok", "Harga (Rp)"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelBarang = new JTable(tableModel);
        tabelBarang.setRowHeight(24);
        tabelBarang.getTableHeader().setReorderingAllowed(false);
        tabelBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelBarang.getColumnModel().getColumn(0).setPreferredWidth(35);
        tabelBarang.getColumnModel().getColumn(1).setPreferredWidth(75);
        tabelBarang.getColumnModel().getColumn(2).setPreferredWidth(185);
        tabelBarang.getColumnModel().getColumn(3).setPreferredWidth(90);
        tabelBarang.getColumnModel().getColumn(4).setPreferredWidth(45);
        tabelBarang.getColumnModel().getColumn(5).setPreferredWidth(85);
        tabelBarang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariBarisTerpilih();
            }
        });

        panelTabel.add(new JScrollPane(tabelBarang), BorderLayout.CENTER);
        root.add(panelTabel, BorderLayout.CENTER);

        // Footer: label status (termasuk "Saving...") + tombol muat ulang
        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBackground(new Color(245, 247, 250));

        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblStatus.setForeground(new Color(44, 62, 80));

        aturTombol(btnMuatUlang, new Color(52, 73, 94));
        panelBawah.add(lblStatus, BorderLayout.WEST);
        panelBawah.add(btnMuatUlang, BorderLayout.EAST);
        root.add(panelBawah, BorderLayout.SOUTH);

        // Event handling tombol CRUD
        btnSimpan.addActionListener(e -> simpanBarangBaru());
        btnUbah.addActionListener(e -> ubahBarangTerpilih());
        btnHapus.addActionListener(e -> hapusBarangTerpilih());
        btnReset.addActionListener(e -> resetForm());
        btnMuatUlang.addActionListener(e -> muatDataDariDatabase());
    }

    private void aturTombol(JButton btn, Color warna) {
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void setTombolAktif(boolean aktif) {
        btnSimpan.setEnabled(aktif);
        btnUbah.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
        btnMuatUlang.setEnabled(aktif);
    }

    private void muatDataDariDatabase() {
        final int requestId = ++currentRequestId;
        setTombolAktif(false);
        lblStatus.setText("Loading...");
        new MuatBarangThread(this, dao, requestId).start();
    }

    public void selesaiMuat(int requestId, List<Barang> daftar, String errorMsg) {
        if (requestId != currentRequestId) {
            return;
        }
        setTombolAktif(true);
        tableModel.setRowCount(0);

        if (errorMsg != null) {
            lblStatus.setText("Gagal memuat database: " + errorMsg);
            return;
        }

        for (Barang b : daftar) {
            tableModel.addRow(new Object[]{
                    b.getId(),
                    b.getKode(),
                    b.getNama(),
                    b.getKategori(),
                    b.getStok(),
                    String.format("%,d", b.getHarga())
            });
        }
        lblStatus.setText("Berhasil memuat " + daftar.size() + " data barang.");
    }

    private Barang bacaInputForm(int id) {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = (String) cbKategori.getSelectedItem();
        String stokStr = txtStok.getText().trim();
        String hargaStr = txtHarga.getText().trim().replace(".", "").replace(",", "");

        if (kode.isEmpty() || nama.isEmpty() || stokStr.isEmpty() || hargaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field form wajib diisi.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        try {
            int stok = Integer.parseInt(stokStr);
            long harga = Long.parseLong(hargaStr);
            if (stok < 0 || harga < 0) {
                JOptionPane.showMessageDialog(this, "Stok dan harga tidak boleh negatif.",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
                return null;
            }
            return new Barang(id, kode, nama, kategori, stok, harga);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Stok dan harga harus berupa angka valid.",
                    "Format Salah", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void simpanBarangBaru() {
        Barang b = bacaInputForm(0);
        if (b == null) {
            return;
        }
        setTombolAktif(false);
        lblStatus.setText("Saving...");
        new Thread(new ProsesCrudTask(this, dao, ProsesCrudTask.Operasi.CREATE, b)).start();
    }

    private void ubahBarangTerpilih() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih salah satu baris di tabel untuk diubah.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Barang b = bacaInputForm(selectedId);
        if (b == null) {
            return;
        }
        setTombolAktif(false);
        lblStatus.setText("Updating...");
        new Thread(new ProsesCrudTask(this, dao, ProsesCrudTask.Operasi.UPDATE, b)).start();
    }

    private void hapusBarangTerpilih() {
        if (selectedId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih salah satu baris di tabel untuk dihapus.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int konfirm = JOptionPane.showConfirmDialog(this,
                "Yakin menghapus barang \"" + txtNama.getText().trim() + "\"?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirm != JOptionPane.YES_OPTION) {
            return;
        }

        Barang target = new Barang(selectedId, txtKode.getText().trim(), txtNama.getText().trim(), "", 0, 0);
        setTombolAktif(false);
        lblStatus.setText("Deleting...");
        new Thread(new ProsesCrudTask(this, dao, ProsesCrudTask.Operasi.DELETE, target)).start();
    }

    public void selesaiOperasiCrud(boolean sukses, String pesan) {
        if (sukses) {
            resetForm();
            lblStatus.setText(pesan);
            JOptionPane.showMessageDialog(this, pesan, "Sukses", JOptionPane.INFORMATION_MESSAGE);
            muatDataDariDatabase();
        } else {
            setTombolAktif(true);
            lblStatus.setText(pesan);
            JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void isiFormDariBarisTerpilih() {
        int row = tabelBarang.getSelectedRow();
        if (row < 0) {
            return;
        }
        selectedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        txtKode.setText(tableModel.getValueAt(row, 1).toString());
        txtNama.setText(tableModel.getValueAt(row, 2).toString());
        cbKategori.setSelectedItem(tableModel.getValueAt(row, 3).toString());
        txtStok.setText(tableModel.getValueAt(row, 4).toString());
        txtHarga.setText(tableModel.getValueAt(row, 5).toString().replace(".", "").replace(",", ""));
    }

    private void resetForm() {
        selectedId = 0;
        txtKode.setText("");
        txtNama.setText("");
        cbKategori.setSelectedIndex(0);
        txtStok.setText("");
        txtHarga.setText("");
        tabelBarang.clearSelection();
    }
}
