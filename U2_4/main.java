// U2.4
public class Main {
    public static void main(String[] args) {
        Son s = new Son();
        s.house();
        s.car();
        s.bike();
    }
}
 
class GrandFather {
    void house() {
        System.out.println("House of grandfather");
    }
}
 
class Father extends GrandFather {
    void car() {
        System.out.println("Car of father");
    }
}
 
class Son extends Father {
    void bike() {
        System.out.println("Bike of son");
    }
}
 
