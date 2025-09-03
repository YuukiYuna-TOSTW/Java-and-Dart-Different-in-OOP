package Java_OOP.Polymorphism;

public class Zenless_Zone_Zero_Demo {
    public static void main(String[] args) {

        Attack attack1 = new Attack();
        Attack attack2 = new Melee();
        Attack attack3 = new Ranged();

        Zenless_Zone_Zero_information Karakter1 = new Zenless_Zone_Zero_information("Yuzuha", "Umbrella");
        Zenless_Zone_Zero_information Karakter2 = new Zenless_Zone_Zero_information("Miyabi", "Katana");
        Zenless_Zone_Zero_information Karakter3 = new Zenless_Zone_Zero_information("Astra Yao", "Microphone");

        Karakter1.information();attack1.attack();
        Karakter2.information();attack2.attack();
        Karakter3.information();attack3.attack();
    }
}
