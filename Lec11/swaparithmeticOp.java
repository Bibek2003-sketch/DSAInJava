import java.util.Scanner;

public class swaparithmeticOp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first variable: ");
        int a = sc.nextInt();

        System.out.print("Enter the first variable: ");
        int b = sc.nextInt();

       // before swapping
       System.out.println("Before swapping:");
       System.out.println("a " + "= " + a);
       System.out.println("b " + "= " + b);

       a = a + b;  // a=2, b=3
       b=a-b;
       a = a-b;
       System.out.println("After swapping:");
       System.out.println("a = " + a);
       System.out.println("b " + "= " + b);

       sc.close();
    }
}
