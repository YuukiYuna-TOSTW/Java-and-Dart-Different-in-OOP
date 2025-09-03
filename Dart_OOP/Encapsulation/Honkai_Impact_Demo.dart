import 'Honkai_Impact.dart';

void main(){
  var Karakter1 = HonkaiImpact();
  var Karakter2 = HonkaiImpact();

  Karakter1.Karakter = "Kiana Kaslana";
  Karakter1.Weapon = "Dual Guns";

  Karakter2.Karakter = "Raiden Mei";
  Karakter2.Weapon = "Katana";

  print("Hello Captain !, I'm ${Karakter1.Karakter}, I'm using ${Karakter1.Weapon}");
  print("Hello Captain !, I'm ${Karakter2.Karakter}, I'm using ${Karakter2.Weapon}");

}