package Java_OOP.Abstraction;

public class Penacony extends Honkai_Star_Rail{
    public Penacony(String Karakter, String Element) {
        super(Karakter, Element);
    }

    @Override
    public void information() {
        System.out.println(Karakter + " is a character from Honkai Star Rail specialy from Penacony.");
    }
}