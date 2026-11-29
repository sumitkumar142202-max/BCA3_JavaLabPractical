// U2.9
class U2_9 {
    public static void main(String[] args) {
        Bank19 b = new Bank19();
        Axis a = new Axis();
        System.out.println("Bank rate = " + b.getRate());
        System.out.println("Axis rate = " + a.getRate());
    }
}
 
class Bank19 {
    int getRate() {
        return 5;
    }
}
 
class Axis extends Bank19 {
    int getRate() {
        return 9;
    }
}
