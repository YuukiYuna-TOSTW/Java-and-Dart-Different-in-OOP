abstract class HonkaiStarRail {
  String Karakter;
  String Element;

  HonkaiStarRail(this.Karakter, this.Element);

  void informasi();

  void speak(){
   print("Hello Traiblazer !, I'm $Karakter, My element is $Element.");
  }
}