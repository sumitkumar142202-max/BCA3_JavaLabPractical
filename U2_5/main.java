// U2.5
public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();
        c.start();
        c.ac();
        b.start();
        b.kick();
    }
}
 
class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}
 
class Car extends Vehicle {
    void ac() {
        System.out.println("Car has AC");
    }
}
 
class Bike extends Vehicle {
    void kick() {
        System.out.println("Bike has kick");
    }
}
 
