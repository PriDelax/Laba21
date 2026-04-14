import java.util.ArrayList;
import java.util.List;

abstract class Cars{
    String Type;
    List<String> characteristics = new ArrayList();
    public String Output(){
        return "Перевозки осущетсвяются на:" + this.Type;
    }
}
abstract class CarsWays{
    public abstract Cars ChooseTheCar();
}
class HeavyCar extends CarsWays{
    public Cars ChooseTheCar(){
        return new heavyCar();
    }
}
class heavyCar extends Cars{
    public void heavyCharacteristics(){
        Type = "G.R.U.Z.O.V.I.K P.A.P.A.S.H.I";
        characteristics.add("Столкновение с M.O.S.T.A.M.I");
        characteristics.add("A.T.Y.A.S.H.E.V.O не признал V.I.N.U");
        characteristics.add("Водитель кани W.E.S.T");
        characteristics.add("Подъем переворот(за рулем был P.A.P.A.S.H.A)");
    }
}
class WaterCar extends CarsWays{
    public Cars ChooseTheCar(){
        return new waterCar();
    }
}
class waterCar extends Cars{
    public void waterCharacteristics(){
        Type = "V.E.D.R.O P.A.P.A.S.H.I";
        characteristics.add("P.A.P.A.S.H.A остался безнаказанным");
        characteristics.add("M.O.P.S.I гребут веслами");
        characteristics.add("Инцидент B.O.I.N.Y.A произошел на палубе");
        characteristics.add("Плывем с P.A.P.A.S.H.E.I на акциях");
    }
}
class FlyCar extends CarsWays{
    public Cars ChooseTheCar(){
        return new waterCar();
    }
}
class flyCar extends Cars{
    public void heavyCharacteristics(){
        Type = "S.A.M.O.L.E.T P.A.P.A.S.H.I";
        characteristics.add("То самое чувство, когда захотел в самолете");
        characteristics.add("F.E.D.Y.A😎 F.U.N.D.U.K🥥 показывет");
        characteristics.add("Тише Y.G.O.L.E.K, P.A.P.A.S.H.A по подиуму идет");
        characteristics.add("Здесь управление не W.A.S.D, иди на P.E.R.E.S.D.A.C.H.Y");
    }
}
public class Main {
    public static void main(String[] args) {
        CarsWays heavycarfactory = new HeavyCar();
        CarsWays watercarfactory = new WaterCar();
        CarsWays flycarfactory = new FlyCar();
        Cars heavycar = heavycarfactory.ChooseTheCar();
        Cars watercar = watercarfactory.ChooseTheCar();
        Cars flycar = flycarfactory.ChooseTheCar();
        System.out.println(heavycar.Type);
        System.out.println(heavycar.characteristics);
        System.out.println(watercar.Type);
        System.out.println(watercar.characteristics);
        System.out.println(flycar.Type);
        System.out.println(flycar.characteristics);
    }
}