// U2.11
class U2_11 {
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
 
// U3.1
class U3_1 {
    public static void main(String[] args) {
        try {
            int a[] = new int[3];
            a[5] = 10;
        } catch (Exception e) {
            System.out.println("Exception occured: " + e);
        }
        System.out.println("Program continues");
    }
}
 
