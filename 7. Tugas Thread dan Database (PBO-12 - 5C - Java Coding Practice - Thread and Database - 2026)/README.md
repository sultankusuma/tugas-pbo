# Java Coding Practice — Thread dan Database (Sistem Inventaris Barang)

Tugas **PBO-12 (Kelas 5C)**: aplikasi desktop Java Swing + MySQL (JDBC) untuk manajemen inventaris barang (**CRUD lengkap**: Create, Read, Update, Delete) dengan arsitektur *package*, kelas DAO transaksional, serta eksekusi database di background thread agar GUI tetap responsif.

## Identitas
- **NIM**: F1D02310139
- **Nama**: Sultan Kusuma Jaya
- **Kelas**: 5C

## Struktur Project
```text
7. Tugas Thread dan Database/
├── .vscode/
│   └── settings.json               # Konfigurasi sourcePaths, outputPath, dan Referenced Libraries
├── lib/
│   └── mysql-connector-j-26.10.0.jar # Driver JDBC MySQL
├── src/
│   ├── Main.java                   # Entry point aplikasi (SwingUtilities.invokeLater)
│   ├── model/
│   │   └── Barang.java             # Kelas model data barang
│   ├── database/
│   │   └── KoneksiDB.java          # Helper koneksi JDBC ke MySQL (pbo_inventaris_db)
│   ├── dao/
│   │   └── BarangDAO.java          # Kelas DAO CRUD (Connection, PreparedStatement, Transaction, ResultSet)
│   ├── thread/
│   │   ├── MuatBarangThread.java   # Thread pembaca data tabel barang (extends Thread)
│   │   └── ProsesCrudTask.java     # Task background Create/Update/Delete (implements Runnable)
│   └── view/
│       └── InventarisFrame.java    # JFrame GUI utama (form input, JTable, status label, tombol)
├── database.sql                    # Skema tabel (barang, log_transaksi) dan data awal
└── screenshot.png                  # Screenshot tampilan aplikasi
```

## Ketentuan yang Diimplementasikan
1. **JDBC Driver & VS Code Referenced Libraries**:
   - File `mysql-connector-j-26.10.0.jar` ditempatkan di folder `lib/` dan didaftarkan melalui `.vscode/settings.json` (`"java.project.referencedLibraries": ["lib/**/*.jar"]`).
2. **DAO CRUD dengan `Connection`, `PreparedStatement`, Transaction, dan `ResultSet`**:
   - `ambilSemua()` membaca tabel `barang` menggunakan `PreparedStatement` dan `ResultSet`.
   - `tambahBarang()`, `ubahBarang()`, dan `hapusBarang()` dijalankan dalam **transaksi SQL** (`conn.setAutoCommit(false)` → modifikasi tabel `barang` + pencatatan audit ke tabel `log_transaksi` → `conn.commit()`, atau `conn.rollback()` jika terjadi `SQLException`).
3. **Pola `DB on Thread -> SwingUtilities.invokeLater -> UI/GUI`**:
   - `MuatBarangThread` (`extends Thread`) dan `ProsesCrudTask` (`implements Runnable`) mengeksekusi query JDBC di thread terpisah, lalu memperbarui komponen GUI lewat `SwingUtilities.invokeLater(...)`.
4. **Feedback GUI saat Thread Berjalan**:
   - Ketika tombol CRUD (`Simpan Baru`, `Ubah Data`, `Hapus`, `Muat Ulang`) diklik, semua tombol aksi langsung dinonaktifkan (`setTombolAktif(false)`) dan `lblStatus` berubah menjadi `"Saving..."`, `"Updating..."`, `"Deleting..."`, atau `"Loading..."` sampai proses background selesai.

## Setup Database & Cara Menjalankan
1. Jalankan MySQL Server (`localhost:3306`, user `root`, tanpa password — ubah di `src/database/KoneksiDB.java` jika berbeda).
2. Import file `database.sql` ke MySQL untuk membuat database `pbo_inventaris_db` beserta tabel `barang` dan `log_transaksi`.
3. Kompilasi dan jalankan dari folder root project:

**Windows (PowerShell / CMD):**
```bat
javac -cp "lib/*" -d bin src\Main.java src\model\*.java src\database\*.java src\dao\*.java src\thread\*.java src\view\*.java
java -cp "bin;lib/*" Main
```

**Linux / macOS:**
```bash
javac -cp "lib/*" -d bin src/Main.java src/model/*.java src/database/*.java src/dao/*.java src/thread/*.java src/view/*.java
java -cp "bin:lib/*" Main
```

## Screenshot Aplikasi
![Screenshot Inventaris GUI](screenshot.png)
