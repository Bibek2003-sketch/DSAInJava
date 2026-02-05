package Lec1;
import java.util.Scanner;
public class tableOfn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for which you want the table:");
        int n = sc.nextInt();
        
            for(int j=1;j<=100;j++){
                System.out.println(n + " * " + j + " = " + n*j);
            }
        sc.close();
    }
}
