package Lec1;

import java.util.Scanner;
public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int l = sc.nextInt();

        System.out.print("Enter a: ");
        int a = sc.nextInt();

        System.out.print("Enter d: ");
        int d = sc.nextInt();

        for (int i=1; i<=l;i+=d){
            System.out.print(i + ", ");
        }

        sc.close();
    }
}
