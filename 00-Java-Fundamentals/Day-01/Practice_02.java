// import java.util.Scanner;

// public class Practice_02 {
    
// // Level 1: Basic
// // 1. Find the length of a String using length().
// // 2. Print the first character using charAt().
// // 3. Print the last character using charAt().
// // 4. Convert a String into uppercase using toUpperCase().
// // 5. Convert a String into lowercase using toLowerCase().
// // 6. Check whether two Strings are equal using equals().
// // 7. Compare two Strings ignoring case using equalsIgnoreCase().
// // 8. Check whether a String is empty using isEmpty().
// // 9. Check whether a String contains a particular word using contains().
// // 10. Remove leading and trailing spaces using trim().

// //  public static void main(String[] args){
// //         Scanner sc = new Scanner(System.in);
// //         String name = sc.nextLine();
// //         int len = name.length();
// //         System.out.println(len);
// //         System.out.println(name.charAt(2));
// //         System.out.println(name.charAt(len-1));
// //         System.out.println(name.toUpperCase());
// //         System.out.println(name.toLowerCase());
// //         String name1 = sc.nextLine();
// //         if((name).equalsIgnoreCase(name1)){
// //             System.out.println("EQUAL");
// //         }
// //         else{
// //             System.out.println("NOT EQUAL");
// //         }
// //         System.out.println((name1.isEmpty()));
// //         System.out.println(name.contains("jav"));
// //         System.out.println(name.trim()); 

//     // }

// // Level 2: Intermediate
// // 11. Extract the first 5 characters using substring().
// // 12. Extract the last 3 characters using substring().
// // 13. Find the first occurrence of a character using indexOf().
// // 14. Find the last occurrence of a character using lastIndexOf().
// // 15. Replace all occurrences of a with b using replace().
// // 16. Replace the first occurrence of a word using replaceFirst().
// // 17. Check whether a String starts with "Java" using startsWith().
// // 18. Check whether a String ends with ".java" using endsWith().
// // 19. Split a sentence into words using split().
// // 20. Join multiple Strings using join().

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String name = sc.nextLine();
//         System.out.println(name.substring(0,5));
//         System.out.println(name.substring(name.length()-3));
//         System.out.println(name.indexOf('a'));
//         System.out.println(name.lastIndexOf('a'));
//         System.out.println(name.replace('a','o'));
        
//         String s1 = "I";
//         String s2 = "Love";
//         String s3 = "Java";

//         String res = String.join(" " ,s1,s2,s3);
//         System.out.println(res);

//         sc.close();
//     }
// }

// Create a Simple Calculator (Switch)

import java.util.Scanner;

public class Practice_02{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
                System.out.print("Enter first number: ");
                int num1 = sc.nextInt();
                System.out.print("Enter Second number: ");
                int num2 = sc.nextInt();
                System.out.print("Enter operator (+, -, *, /, %): ");
                char op = sc.next().charAt(0);
        switch (op){
            case '+' :
                System.out.println(num1+num2);
                break;
            case '-' :
                System.out.println(num1-num2);
                break;
            case '*' :
                System.out.println(num1*num2);
                break;
            case '%' :
                System.out.println(num1%num2);
                break;  
            case '/' :
                System.out.println(num1/num2);
                break;    
            default :
                System.out.println("INVALID COMMAND");
                break;
        }

        sc.close();
   }
}