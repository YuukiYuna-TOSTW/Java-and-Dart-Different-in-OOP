package Java_OOP.Encapsulation;

public class Honkai_Impact_Demo {
    public static void main(String[] args) {
        Honkai_Impact karakter1 = new Honkai_Impact();
        Honkai_Impact karakter2 = new Honkai_Impact();

        karakter1.setKarakter("Kiana Kaslana");
        karakter1.setWeapon("Dual Pistols");

        karakter2.setKarakter("Raiden Mei");
        karakter2.setWeapon("Katana");

        System.out.println("Hello Captain !, I'm " + karakter1.getKarakter() + ", I'm using " + karakter1.getWeapon() + ".");
        System.out.println("Hello Captain !, I'm " + karakter2.getKarakter() + ", I'm using " + karakter2.getWeapon() + ".");
    }
}
