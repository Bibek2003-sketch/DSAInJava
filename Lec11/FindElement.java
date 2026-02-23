import java.util.Scanner;

public class FindElement {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        System.out.print("Enter an element to find: ");
        int k = sc.nextInt();

        for(int i=0; i<arr.length; i++){
            System.out.print("Enter element " + i + ": ");
            arr[i]= sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i]==k){
                System.out.println(arr[i]+" is present in the array at index " + i);
            }
        }
        sc.close();
    }
}
