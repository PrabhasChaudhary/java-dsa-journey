// 1. Create an integer array containing 5 numbers and print it.
// 2. Create an array of 10 integers using new.
// 3. Print the length of an array.
// 4. Print the first element of an array.
// 5. Print the last element using arr.length.
// 6. Print all elements using a for loop.
// 7. Print all elements using a while loop.
// 8. Print all elements using an enhanced for loop.
// 9. Update the third element of an array.
// 10. Find the sum of the first and last elements.


// 1

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4,5};
//         for (int x : arr){
//             System.out.println(x);
//         }
//     }
// }

// 2
// import java.util.Scanner;

// public class Basic_arr{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int[] arr = new int[5];
//         for (int i=0;i<5;i++){
//             arr[i] = sc.nextInt(); 
//         }
//         for( int x : arr){
//             System.out.print(x+" ");
//         }
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4};
//         System.out.println(arr.length);
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = new int[5];
//         arr[0]=1;
//         arr[1]=2;
//         arr[2]=3;
//         arr[3]=4;
//         arr[4]=5;
//         System.out.println(arr[0]);
//         System.out.println(arr[arr.length-1]);
//         }
// }

// Level 2 – Intermediate
// 11. Create an array of 5 integers and print elements at even indexes.
// 12. Print elements in reverse order.
// 13. Count the number of elements in an array greater than 50.
// 14. Find the sum of all array elements.
// 15. Find the average of all elements.
// 16. Count even and odd elements.
// 17. Create an array and copy its reference into another variable. Modify one and observe the result.
// 18. Create two separate arrays with identical values and compare them using == and Arrays.equals().

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = new int[5];
//         arr[0]=1;
//         arr[1]=2;
//         arr[2]=3;
//         arr[3]=4;
//         arr[4]=5;

//         for(int i =0 ;i<=arr.length; i+=2){
//             System.out.println(arr[i]);
//         }
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr ={1,2,3,4};
//         for (int i = arr.length-1;i>=0;--i){
//             System.out.println(arr[i]);
//         }
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//          int[] arr ={10,75,30,50,60,35};
//          for(int i=0;i<=arr.length-1;i++){
//             if(arr[i]>=50){
//                 System.out.println(arr[i]);
//             }
//          }
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr= {1,2,3,4,5};
//         int sum =0;
//         for(int i =0 ; i<=arr.length-1;i++){
//             sum += arr[i];
//         }
//         double avg = sum/arr.length;
//         System.out.println(sum);
//         System.out.println(avg);
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr= {1,2,3,4,5,6,7,8};
//         int even =0;
//         int odd = 0;   
//         for (int i = 0; i<=arr.length-1; ++i ){
//             if(arr[i]%2==0){
//                 even += 1;
//                 System.out.println(arr[i] + " IS EVEN");
//             }
//             else{
//                 odd +=1;
//                 System.out.println(arr[i] + " IS ODD");
//             }
//         }
//         System.out.println("TOTAL ODD COUNT : "+odd);
//         System.out.println("TOTAL EVEN COUNT :"+even);
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4};
//         int[] ref = arr;
//     for(int x : arr){
//         System.out.println(x);
//     }
//     ref[0]=5;
//     for(int x : arr){
//         System.out.println(x);
//     }
//     }
// }
// import java.util.Arrays;

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr1 = {1,2,3,4};                                         
//         int[] arr2 = {1,2,3,4};
//         System.out.println(arr1==arr2);
//         System.out.println(Arrays.equals(arr1,arr2));
//     }
// }

// Level 1 – Beginner:
// 2. Take N integers as input and print them.
// 4. Print an array using a while loop.
// 5. Print an array using an enhanced for loop.
// 6. Print an array using Arrays.toString().

// import java.util.Scanner;
// public class Basic_arr{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i = 0 ; i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int x: arr){
//             System.out.print(x+" ");
//         }
//     }
// }

// import java.util.Scanner;
// public class Basic_arr{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         int i = 0;
//         while (i<arr.length){
//             arr[i]=sc.nextInt();
//             i++;
//         }
//         int j=0;
//         while (j<arr.length){
//             System.out.print(arr[j]+" ");
//             j++;
//         }

