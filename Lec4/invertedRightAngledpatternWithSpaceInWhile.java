package Lec4;
import java.util.Scanner;
public class invertedRightAngledpatternWithSpaceInWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();

        int i = 1;

        while(i<=n){
            int j = 1;
            while(j <= n-1){
                int k = 1;
                while(k <= i){
                    System.out.print("* ");
                }
                System.out.println("  ");
                j++;
            }
            i++;
        }
        sc.close();
    }
}
