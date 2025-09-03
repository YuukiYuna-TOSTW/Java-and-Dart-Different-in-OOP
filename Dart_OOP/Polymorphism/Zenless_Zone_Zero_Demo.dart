import 'Zenless_Zone_Zero.dart';
import 'Zenless_Zone_Zero_Information.dart';

void main() {

  Attack attack1 = Attack();
  Attack attack2 = Melee();
  Attack attack3 = Ranged();

  var karakter1 = ZenlessZoneZeroInformation("Yuzuha", "Umbrella");
  var karakter2 = ZenlessZoneZeroInformation("Miyabi", "Katana");
  var karakter3 = ZenlessZoneZeroInformation("Tringger", "Rifle");

  karakter1.informasi();attack1.attack();
  karakter2.informasi();attack2.attack();
  karakter3.informasi();attack3.attack();

}