// Given an integer array, check whether it reads the same from left to right and right to left.

import java.util.Scanner;
public class ArrayIsPalindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean pali = true;
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i =0;
        int j=arr.length-1;
        while(i<j){
            if(arr[i]==arr[j]){
                j--;
                i++;
            }
            else{
                pali=false;
                break;
            }
        }
        if(pali){
            System.out.print("Arry is A Palindrome");
        }
        else{
            System.out.print("Not a Palindrome");
        }
        sc.close();
    }
}
