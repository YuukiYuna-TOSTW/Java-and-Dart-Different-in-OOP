package Java_OOP.Abstraction;

public class Stellaron_Hunter extends Honkai_Star_Rail {
    public Stellaron_Hunter(String Karakter, String Element) {
        super(Karakter, Element);
    }

    @Override
    public void information() {
        System.out.println(Karakter + " is a character from Honkai Star Rail specialy from Stellaron Hunter.");
    }
}
