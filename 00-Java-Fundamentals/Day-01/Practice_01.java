import java.util.Scanner;

public class Practice_01 {

// 1. Take two numbers and print their sum, difference, product and remainder.
// 2. Check whether a number is even or odd.
// 3. Find the largest of two numbers using relational operators.
// 4. Check whether a person is eligible to vote using logical operators.
// 5. Swap two numbers using a third variable.

// public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter two numbers:");
//     int a = sc.nextInt();
//     int b = sc.nextInt();
//     System.out.println("SUM :" + (a+b));
//     System.out.println("Difference:" + (a-b));
//     System.out.println("Product:" + (a*b));
//     System.out.println("Redmainder:" + (a%b));
//     }

// public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter number to check");
//         int num = sc.nextInt();
//         String res = (num %2 == 0 )?"Even":"Odd";
//         System.out.println(res);
//     }

// public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("FIND LARGEST NUMBER");
//         System.out.print("Enter 2 numbers to check :");
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int res = (a>b)?a:b;
//         System.out.println("LARGEST Number :"+ res);
//     }

// public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter you age :");
//         int age = sc.nextInt();
//         System.out.println((age>=18)?"Eligible":"NOT eligible");
//         sc.close();
//     }

//  public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the first number :");
//         int num1 = sc.nextInt();
//         System.out.println("Enter the second number:");
//         int num2 = sc.nextInt();
//         int c = num1 ;
//         num1 = num2 ;
//         num2 = c ;
//         System.out.println("FIRST NUMBER IS " + num1 + " SECOND NUMBER IS "+num2);
//         sc.close();
//     }

// public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the first number :");
//         int num1 = sc.nextInt();
//         System.out.println("Enter the second number:");
//         int num2 = sc.nextInt();
//         num1 = num1^num2 ;
//         num2 = num1^num2;
//         num1 = num1^num2;
//         System.out.println("FIRST NUMBER IS " + num1 + " SECOND NUMBER IS "+num2);
//         sc.close();
    

// Intermediate Level
// 6. Find the largest of three numbers.
// 7. Check whether a number is divisible by both 5 and 11.
// 8. Print the last digit of a number.
// 9. Remove the last digit of a number.
// 10. Find the output of a++ + ++a.

// public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         System.out.println((a>=b && a>=c)?a:((b>=a&&b>=c)?b:c));
//         sc.close();

// public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         int larg = Math.max(a, Math.max(b,c));
//         System.out.println(larg);
//         sc.close();
//     }


//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         if (num % 5 ==0 && num % 11 ==0){
//             System.out.println(num+" IS DIVISIBLE BY BOTH 5 AND 11");
//         }
//         else{
//             System.out.println("NOT DIVISIBLE");
//         }
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         System.out.println(num%10);
//         System.out.println(num/10);
//         sc.close();
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         System.out.println(num++);
//         System.out.println(++num);
//     }

     public static void main(String[] args){
        // DSA Level
// 11. Check whether a number is a power of 2 using bitwise operators.
// 12. Find the unique element in an array using XOR.
// 13. Check whether a number is odd using n & 1.
// 14. Swap two numbers using XOR.
// 15. Find the maximum of two numbers using the ternary operator.

Scanner sc = new Scanner(System.in);
//         // power of 2 in bit are 1 = 0001 
//         //                       2 = 0010
//                             //  4 =  0100   
//                             //  8 =  1000
//         // we will use the concept of n and (n-1) XOR is 0000 then its a power of 2 
//         System.out.println("Enter to checck the number:");
//         int a = sc.nextInt();
//         if (a>0){
//             if ((a & (a-1)) == 0 ){
//                 System.out.println( a + " is power OF 2");
//             }
//             else{
//                 System.out.println( a + " is not a power of 2");
//             }
//         }
//         else{
//             System.out.println("PLEASE ENTER A VALID NUMBER");
//         }

//  13 Check whether a number is odd using n & 1.
        //    Now to solve odd number n 3 = 0011 5 = 0101 7 = 0111 all the last digit is 1 and in even its 0 so if we ADD(&) 0001 if it gives 0 at last then its even else its odd     
        int a = sc.nextInt();
        String res = ((a & 0001) == 0)?"Even":"Odd";
        System.out.println(res);
//         }
// }

sc.close();

}
}

