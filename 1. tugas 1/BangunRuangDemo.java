public class BangunRuangDemo {
    public static void main(String[] args) {
        
        BangunRuang kubus = new BangunRuang(5);
        BangunRuang box1 = new BangunRuang();
        box1.setLength(5);
        box1.setHeight(7);
        box1.setWidth(7);
        BangunRuang box2 = new BangunRuang(5,3,6);
        BangunRuang bola = new BangunRuang(3.0);

        System.out.println("luas permukaan kubus dengan sisi " + kubus.getSide() + " = " + kubus.selimutKubus());
        System.out.println("volume kubus  dengan " + "( P = " + box1.getLength()+", L = " + box1.getWidth() + ", T = "+ box1.getHeight() + ") = " + box1.volumeBalok());
        
        System.out.println("luas permukaan balok dengan " + "( P = " + box2.getLength()+", L = " + box2.getWidth() + ", T = "+ box2.getHeight() + ") = " + box2.selimutBalok());
        System.out.println("Volume balok dengan " + "( P = " + box2.getLength()+", L = " + box2.getWidth() + ", T = "+ box2.getHeight() + ") = " + box2.volumeBalok());

        System.out.println("luas permikaan bola dengan sisi " + bola.getRadius() + " = " + bola.selimutBola());
        System.out.println("volume bola dengan sisi " + bola.getRadius() + " = " + bola.volumeBola());
    }
}