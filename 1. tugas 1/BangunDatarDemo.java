public class BangunDatarDemo {
    public static void main(String[] args) {
        BangunDatar persegi = new BangunDatar(5);
        BangunDatar persegiPangjang1 = new BangunDatar();
            persegiPangjang1.setLength(10);
            persegiPangjang1.setWidth(5);
        BangunDatar persegiPanjang2 = new BangunDatar(5, 7);

        
        System.out.println("Luas persegi dengan sisi " + persegi.getSide() + " = " + persegi.luasPersegi());
        System.out.println("Keliling persegi dengan sisi " + persegi.getSide() + " = " + persegi.kelilingPersegi());
        
        System.out.println("Luas Persegi Panjang dengan panjang " + persegiPanjang2.getLength() + " dan lebar " + persegiPanjang2.getWidth() + " = " + persegiPanjang2.luasPersegiPanjang());
        System.out.println("Keliling PPersegi Panjang dengan panjang " + persegiPanjang2.getLength() + " dan lebar " + persegiPanjang2.getWidth() + " = " + persegiPanjang2.kelilingPersegiPanjang());
    }
}