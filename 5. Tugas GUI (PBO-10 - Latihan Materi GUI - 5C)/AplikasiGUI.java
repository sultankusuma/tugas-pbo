import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Mengimplementasikan 2 interface event handling: ActionListener dan MouseListener
public class AplikasiGUI implements ActionListener, MouseListener {
    
    // Deklarasi Komponen
    JFrame frame;
    JPanel topPanel, centerPanel, bottomPanel;
    JLabel lblTitle, lblName, lblResult;
    JTextField txtName;
    JButton btnSubmit;

    public AplikasiGUI() {
        // 1. Top Level Container
        frame = new JFrame("Aplikasi GUI PBO");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);

        // 4. Layout Manager (Menggunakan BorderLayout untuk frame utama)
        frame.setLayout(new BorderLayout());

        // 2. Intermediate Component (JPanel)
        topPanel = new JPanel();
        centerPanel = new JPanel();
        bottomPanel = new JPanel();

        // 4. Layout Manager (Menggunakan FlowLayout bawaan JPanel dan GridLayout)
        centerPanel.setLayout(new GridLayout(2, 1, 10, 10)); 

        // 3. Atomic Component
        lblTitle = new JLabel("Form Interaktif Mahasiswa");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        
        lblName = new JLabel("Masukkan Nama:");
        txtName = new JTextField(15);
        btnSubmit = new JButton("Kirim");
        
        lblResult = new JLabel("Hasil akan tampil di sini");
        lblResult.setForeground(Color.BLUE);

        // 5. Event Handling (Mendaftarkan komponen ke listener)
        btnSubmit.addActionListener(this); // Interface 1
        btnSubmit.addMouseListener(this);  // Interface 2

        // Menyusun Komponen
        topPanel.add(lblTitle);
        
        JPanel inputPanel = new JPanel(); // Intermediate component tambahan
        inputPanel.add(lblName);
        inputPanel.add(txtName);
        
        centerPanel.add(inputPanel);
        centerPanel.add(btnSubmit);

        bottomPanel.add(lblResult);

        // Menambahkan panel ke Top Level Container
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // --- Implementasi ActionListener (Interface ke-1) ---
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            String nama = txtName.getText();
            if(nama.isEmpty()) {
                lblResult.setText("Nama tidak boleh kosong!");
            } else {
                lblResult.setText("Halo, " + nama + "! Selamat belajar GUI.");
            }
        }
    }

    // --- Implementasi MouseListener (Interface ke-2) ---
    @Override
    public void mouseEntered(MouseEvent e) {
        // Mengubah warna tombol saat mouse berada di atas tombol (hover)
        if (e.getSource() == btnSubmit) {
            btnSubmit.setBackground(Color.CYAN);
        }
    }
    
    @Override
    public void mouseExited(MouseEvent e) {
        // Mengembalikan warna tombol saat mouse meninggalkan tombol
        if (e.getSource() == btnSubmit) {
            btnSubmit.setBackground(UIManager.getColor("control"));
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {}
    
    @Override
    public void mousePressed(MouseEvent e) {}
    
    @Override
    public void mouseReleased(MouseEvent e) {}

    public static void main(String[] args) {
        // Menjalankan GUI
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AplikasiGUI();
            }
        });
    }
}