// U3.5
class U3_5 {
    static void check(int age) {
        if (age < 18)
            throw new ArithmeticException("Not eligible to vote");
        else
            System.out.println("Eligible to vote");
    }
    public static void main(String[] args) {
        try {
            check(15);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        check(20);
    }
}
