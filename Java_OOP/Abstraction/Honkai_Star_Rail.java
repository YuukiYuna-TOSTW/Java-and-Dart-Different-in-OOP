package Java_OOP.Abstraction;

abstract class Honkai_Star_Rail {
    protected String Karakter;
    protected String Element;

    public Honkai_Star_Rail(String Karakter, String Element) {
        this.Karakter = Karakter;
        this.Element = Element;
    }

    public abstract void information();

    public void speak(){
        System.out.println("Hello Traiblazer !, I'm " + Karakter + " My element is " + Element + ".");
    }
}
