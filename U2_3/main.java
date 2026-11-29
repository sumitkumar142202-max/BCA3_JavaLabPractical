// U2.3
public class Main {
    public static void main(String[] args) {
        Student13 s = new Student13();
        s.eat();
        s.study();
    }
}
 
class Person13 {
    void eat() {
        System.out.println("Person is eating");
    }
}
 
class Student13 extends Person13 {
    void study() {
        System.out.println("Student is studying");
    }
}
 
