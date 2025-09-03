class Attack {
  void attack(){
    print("Attack ! \n");
  }
}

class Melee extends Attack {
  @override
  void attack() {
    print("Slash ! \n");
  }
}

class Ranged extends Attack {
  @override
  void attack() {
    print("Shoot ! \n");
  }
}