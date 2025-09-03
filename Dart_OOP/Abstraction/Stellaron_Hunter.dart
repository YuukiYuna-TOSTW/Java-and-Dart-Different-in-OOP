import 'Honkai_Star_Rail.dart';

class StellaronHunter extends HonkaiStarRail{
  StellaronHunter(String Karakter, String Element) : 
    super(Karakter, Element);

  @override
  void informasi() {
    print("$Karakter is a character from Honkai Star Rail specialy from Stellaron Hunter.");
  }
}