import java.util.Scanner;

public class min {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        
        for(int i=0; i<arr.length; i++){
            System.out.print("Enter element "+ i + ": ");
            arr[i] = sc.nextInt();
        }
        int min=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("The smallest element is " + min);
        sc.close();
        
    }
}
