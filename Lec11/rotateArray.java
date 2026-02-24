import java.util.Scanner;
class Solution {
   
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();

        int [] nums = new int [n];

        for(int i=0; i<nums.length; i++){
            nums[i] = sc.nextInt();
        }

        int last = nums[n - 1];

        for(int k=1; k<=3; k++){
            for(int i=n-1; i>0; i--){
                nums[i]=nums[i-1];
            }
        }
        nums[0]= last;
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i] + " ");
        }
        sc.close();
    }
}