//     }
// }

// import java.util.Arrays;
// import java.util.Scanner;
// public class Basic_arr{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int[][] arr = {{1,2,3,4}
//         ,{2,3,4,5} };
//         System.out.println(Arrays.deepToString(arr));
        
//     }
// }

// 7. Print array elements in reverse order.
// 8. Print elements at even indexes.
// 9. Print elements at odd indexes.
// 10. Read and print an array of double values.

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4,5};
//         for (int i = (arr.length-1); i>=0;--i){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4,5};
//         for (int i = 0 ;i<=arr.length;i+=2){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4,5};
//         for (int i = 1 ;i<arr.length;i+=2){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// 11. Take N numbers as input and calculate their sum.
// 12. Take N numbers and print only even elements.
// 13. Take N numbers and count positive and negative elements.


// import java.util.Scanner;

// public class Basic_arr{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for (int i=0 ; i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int sum =0 ;
//         int i =0;
//         while(i<n){
//             sum +=arr[i];
//             i++;
//         }
//         System.out.println(sum);
//     }
// }

// import java.util.Scanner;
// public class Basic_arr{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for (int i =0 ; i<arr.length;i++){
//             arr[i]= sc.nextInt();
//         }
//         int i = 0 ;
//           int pos =0;
//             int neg =0; 
//             int zer =0;
//         while(i<arr.length){
//             if (arr[i]%2==0){
//                 System.out.println("Even"+arr[i]);
//             }
//             if (arr[i]<0){
//                 neg++;
//             }
//             else if (arr[i]>0){
//                 pos++;
//             }
//             else{
//                 zer++;
//             }
//             ++i;
//         }
//         System.out.println(neg+" "+pos+" "+zer);
//      }
// }

// 14. Read two arrays and print both.
// 15. Read an array and update every element by multiplying it by 2.

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr1 = {1,2,3,4};
//         int[] arr2 = {2,3,4,5};
//         for (int x:arr2){
//         System.out.print(x);            
//         }
//         System.out.println();
//          for (int x:arr1){
//         System.out.print(x);            
//         }
//     }
// }

// public class Basic_arr{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4};
//         for (int i = 0 ; i<arr.length;i++){
//         arr[i]*=2;
//         }
//         for( int x: arr){
//             System.out.print(x+" ");
//         }
//     }
// }

// 16. Take multiple test cases and print each array. and sum and multiple;

import java.util.Scanner;
public class Basic_arr{

    public static void print(int []arr){
        for(int i =0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
     System.out.println();
    }

    public static void sum(int[] arr){
        int sum = 0;
        for (int i = 0 ; i <arr.length;i++){
           sum +=arr[i];
        }
        System.out.println("Sum :" + sum);
    }

    public static void multi(int[] arr){
        int multi = 1;
        for (int i = 0 ; i< arr.length; i++){
            multi *= arr[i];
        }
        System.out.println("Multiply :"+multi);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int tc = sc.nextInt();
        
        for(int i =0 ; i<tc;i++){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int j =0 ; j<arr.length;j++){
                arr[j]=sc.nextInt();
            }
             System.out.print("Test Case "+(i+1)+" :");
             print(arr);
             sum(arr);
             multi(arr);
        }
        sc.close();
    }    
    }

// 18. Read a 2D array and print it using Arrays.deepToString().

// import java.util.Arrays;

// public class Basic_arr{
//     public static void main(String[] args){
//         int[][] arr={
//             {1 ,2 ,3 ,4},
//             {4 ,5 ,6 ,7}
//         } ;
//         System.out.println(Arrays.deepToString(arr));
//     }
//  }


// import java.util.Arrays;
// import java.util.Scanner;

// public class Basic_arr{
     
//     public static void print(int[] arr){
//         for (int x: arr){
//             System.out.print(x+" ");
//         }
//     }
//     public static int[] inputarr(Scanner sc , int n){
//         int[] arr = new int[n];
//         for (int i = 0 ; i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
//         return arr;
//     }
    
