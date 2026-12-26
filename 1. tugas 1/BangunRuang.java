public class BangunRuang {
    int sisi;
    double panjang;
    double lebar;
    double tinggi;
    double radius;

    public BangunRuang(){
        this.sisi = 0;
        this.panjang = 0;
        this.lebar = 0;
        this.tinggi = 0;
        this.radius = 0;
    }

    public BangunRuang(int sisi){
        this.sisi = sisi;
    }
    
    public BangunRuang(double panjang, double lebar, double tinggi){
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    public BangunRuang(double radius){
        this.radius = radius;
    }

    public double getSide(){
        return sisi;
    }
    public void setSide(int sisi){
        this.sisi = sisi;
    }
    public double getLength(){
        return panjang;
    }
    public void setLength(double panjang){
        this.panjang = panjang;
    }
    public double getWidth(){
        return lebar;
    }
    public void setWidth(double lebar){
        this.lebar = lebar;
    }
    public double getHeight(){
        return tinggi;
    }
    public void setHeight(double tinggi){
        this.tinggi = tinggi;
    }
    public double getRadius(){
        return radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }

    public double selimutKubus(){
        return 6 * (sisi * sisi);
    }
    public double selimutBalok(){
        return 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
    }
    public double selimutBola(){
        return 4 * 3.14 * (radius * radius);
    }

    public double volumeKubus(){
        return sisi * sisi * sisi;
    }
    public double volumeBalok(){
        return panjang * lebar * tinggi;
    }
    public double volumeBola(){
        return (4/3) * (22/7) * (radius * radius * radius);
    }
}