import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

/**
 * Tugas PBO-11: Graphical User Interface & Event Listener
 * Menerapkan 5 komponen utama GUI Swing:
 * 1. Top-level Container  : JFrame, JOptionPane
 * 2. Intermediate Container: JPanel, JScrollPane
 * 3. Atomic Component      : JLabel, JTextField, JComboBox, JButton, JTextArea
 * 4. Layout Classes        : BorderLayout, GridLayout, FlowLayout
 * 5. Event Listener        : ActionListener (interface), MouseAdapter & KeyAdapter (adapter class)
 */
public class KalkulatorDiskonGUI extends JFrame implements ActionListener {

    private final JTextField txtNamaBarang = new JTextField(15);
    private final JTextField txtHarga = new JTextField(15);
    private final JTextField txtJumlah = new JTextField(15);
    private final JComboBox<String> cbKategori = new JComboBox<>(new String[]{
        "Umum (Diskon 0%)",
        "Mahasiswa (Diskon 10%)",
        "Member VIP (Diskon 20%)"
    });

    private final JButton btnHitung = new JButton("Hitung & Simpan");
    private final JButton btnReset = new JButton("Reset");
    private final JLabel lblStatus = new JLabel("Isi data belanja lalu tekan Hitung (atau Enter pada kolom Jumlah).");
    private final JTextArea areaHasil = new JTextArea();

    private final Color warnaHeader = new Color(30, 64, 115);
    private final Color warnaLatar = new Color(244, 247, 250);
    private final Color warnaHitung = new Color(39, 134, 82);
    private final Color warnaHitungHover = new Color(29, 107, 64);
    private final Color warnaReset = new Color(185, 56, 56);
    private final Color warnaResetHover = new Color(148, 40, 40);

    public KalkulatorDiskonGUI() {
        super("Kalkulator Belanja & Diskon (PBO-11)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(780, 440);
        setLocationRelativeTo(null);

        // Layout 1: BorderLayout sebagai layout utama content pane
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(warnaLatar);
        root.setBorder(new EmptyBorder(12, 14, 12, 14));
        setContentPane(root);

        // Layout 2: FlowLayout pada panel header
        JPanel panelHeader = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 12));
        panelHeader.setBackground(warnaHeader);
        JLabel lblJudul = new JLabel("KALKULATOR BELANJA & DISKON TOKO");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);
        panelHeader.add(lblJudul);
        root.add(panelHeader, BorderLayout.NORTH);

        // Layout 3: GridLayout untuk form input barang (kiri)
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 8, 12));
        panelInput.setBackground(Color.WHITE);
        panelInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Input Data Pembelian"),
                new EmptyBorder(10, 12, 10, 12)
        ));

        panelInput.add(new JLabel("Nama Barang:"));
        panelInput.add(txtNamaBarang);
        panelInput.add(new JLabel("Harga Satuan (Rp):"));
        panelInput.add(txtHarga);
        panelInput.add(new JLabel("Jumlah Beli:"));
        panelInput.add(txtJumlah);
        panelInput.add(new JLabel("Kategori Pembeli:"));
        panelInput.add(cbKategori);

        root.add(panelInput, BorderLayout.WEST);

        // Panel hasil transaksi di tengah (BorderLayout + JScrollPane)
        JPanel panelHasil = new JPanel(new BorderLayout(6, 6));
        panelHasil.setBackground(Color.WHITE);
        panelHasil.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Ringkasan Perhitungan"),
                new EmptyBorder(8, 10, 8, 10)
        ));

        areaHasil.setEditable(false);
        areaHasil.setLineWrap(true);
        areaHasil.setWrapStyleWord(true);
        areaHasil.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollHasil = new JScrollPane(areaHasil);
        lblStatus.setFont(new Font("SansSerif", Font.ITALIC, 11));
        lblStatus.setForeground(new Color(80, 95, 110));

        panelHasil.add(scrollHasil, BorderLayout.CENTER);
        panelHasil.add(lblStatus, BorderLayout.SOUTH);
        root.add(panelHasil, BorderLayout.CENTER);

        // Panel tombol bawah (FlowLayout)
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        panelTombol.setBackground(warnaLatar);

        aturTombol(btnHitung, warnaHitung);
        aturTombol(btnReset, warnaReset);
        panelTombol.add(btnReset);
        panelTombol.add(btnHitung);
        root.add(panelTombol, BorderLayout.SOUTH);

        // Event Listener 1 (Interface): ActionListener
        btnHitung.addActionListener(this);
        btnReset.addActionListener(this);
        cbKategori.addActionListener(this);

        // Event Listener 2 (Adapter Class): MouseAdapter untuk efek hover tombol
        btnHitung.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnHitung.setBackground(warnaHitungHover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnHitung.setBackground(warnaHitung);
            }
        });

        btnReset.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnReset.setBackground(warnaResetHover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnReset.setBackground(warnaReset);
            }
        });

        // Event Listener 3 (Adapter Class): KeyAdapter agar tekan Enter langsung menghitung
        txtJumlah.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    hitungTotal(true);
                }
            }
        });
    }

    private void aturTombol(JButton btn, Color warna) {
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void hitungTotal(boolean tampilkanPopupJikaKosong) {
        String nama = txtNamaBarang.getText().trim();
        String hargaStr = txtHarga.getText().trim();
        String jumlahStr = txtJumlah.getText().trim();

        if (nama.isEmpty() || hargaStr.isEmpty() || jumlahStr.isEmpty()) {
            if (tampilkanPopupJikaKosong) {
                JOptionPane.showMessageDialog(this,
                        "Nama barang, harga satuan, dan jumlah beli wajib diisi.",
                        "Input Belum Lengkap", JOptionPane.WARNING_MESSAGE);
            }
            return;
        }

        try {
            long harga = Long.parseLong(hargaStr);
            int jumlah = Integer.parseInt(jumlahStr);
            if (harga <= 0 || jumlah <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Harga dan jumlah harus bernilai lebih dari 0.",
                        "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int indexKategori = cbKategori.getSelectedIndex();
            int persenDiskon = (indexKategori == 1) ? 10 : (indexKategori == 2 ? 20 : 0);

            long subtotal = harga * jumlah;
            long potongan = subtotal * persenDiskon / 100;
            long totalBayar = subtotal - potongan;

            String entri = String.format(
                    "Barang   : %s%nKategori : %s%nSubtotal : %d x Rp %,d = Rp %,d%nDiskon   : %d%% (-Rp %,d)%nTotal    : Rp %,d%n----------------------------------%n",
                    nama, cbKategori.getSelectedItem(), jumlah, harga, subtotal, persenDiskon, potongan, totalBayar
            );
            areaHasil.append(entri);
            lblStatus.setText("Berhasil menghitung total untuk " + nama + ".");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Harga dan jumlah harus berupa angka bulat yang valid.",
                    "Format Angka Salah", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtNamaBarang.setText("");
        txtHarga.setText("");
        txtJumlah.setText("");
        cbKategori.setSelectedIndex(0);
        areaHasil.setText("");
        lblStatus.setText("Form berhasil direset.");
        txtNamaBarang.requestFocus();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnHitung) {
            hitungTotal(true);
        } else if (e.getSource() == btnReset) {
            resetForm();
        } else if (e.getSource() == cbKategori) {
            lblStatus.setText("Kategori diubah ke: " + cbKategori.getSelectedItem());
            hitungTotal(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KalkulatorDiskonGUI().setVisible(true));
    }
}
