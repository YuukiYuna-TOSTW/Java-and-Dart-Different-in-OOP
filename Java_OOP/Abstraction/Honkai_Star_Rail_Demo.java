package Java_OOP.Abstraction;

public class Honkai_Star_Rail_Demo {
    public static void main(String[] args) {
        Honkai_Star_Rail Karakter1 = new Penacony("Robin", "Physical");
        Honkai_Star_Rail Karakter2 = new Stellaron_Hunter("FireFly", "Fire");

        Karakter1.information();
        Karakter1.speak();

        System.out.println("\n");

        Karakter2.information();
        Karakter2.speak();
    }
}
