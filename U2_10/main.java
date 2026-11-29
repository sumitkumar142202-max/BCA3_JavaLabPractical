// U2.10
public class Main {
    public static void main(String[] args) {
        Employee e = new Manager();
        e.salary();
        e = new Clerk();
        e.salary();
    }
}
 
abstract class Employee {
    abstract void salary();
}
 
class Manager extends Employee {
    void salary() {
        System.out.println("Manager salary is 50000");
    }
}
 
class Clerk extends Employee {
    void salary() {
        System.out.println("Clerk salary is 20000");
    }
}
 
