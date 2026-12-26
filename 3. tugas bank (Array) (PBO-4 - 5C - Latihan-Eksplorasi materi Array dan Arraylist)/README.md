# Latihan / Eksplorasi Materi Array dan ArrayList — Sistem Perbankan

Tugas **PBO-4 (Kelas 5C)**: implementasi relasi antar kelas (`Bank`, `Customer`, `Account`) menggunakan koleksi `ArrayList<Customer>` pada Java serta simulasi transaksi perbankan di `MainBank.java`.

## Identitas
- **NIM**: F1D02310139
- **Nama**: Sultan Kusuma Jaya
- **Kelas**: 5C

## Struktur File
| File | Keterangan |
|---|---|
| `Account.java` | Menyimpan atribut `balance` (enkapsulasi `private`), serta method `getBalance()`, `deposit(double amt)`, dan `withdraw(double amt)` yang mengembalikan `boolean` untuk validasi nominal dan saldo. |
| `Customer.java` | Menyimpan data nasabah (`firstName`, `lastName`) serta objek rekening `Account` (`getAccount()`, `setAccount(Account acct)`). |
| `Bank.java` | Menyimpan daftar nasabah menggunakan `ArrayList<Customer>`, dilengkapi method `addCustomer(String f, String l)`, `getNumOfCustomers()`, dan `getCustomer(int index)`. |
| `MainBank.java` | Kelas utama (`main`) untuk mendaftarkan 3 nasabah (`Rizky Pratama`, `Siti Rahmawati`, `Dimas Saputra`), melakukan simulasi *deposit* dan *withdraw* (termasuk pengujian saldo kurang), serta menampilkan laporan saldo akhir lewat perulangan `getNumOfCustomers()`. |

## Library yang Digunakan
- Tidak menggunakan library eksternal; hanya memanfaatkan `java.util.ArrayList` bawaan Java JDK.

## Cara Menjalankan
```bash
javac *.java
java MainBank
```

## Screenshot Hasil Program
![Screenshot Hasil Program](screenshot.png)
