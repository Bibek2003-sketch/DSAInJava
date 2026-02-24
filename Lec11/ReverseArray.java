import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array: ");
        int n = sc.nextInt();

        int [] arr = new int [n];

        for(int i=0; i<arr.length; i++){
            System.out.print("Enter element " + (i+1) + ": ");
            arr[i]=sc.nextInt();
        }
        System.out.print("Original array: ");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        //reverse array
        int left = 0;
        int right = arr.length-1;
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

        System.out.println();
        System.out.print("Reversed array: ");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
