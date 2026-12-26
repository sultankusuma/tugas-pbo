public class Silinder extends Lingkaran {
    private double tinggi;

    public Silinder(double tinggi, double radius, String warna) {
        super(radius, warna);
        this.tinggi = tinggi;
    }

    public double getTinggi() {
        return this.tinggi;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    public double hitungVolume() {
        return super.hitungLuas() * this.tinggi;
    }

    public double hitungLuasPermukaan() {
        return (2 * super.hitungLuas()) + (super.hitungKeliling() * this.tinggi);
    }

    @Override
    public void printInfo() {
        System.out.printf("Silinder warna %s, volume = %.2f (radius = %.2f, tinggi = %.2f, luas permukaan = %.2f)%n",
                getWarna(), this.hitungVolume(), getRadius(), this.tinggi, this.hitungLuasPermukaan());
    }
}
