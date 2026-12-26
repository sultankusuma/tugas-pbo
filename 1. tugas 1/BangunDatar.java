public class BangunDatar {
    int sisi;
    int panjang;
    int lebar;

    public BangunDatar(){
        this.sisi = 0;
        this.panjang = 0;
        this.lebar = 0;
    }
    public BangunDatar(int sisi){
        this.sisi = sisi;
    }
    public BangunDatar(int panjang, int lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public int getSide(){
        return sisi;
    }
    public void setSide(int sisi){
        this.sisi = sisi;
    }
    public int getLength(){
        return panjang;
    }
    public void setLength(int panjang){
        this.panjang = panjang;
    }
    public int getWidth(){
        return lebar;
    }
    public void setWidth(int lebar){
        this.lebar = lebar;
    }

    public int luasPersegi(){
        return sisi * sisi;
    }
    public int kelilingPersegi(){
        return 4 * sisi;
    }

    public int luasPersegiPanjang(){
        return panjang * lebar;
    }
    public int kelilingPersegiPanjang(){
        return 2 * (panjang + lebar);
    }

}