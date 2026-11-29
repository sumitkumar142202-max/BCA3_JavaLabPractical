// U2.11
public class Main {
    public static void main(String[] args) {
        Student21 s = new Student21();
        s.setRollno(101);
        s.setName("Rahul");
        System.out.println("Roll no: " + s.getRollno());
        System.out.println("Name: " + s.getName());
    }
}
 
class Student21 {
    private int rollno;
    private String name;
    public void setRollno(int r) {
        rollno = r;
    }
    public int getRollno() {
        return rollno;
    }
    public void setName(String n) {
        name = n;
    }
    public String getName() {
        return name;
    }
}
 
