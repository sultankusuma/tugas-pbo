# Latihan / Eksplorasi Materi Inheritance dan Polymorphism — Bangun Geometri

Tugas **PBO 5–6 (Kelas 5C)**: implementasi konsep **Encapsulation**, **Inheritance**, dan **Polymorphism** menggunakan hierarki kelas `Bentuk`, `BujurSangkar`, `Lingkaran`, dan `Silinder`.

## Identitas
- **NIM**: F1D02310139
- **Nama**: Sultan Kusuma Jaya
- **Kelas**: 5C

## Struktur File
- `Bentuk.java` — *Superclass* induk untuk seluruh bangun geometri.
- `BujurSangkar.java` — *Subclass* dari `Bentuk`.
- `Lingkaran.java` — *Subclass* dari `Bentuk`.
- `Silinder.java` — *Subclass* dari `Lingkaran` (*multilevel inheritance*).
- `Main.java` — Kelas pengujian untuk menjalankan method polimorfik `printInfo()`.

## Penerapan Konsep PBO pada Kode

### 1. Encapsulation
- Setiap atribut penting dideklarasikan sebagai `private`:
  - `warna` pada `Bentuk`
  - `sisi` pada `BujurSangkar`
  - `radius` pada `Lingkaran` (disertai konstanta kelas `public static final double PHI = Math.PI`)
  - `tinggi` pada `Silinder`
- Akses baca dan ubah atribut dikontrol melalui method *getter* dan *setter* (`getWarna()`, `setWarna()`, `getSisi()`, `getRadius()`, `getTinggi()`, dll.).

### 2. Inheritance
- `BujurSangkar extends Bentuk` dan `Lingkaran extends Bentuk` mewarisi atribut `warna` serta method `getWarna()` dan `setWarna()` dari `Bentuk` dan memanggil `super(warna)` pada konstruktornya.
- `Silinder extends Lingkaran` menerapkan pewarisan bertingkat (*multilevel inheritance*), memanggil konstruktor `super(radius, warna)` serta memanfaatkan method induk `super.hitungLuas()` dan `super.hitungKeliling()` untuk menghitung volume dan luas permukaan silinder.

### 3. Polymorphism
- **Method Overriding**: Setiap subclass (`BujurSangkar`, `Lingkaran`, dan `Silinder`) meng-override method `printInfo()` dengan `@Override` agar menampilkan informasi warna, luas/volume, dan keliling/luas permukaan sesuai jenis bangunnya masing-masing.
- Pada `Main.java`, seluruh objek subclass disimpan dalam array bertipe referensi superclass `Bentuk[] daftarBentuk`, lalu method `item.printInfo()` dipanggil dalam perulangan dan secara dinamis mengeksekusi implementasi `printInfo()` milik masing-masing objek.

## Cara Menjalankan
```bash
javac *.java
java Main
```

## Screenshot Hasil Program
![Screenshot Hasil Program](screenshot.png)
