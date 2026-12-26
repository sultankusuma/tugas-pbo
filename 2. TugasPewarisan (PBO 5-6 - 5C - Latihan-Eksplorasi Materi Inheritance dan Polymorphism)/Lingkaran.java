public class Lingkaran extends Bentuk {
    public static final double PHI = Math.PI;
    private double radius;

    public Lingkaran(double radius, String warna) {
        super(warna);
        this.radius = radius;
    }

    public double getRadius() {
        return this.radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double hitungLuas() {
        return PHI * this.radius * this.radius;
    }

    public double hitungKeliling() {
        return 2 * PHI * this.radius;
    }

    @Override
    public void printInfo() {
        System.out.printf("Lingkaran %s, luas = %.2f (radius = %.2f, keliling = %.2f)%n",
                getWarna(), this.hitungLuas(), this.radius, this.hitungKeliling());
    }
}
