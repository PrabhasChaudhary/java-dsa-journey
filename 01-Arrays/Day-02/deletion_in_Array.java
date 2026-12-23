// Approach 1: Using a New Array
// import java.util.Scanner;
// public class deletion_in_Array {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i =0 ;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int ind = sc.nextInt();
//         int[] newarr = new int[n-1];
//         for(int i =0;i<ind;i++){
//             newarr[i]=arr[i];
//         }
//         for(int i=ind;i<n-1;i++){
//             newarr[i]=arr[i+1];
//         }
//         for(int x: newarr){
//             System.out.print(x+" ");
//         }
//     }
    
// }


// Approach 2: Using a same Array

// import java.util.Scanner;
// public class deletion_in_Array {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i =0 ;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int ind = sc.nextInt();
//        for(int i =ind;i<n-1;i++){
//         arr[i]=arr[i+1];
//        }
//        for(int i=0;i<n-1;i++){
//         System.out.print(arr[i]+" ");
//        }
//         sc.close();
//     }
// }

// Delete the first occurrence of a target value

// import java.util.Scanner;
// public class deletion_in_Array {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         boolean found = false;
//         int[] arr = new int[n];
//         for(int i =0 ;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int targ = sc.nextInt();
//         for(int i=0;i<n;i++){
//             if(targ==arr[i]){
//                 for(int j=i ;j<n-1;j++){
//                     arr[j]=arr[j+1];
//                 }
//                 found = true;
//                 break;
//             }
//         }
//         if(found){
//         for(int i =0;i<n-1;i++){
//             System.out.print(arr[i]+" ");
//         }
//         }
//         else{
//         for(int x:arr){
//             System.out.print(x+" ");
//         }
//     }
//         sc.close();
//     }
// }

// Delete the All occurrence of a target value

import java.util.Scanner;
public class deletion_in_Array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean found = false;
        int[] arr = new int[n];
        int newsize = n;
        for(int i =0 ;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int targ = sc.nextInt();
        for(int i=0;i<n;i++){
            if(targ==arr[i]){
                for(int j=i ;j<n-1;j++){
                    arr[j]=arr[j+1];
                }
                newsize--;
                i--;
                found = true;
            }
        }
        if(found){
        for(int i =0;i<newsize;i++){
            System.out.print(arr[i]+" ");
        }
        }
        else{
        for(int x:arr){
            System.out.print(x+" ");
        }
    }
        sc.close();
    }
}