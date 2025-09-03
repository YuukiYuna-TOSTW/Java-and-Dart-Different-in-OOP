import 'Penacony.dart';
import 'Stellaron_Hunter.dart';

void main() {
  var karakter1 = Penacony("Robin", "Physical");
  var karakter2 = StellaronHunter("FireFly", "Fire");

  karakter1.informasi();
  karakter1.speak();

  print("\n");

  karakter2.informasi();
  karakter2.speak();
}

