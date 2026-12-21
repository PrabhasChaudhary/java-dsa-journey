import java.util.Scanner;
public class Loops{
//     public static void main(String[] args){
//         for (int i = 0 ; i < 10;i++){
//             if (i%2==0){
//             System.out.println(i);
//             }
//         }
//     }
                //    OR
// import java.util.Scanner;

//     public static void main(String[] args){
//         for (int i = 0 ; i < 10; i += 2){
//             System.out.println(i);
//         }
//     }
// 

// Example 3: Sum of first 10 natural numbers

// import java.util.Scanner;
//         public static void main(String[] args){
//             Scanner sc = new Scanner(System.in);
//         // int sum = 0;
//         // for (int i=0 ; i<=10;i++) {
//         //     sum += i;
//         // }
//         // System.out.println(sum);
//         int n = sc.nextInt();
//         int count = 0;
//         int i = 0 ;
//         while (n!=0){
//             n /= 10;
//             count += 1;
//         }
//         System.out.println(count);
//         sc.close();
//     }
//   

// Sum of all digits

// import java.util.Scanner;
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         num = Math.abs(num);      this is for negative number
//         int sum = 0;
//         while(num != 0){
//            int last = num % 10;
//            num = num / 10 ;
//            sum += last; 
//         }
//             System.out.println(sum);
//     }
// 
// Reverse a number  

public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
 int num = sc.nextInt();
int rem = 0;
int rev = 0;
 while(num!=0){
 rem = num %10 ;
 rev = rev * 10 + rem;
 num /= 10 ; 
    }
 System.out.println(rev);
 sc.close();
   }
// 

// Check Whether a Number is Palindrome

// import java.util.Scanner;
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         int org = num;
//         int last = 0 ;
//         int rev = 0;
//         while(num !=0){
//             last = num % 10;
//             rev = rev *10 + last;
//             num /=10; 
//         }
//         System.out.println(rev);
//         String res = (org == rev)?"PALINDROME":"Not Palindrome";
//         System.out.println(res);
//     }
// 

// Try writing a program to check whether a number is an Armstrong number.
// Example: 153 = 1³ + 5³ + 3³ = 153

// import java.util.Scanner;

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         int org = num;
//         int arm = 0 ;
//         int last = 0;
//         while (num!=0){
//            last = num % 10;
//            arm += (last*last*last);
//            num /= 10;
//         }
//         System.out.println((org == arm)?"ARMSTRONG":"NOT ARMSTRONG");
//     }
// 

// now using power function :

// import java.util.Scanner;

//     public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         int arm = 0;
//         int last = 0;
//         int org = num;
//         int count = String.valueOf(num).length();
//         while(num != 0){
//             last = num %10;
//             arm += (int) Math.pow(last, count);
//             num /=10;
//         }
//         System.out.println(arm);
//         System.out.println((org==arm)?("ARMSTRONG"):("NOT ARMSTRONG"));
//     }
// 


// Find largest digit in a number:

// import java.util.Scanner;

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         num = Math.abs(num);
//         int larg = 0;
//         int last = 0;
//         while(num != 0){
//             last = num%10;
//             if (last>larg){
//                 larg = last;
//             }
//             num /= 10;
//         }
//         System.out.println(larg);
//     }
// 
//  SMALLER NUMBER

// import java.util.Scanner;

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         num = Math.abs(num);
//         int small = num%10;
//         int last = 0;
//         while(num != 0){
//             last = num%10;
//             if (last<small){
//                 small = last;
//             }
//             num /= 10;
//         }
//         System.out.println(small);
//    
// }

// Factorial of a Number  n! = n* n-1 n-2 n-3 .....3..2...1

// import java.util.Scanner;

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         int res = 1;
//         while (num!=0){
//             res *= num ;
//             --num;
//         }
//         System.out.println(res);
//     
// }


    // star pattern

    // import java.util.Scanner;

    //     public static void main(String[] args){
    //         Scanner sc = new Scanner(System.in);
    //         int num = sc.nextInt();
    //         for (int i =num; i>=1; --i){
                
    //             for (int j=1; j<=i; j++){

    //                 System.out.print("*");
    //             }
    //             System.out.println();
    //         
    //     }
    // }


    // Pyramid Pattern  spcae = n-i and star = 2*i-1

    // import java.util.Scanner;

    //     public static void main(String[] args){
    //         Scanner sc = new Scanner(System.in);
    //         int n = sc.nextInt();
    //         for (int i = 1; i<=n; i++){
            
    //             for (int j=1;j<=n-i;j++){
    //                 System.out.print(" ");
    //             }
    //             for (int k=1;k<=2*i-1;k++){
    //                 System.out.print("*");
    //             }
    //             System.out.println();
    //         }
    //         for(int i=n-1; i>=1 ;i--){
               
    //             for (int j=1;j <= n-i;j++){
    //                 System.out.print(" ");
    //             }
    //             for ( int k=1;k<=2*i-1;k++){
    //                 System.out.print("*");
    //             }
    //             System.out.println();
    //         }
    }
