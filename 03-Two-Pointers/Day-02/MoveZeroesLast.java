// Given an integer array nums, move all 0s to the end of the array while maintaining the relative order of all non-zero elements.
// You must perform this operation in-place, without making a copy of the array.
import java.util.Scanner;
public class MoveZeroesLast {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i =0;
        int j = 0;
        while(j<n){
            if(arr[j]!=0){
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
            }
            j++;
        }
        for(int x : arr){
           System.out.print(x+" ");
        }
        sc.close();
    }
}  