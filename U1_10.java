// U1.10
class U1_10 {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            System.out.println("a[" + i + "] = " + a[i]);
            sum = sum + a[i];
        }
        System.out.println("Sum = " + sum);
    }
}
