// U1.9
import java.util.Scanner;
class U1_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of 5 subjects: ");
        int total = 0;
        for (int i = 0; i < 5; i++) {
            total = total + sc.nextInt();
        }
        float per = total / 5.0f;
        System.out.println("Total = " + total);
        System.out.println("Percentage = " + per);
        if (per < 35)
            System.out.println("Result: Fail");
        else if (per >= 75)
            System.out.println("Result: Pass, Grade A (Distinction)");
        else if (per >= 60)
            System.out.println("Result: Pass, Grade B");
        else if (per >= 50)
            System.out.println("Result: Pass, Grade C");
        else
            System.out.println("Result: Pass, Grade D");
    }
}
