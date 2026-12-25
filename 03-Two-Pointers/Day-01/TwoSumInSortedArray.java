// Given a sorted array and a target, find two elements whose sum equals the target.
import java.util.Scanner;
public class TwoSumInSortedArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean found = false;
        int targ = sc.nextInt();
        int left = 0;
        int right = arr.length-1;
        while(left<right){
            if(arr[left]+arr[right]==targ){
                System.out.println(arr[left]+"+"+arr[right]+"="+targ);
                found = true;
                left++;
                right--;
            }
            else if (arr[left]+arr[right]<targ){
                left++;
            }
            else{
                right--;
            }
        }
        if(!found){
            System.out.print("Two Sum pair not found");
        }
        sc.close();
    }
}
