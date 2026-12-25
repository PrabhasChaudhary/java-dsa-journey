// Given a sorted array, remove duplicates in-place so that every distinct element appears only once.
import java.util.Scanner;
public class RemoveDuplicatesfromSortedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i =0;
        int j =1;
        while(j<n){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];
            }
            j++;
        }
        n = i+1;
        for(int x =0;x<n; x++){
            System.out.print(arr[x]+" ");
        }
        sc.close();
    }
}


