// Given an integer array nums and an integer val, remove all occurrences of val in-place.
import java.util.Scanner;
public class RemoveElement{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int targ = sc.nextInt();
        int i =0;
        int j =0;
        while(j<n){
            if(arr[j]!=targ){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
            j++;
        }
        n = i;
        for(int k=0;k<n;k++ ){
            System.out.print(arr[k]+" ");
        }
        sc.close();
    }
    
}

