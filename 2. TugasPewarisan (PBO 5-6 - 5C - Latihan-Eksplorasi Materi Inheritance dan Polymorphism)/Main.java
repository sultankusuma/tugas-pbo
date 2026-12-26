public class Main {
    public static void main(String[] args) {
        System.out.println("=== Program Pewarisan Bangun (Inheritance) ===\n");

        Bentuk bentukDasar = new Bentuk("Putih");
        BujurSangkar bujurSangkar = new BujurSangkar(6.0, "Oranye");
        Lingkaran lingkaran = new Lingkaran(4.0, "Ungu");
        Silinder silinder = new Silinder(12.0, 5.0, "Abu-abu");

        Bentuk[] daftarBentuk = {bentukDasar, bujurSangkar, lingkaran, silinder};
        for (Bentuk item : daftarBentuk) {
            item.printInfo();
        }
    }
}
