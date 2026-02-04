package Lec1;

import java.util.Scanner;

public class nestedIf {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        if(n >= 200 && n <= 240){
            System.out.println("Flavour: Chilli kurkure.");

            if(n >= 241 && n <= 280){
            System.out.println("Flavour: Onion kurkure."); 
            }
        }

        if(n >= 1000 && n <= 1500){
            System.out.println("You won a cycle");

            if(n >= 1100 && n <= 1300){
            System.out.println("Brand: Avon cycle."); 
            }
             if(n >= 1301 && n <= 1500){
            System.out.println("Brand: Hero cycle."); 
            }
        }

        if(n >= 50 && n <= 80){
            System.out.println("You won a Bike.");

            if(n > 50 && n <= 65){
            System.out.println("Model: Bullet."); 
            }
             if(n > 65 && n <= 80){
            System.out.println("Model: Rajdoot."); 
            }
        }else{
            System.out.println("Better luck next time");
        }

        sc.close();
        }
    

}
