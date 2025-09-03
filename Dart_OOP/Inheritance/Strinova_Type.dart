import 'Strinova.dart';

class StrinovaType extends Strinova{
  String _Agend_Type = "is a Sniper";

  String get Agend_Type => _Agend_Type;
}

void main(){
  StrinovaType strinovaType = StrinovaType();
  strinovaType.weapon();
  print("${strinovaType.Agend} ${strinovaType.Agend_Type}");
}