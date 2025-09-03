package Java_OOP.Polymorphism;

class Attack {
    public void attack() {
        System.out.print("Attack ! \n");
    }
}

class Melee extends Attack {
    public void attack() {
        System.out.print("Slash ! \n");
    }
}

class Ranged extends Attack {
    public void attack() {
        System.out.print("Shoot ! \n");
    }
}