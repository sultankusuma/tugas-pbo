# Latihan / Eksplorasi Materi GUI & Event Listener — Kalkulator Belanja & Diskon

Tugas **PBO-11 (Kelas 5C)**: aplikasi GUI desktop berbasis Java Swing (`KalkulatorDiskonGUI.java`) untuk menghitung total belanja dan potongan diskon berdasarkan kategori pembeli.

## Identitas
- **NIM**: F1D02310139
- **Nama**: Sultan Kusuma Jaya
- **Kelas**: 5C

## Informasi 5 Komponen Utama GUI (`class` / `interface`)

1. **Top-Level Container Class**
   - `javax.swing.JFrame` (`KalkulatorDiskonGUI extends JFrame`) sebagai jendela utama aplikasi (`780x440`).
   - `javax.swing.JOptionPane` (`showMessageDialog`) untuk menampilkan dialog peringatan jika input kosong atau format angka tidak valid.
2. **Intermediate Container Class**
   - `javax.swing.JPanel` (`root`, `panelHeader`, `panelInput`, `panelHasil`, `panelTombol`) untuk mengelompokkan area tampilan.
   - `javax.swing.JScrollPane` membungkus `JTextArea` agar ringkasan perhitungan dapat di-scroll.
3. **Atomic Component Class**
   - `javax.swing.JLabel`: label form, judul header, dan `lblStatus`.
   - `javax.swing.JTextField`: `txtNamaBarang`, `txtHarga`, `txtJumlah`.
   - `javax.swing.JComboBox<String>`: `cbKategori` untuk memilih diskon (`Umum 0%`, `Mahasiswa 10%`, `Member VIP 20%`).
   - `javax.swing.JButton`: `btnHitung` dan `btnReset`.
   - `javax.swing.JTextArea`: `areaHasil` (*read-only*) untuk menampilkan rincian perhitungan.
4. **Layout Classes (3 Layout)**
   - `java.awt.BorderLayout`: layout utama `root` (`NORTH`, `WEST`, `CENTER`, `SOUTH`) dan `panelHasil`.
   - `java.awt.GridLayout(4, 2, 8, 12)`: menyusun label dan field input pada `panelInput`.
   - `java.awt.FlowLayout`: mengatur tata letak header (`panelHeader`) dan baris tombol (`panelTombol`).
5. **Event Listener (Interface & Adapter Class)**
   - `java.awt.event.ActionListener` (*interface*): meng-override `actionPerformed(ActionEvent e)` untuk menangani klik tombol `Hitung & Simpan`, `Reset`, serta perubahan pilihan `cbKategori`.
   - `java.awt.event.MouseAdapter` (*adapter class*): meng-override `mouseEntered` dan `mouseExited` pada kedua tombol untuk efek warna saat kursor diarahkan.
   - `java.awt.event.KeyAdapter` (*adapter class*): meng-override `keyPressed` pada `txtJumlah` agar menekan tombol `Enter` (`KeyEvent.VK_ENTER`) langsung menghitung total.

## Cara Menjalankan
```bash
javac KalkulatorDiskonGUI.java
java KalkulatorDiskonGUI
```

## Screenshot Aplikasi
![Screenshot Kalkulator Diskon GUI](screenshot.png)
