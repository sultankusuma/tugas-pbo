public class MainBank {
    public static void main(String[] args) {
        System.out.println("=== Aplikasi Perbankan Sederhana ===\n");

        Bank bankNusantara = new Bank();

        bankNusantara.addCustomer("Rizky", "Pratama");
        bankNusantara.addCustomer("Siti", "Rahmawati");
        bankNusantara.addCustomer("Dimas", "Saputra");

        Customer nasabah1 = bankNusantara.getCustomer(0);
        Customer nasabah2 = bankNusantara.getCustomer(1);
        Customer nasabah3 = bankNusantara.getCustomer(2);

        nasabah1.setAccount(new Account());
        nasabah2.setAccount(new Account());
        nasabah3.setAccount(new Account());

        System.out.println("Total Nasabah Terdaftar: " + bankNusantara.getNumOfCustomers());
        for (int i = 0; i < bankNusantara.getNumOfCustomers(); i++) {
            Customer c = bankNusantara.getCustomer(i);
            System.out.println("Saldo Awal " + c.getFirstName() + ": Rp " + c.getAccount().getBalance());
        }

        System.out.println("\n--- Melakukan Transaksi ---");

        // Simulasi Setor Tunai (Deposit)
        System.out.println(">> Rizky melakukan Deposit Rp 750.000");
        boolean setorRizky = nasabah1.getAccount().deposit(750000);
        System.out.println("Status Deposit Rizky: " + (setorRizky ? "Berhasil" : "Gagal"));

        System.out.println(">> Siti melakukan Deposit Rp 1.200.000");
        boolean setorSiti = nasabah2.getAccount().deposit(1200000);
        System.out.println("Status Deposit Siti: " + (setorSiti ? "Berhasil" : "Gagal"));

        System.out.println(">> Dimas melakukan Deposit Rp 400.000");
        boolean setorDimas = nasabah3.getAccount().deposit(400000);
        System.out.println("Status Deposit Dimas: " + (setorDimas ? "Berhasil" : "Gagal"));

        // Simulasi Penarikan Tunai (Withdraw)
        System.out.println(">> Rizky menarik uang Rp 250.000");
        boolean tarikRizky = nasabah1.getAccount().withdraw(250000);
        System.out.println("Status Penarikan Rizky: " + (tarikRizky ? "Berhasil" : "Gagal"));

        System.out.println(">> Siti mencoba menarik uang Rp 1.500.000");
        boolean tarikSiti = nasabah2.getAccount().withdraw(1500000);
        System.out.println("Status Penarikan Siti: " + (tarikSiti ? "Berhasil" : "Gagal - Saldo Kurang"));

        System.out.println(">> Dimas menarik uang Rp 150.000");
        boolean tarikDimas = nasabah3.getAccount().withdraw(150000);
        System.out.println("Status Penarikan Dimas: " + (tarikDimas ? "Berhasil" : "Gagal"));

        // Laporan Saldo Akhir
        System.out.println("\n=== Laporan Saldo Akhir ===");
        for (int i = 0; i < bankNusantara.getNumOfCustomers(); i++) {
            Customer c = bankNusantara.getCustomer(i);
            System.out.println("Nasabah: " + c.getFirstName() + " " + c.getLastName());
            System.out.println(" - Saldo: Rp " + c.getAccount().getBalance());
        }
    }
}
