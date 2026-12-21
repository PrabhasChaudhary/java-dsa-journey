
// 4. Four Types of Methods

// Type 1: No Parameters, No Return Value

// public class Methods{
//     public static void prin(){
//         System.out.println("hello method");
//     }
//     public static void main(String[] args){
//         prin();
//     }
// }

// Type 2:Parameters, No Return Value

// public class Methods{
//     public static void add(int a , int b){
//         int c = a+b;
//         System.out.println(c);
//     }
//     public static void main(String[] args){
//         add(5,4);
//     }
// }

// // Type 3: No Parameters, Return Value
// public class Methods{
//     public static float val(){
//         final float pi = 3.1415f;
//         return pi;
//     }
//     public static void main(String[] args){
//         float x = val();
//         float area = x * 5;
//         System.out.println(area);
//     }
// }

// Java Methods – Practice Set 1
// Create a method that accepts an integer and returns its square.
// Create a method that accepts an integer and returns its cube.
// Create a method that accepts two integers and returns the greater number.
// Create a method that checks whether a number is positive, negative, or zero.
// Create a method that accepts the radius and returns the area of a circle.

import java.util.Scanner;
public class Methods{
    public static int sq(int a){
        return a*a;
    }
    public static int cub(int a){
        return a*a*a;
    }
    public static int great(int a, int b){
        return Math.max(a,b);
    }
    public static String check(int a){
        return ((a>0)?"Positive":((a==0)?"ZERO":"NEGATIVE"));
    }
    public static double area(int a){
        return (3.1415*sq(a));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int radius = sc.nextInt();
        int cube = cub(radius);
        int big = great(radius,10);
        String str = check(radius);
        double ar = area(radius);
        System.out.println(cube);
        System.out.println(big);
        System.out.println(ar);
        System.out.println(str);
    
    sc.close();
}
}