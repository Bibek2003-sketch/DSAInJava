import java.util.Scanner;

public class MaxInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        int max=arr[0];
        for(int i=0; i<arr.length; i++){
            System.out.print("Enter element "+ i + ": ");
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i]> max){
                max = arr[i];
            }
        }
        System.out.println("The largest element is " + max);
        sc.close();
        
    }
}
