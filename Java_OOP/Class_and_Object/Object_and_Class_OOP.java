package Java_OOP.Class_and_Object;

public class Object_and_Class_OOP {
    String karakter;
    String element;

    public Object_and_Class_OOP(String karakter, String element) {
        this.karakter = karakter;
        this.element = element;
    }

    public void informasi() {
        System.out.println("Hello Traveler!, I'm " + karakter + "and my element is " + element);
    }
}