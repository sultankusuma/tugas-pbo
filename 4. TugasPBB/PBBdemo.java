public class PBBdemo {
    public static void main(String[] args) {
        Rumah rumahAkbar = new Rumah(36, 200_000_000);
        Rumah rumahBambang = new Rumah(45, 350_000_000);
        Rumah rumahCharlie = new Rumah(90, 600_000_000);

        Ayah akbar = new Ayah("Akbar", rumahAkbar);
        Ayah bambang = new Ayah("Bambang", rumahBambang);
        Ayah charlie = new Ayah("Charlie", rumahCharlie);

        Ayah[] daftarAyah = {akbar, bambang, charlie};

        System.out.println("=== Perhitungan Pajak Bumi dan Bangunan (PBB) ===");
        for (Ayah ayah : daftarAyah) {
            Rumah r = ayah.getRumah();
            System.out.printf("Pemilik: %-8s | Tipe %d | Harga: Rp %,.0f | PBB: Rp %,.0f%n",
                    ayah.getNama(), r.getTipeRumah(), r.getHarga(), ayah.hitungPBB());
        }
    }
}
