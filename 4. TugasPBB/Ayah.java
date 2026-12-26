public class Ayah {
    private String nama;
    private Rumah rumah;

    public Ayah(String nama, Rumah rumah) {
        this.nama = nama;
        this.rumah = rumah;
    }

    public String getNama() {
        return nama;
    }

    public Rumah getRumah() {
        return rumah;
    }

    public double hitungPBB() {
        return rumah.getPajak();
    }
}
