public class Rumah {
    private int tipeRumah;
    private double harga;
    private double pajak;

    public Rumah(int tipeRumah, double harga) {
        this.tipeRumah = tipeRumah;
        this.harga = harga;
        this.pajak = hitungPajak();
    }

    private double hitungPajak() {
        if (tipeRumah == 36) {
            return harga * 0.04;
        } else if (tipeRumah == 45) {
            return harga * 0.06;
        } else if (tipeRumah > 45) {
            return harga * 0.09;
        } else {
            return 0;
        }
    }

    public int getTipeRumah() {
        return tipeRumah;
    }

    public double getHarga() {
        return harga;
    }

    public double getPajak() {
        return pajak;
    }
}
