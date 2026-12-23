// // Insertion in an array using 2nd array
// import java.util.Scanner;
// public class Insertion_in_Array{
//     public static void main(String[] args){
//         Scanner sc= new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int ind = sc.nextInt();
//         int val = sc.nextInt();
//         int[] newarr = new int[n+1];

//         for(int i =0;i<ind;i++){
//             newarr[i]= arr[i];
//         }
//         newarr[ind]=val;

//         for(int i=ind;i<n;i++){
//             newarr[i+1]=arr[i];
//         }
//         for(int x: newarr){
//             System.out.print(x+" ");
//         }
//         sc.close();
//     }
    
// }

// Now solve the same problem using the same array (without creating a second array).

// Conditions:
// - Don't create newarr.
// - Shift elements towards the right.
// - Use a single loop for shifting.
// - Insert the value at the given index.

import java.util.Scanner;
import java.util.Arrays;
public class Insertion_in_Array{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ind = sc.nextInt();
        int val = sc.nextInt();
        arr = Arrays.copyOf(arr,n+1);
        for(int i=n;i>ind;i--){
            arr[i]=arr[i-1];
        }
        arr[ind] = val;
        for(int x:arr){
            System.out.print(x+" ");
        }

        sc.close();
    }
} 


