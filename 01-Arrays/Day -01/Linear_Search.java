// find the first occurrence

// import java.util.Scanner;
// public class Linear_Search {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         int targ = sc.nextInt();
//         int ind =-1;

//         for(int i = 0 ; i<n;i++){
//             arr[i]= sc.nextInt();
//         }
//         for(int i =0;i<n;i++){  
//             if (targ==arr[i]){
//                 ind =i;
//                 break;
//             }
//         }
//          if (ind != -1){
//             System.out.println("Element Found at "+ind+" index");
//         }
//         else{
//             System.out.println("\nElement not found");
//         }
//         sc.close();
//     }
    
// }

// Find the last occurrence

// import java.util.Scanner;
// public class Linear_Search{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i =0;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int targ = sc.nextInt();
//         int pos = -1;
//         for (int i =arr.length-1;i>=0;i--){
//             if(targ == arr[i]){
//                 pos =i;
//                 break;
//             }
//         }
//         if(pos!=-1){
//             System.out.println("Element Found at "+pos+" index");
//         }
//         else{
//             System.out.println("Elment missing");
//         }
//         sc.close();
//     }
// }

// Count occurrences

// import java.util.Scanner;
// public class Linear_Search{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i]= sc.nextInt();
//         }
//         int count =0;
//         int targ = sc.nextInt();
//         for(int i=0;i<n;i++){
//             if(targ==arr[i]){
//                 ++count;
//             }
//         }
//         System.out.println("Count Occurrence:"+count);
//     }
// }


// Find all indices
import java.util.Scanner;
public class Linear_Search{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean found = false;
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int targ = sc.nextInt();
        for(int i =0;i<n;i++){
            if(targ==arr[i]){
                System.out.print(i+" ");
                found= true;
            }
        }
        if(!found){
            System.out.print("Element not found");
        }
        sc.close();
    }
}