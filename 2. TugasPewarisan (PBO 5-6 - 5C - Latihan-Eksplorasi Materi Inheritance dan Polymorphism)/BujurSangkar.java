public class BujurSangkar extends Bentuk {
    private double sisi;

    public BujurSangkar(double sisi, String warna) {
        super(warna);
        this.sisi = sisi;
    }

    public double getSisi() {
        return this.sisi;
    }

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double hitungLuas() {
        return this.sisi * this.sisi;
    }

    public double hitungKeliling() {
        return 4 * this.sisi;
    }

    @Override
    public void printInfo() {
        System.out.printf("Bujursangkar berwarna %s, luas = %.2f (sisi = %.2f, keliling = %.2f)%n",
                getWarna(), this.hitungLuas(), this.sisi, this.hitungKeliling());
    }
}
