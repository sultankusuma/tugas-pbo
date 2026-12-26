CREATE DATABASE IF NOT EXISTS pbo_inventaris_db;
USE pbo_inventaris_db;

CREATE TABLE IF NOT EXISTS barang (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kode VARCHAR(20) NOT NULL UNIQUE,
    nama VARCHAR(100) NOT NULL,
    kategori VARCHAR(50) NOT NULL,
    stok INT NOT NULL,
    harga BIGINT NOT NULL,
    diperbarui TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS log_transaksi (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    kode_barang VARCHAR(20) NOT NULL,
    aksi VARCHAR(20) NOT NULL,
    keterangan VARCHAR(200) NOT NULL,
    waktu TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO barang (kode, nama, kategori, stok, harga) VALUES
('BRG-001', 'Mouse Wireless Logitech', 'Aksesoris', 18, 175000),
('BRG-002', 'Keyboard Mechanical K2', 'Aksesoris', 10, 480000),
('BRG-003', 'Flashdisk SanDisk 64GB', 'Penyimpanan', 25, 95000),
('BRG-004', 'Kabel HDMI 2 Meter', 'Kabel', 14, 55000)
ON DUPLICATE KEY UPDATE nama = VALUES(nama);
