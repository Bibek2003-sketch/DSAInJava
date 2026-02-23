import java.util.Scanner;
public class printwithfunction {
    
    static void display(int[] arr){
     
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }  
        
        
    
    }
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the length of the array: ");
    int n = sc.nextInt();
    int [] arr = new int[n];
        
    for(int i=0; i<arr.length; i++){
        arr[i] = sc.nextInt();
    }

        display(arr);
    }
    
}
