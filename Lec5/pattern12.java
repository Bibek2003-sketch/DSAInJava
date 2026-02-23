package Lec5;

import java.util.Scanner;

public class pattern12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows: ");
        int n = sc.nextInt();

        for (int i=n; i>=1; i--){
            for(int j=n; j>=i; j--){
                System.out.print("* ");
            }
            for(int s=n; s<=2*(n-i); s++){
                System.out.print(" ");
            }
            for(int j=n; j>=1; j--){
                System.out.print("* ");
            }
            System.out.println();
            sc.close();
        }
    }
}
