# Latihan Materi GUI — Aplikasi Form Interaktif (Java Swing)

Tugas **PBO-10 (Kelas 5C)**: aplikasi desktop GUI sederhana menggunakan Java Swing (`AplikasiGUI.java`) yang menerapkan 5 bagian dasar Swing dan event handling dari 2 interface.

## Identitas
- **NIM**: F1D02310139
- **Nama**: Sultan Kusuma Jaya
- **Kelas**: 5C

## 5 Komponen Utama GUI & Event Handling yang Digunakan

1. **Top-Level Container**
   - `javax.swing.JFrame`: jendela utama `"Aplikasi GUI PBO"` (`400x250`, `EXIT_ON_CLOSE`).
2. **Intermediate Component**
   - `javax.swing.JPanel`: `topPanel`, `centerPanel`, `bottomPanel`, dan `inputPanel` untuk mengelompokkan komponen sebelum dimasukkan ke dalam `JFrame`.
3. **Atomic Component**
   - `javax.swing.JLabel`: `lblTitle` (judul), `lblName` (label input), dan `lblResult` (output hasil).
   - `javax.swing.JTextField`: `txtName` untuk input nama mahasiswa.
   - `javax.swing.JButton`: `btnSubmit` (`"Kirim"`).
4. **Layout Manager**
   - `java.awt.BorderLayout`: mengatur tata letak `JFrame` (`NORTH`, `CENTER`, `SOUTH`).
   - `java.awt.GridLayout(2, 1, 10, 10)`: menyusun baris input dan tombol di `centerPanel`.
   - `java.awt.FlowLayout` (layout default `JPanel`): digunakan pada `topPanel`, `inputPanel`, dan `bottomPanel`.
5. **Event Handling (2 Interface)**
   - `java.awt.event.ActionListener`: meng-override `actionPerformed(ActionEvent e)` untuk membaca input nama saat tombol `Kirim` diklik dan menampilkan pesan di `lblResult`.
   - `java.awt.event.MouseListener`: meng-override `mouseEntered` dan `mouseExited` (serta method wajib `mouseClicked`, `mousePressed`, `mouseReleased`) untuk memberi efek warna hover (`Color.CYAN`) pada tombol `Kirim`.

## Cara Menjalankan
```bash
javac AplikasiGUI.java
java AplikasiGUI
```

## Screenshot Aplikasi
![Screenshot Aplikasi GUI](screenshot.png)
