package Lec1;
import java.util.Scanner;

public class MaxNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number1: " );
        int a = sc.nextInt();
        System.out.print("Enter number2: " );
        int b = sc.nextInt();

        if (a > b){
            System.out.println(a + " is greater than " + b);
        }else{
            System.out.println(a + " is smaller than " + b);
        }
         sc.close();
    }
   
}
