// #	Problem	                           Pattern	                    Difficulty
// 1	Reverse Array	                        Opposite	                Easy
// 2	Check Palindrome Array	                Opposite	                Easy
// 3	Two Sum in Sorted Array	                Opposite	                Easy
// 4	Remove Duplicates	                    Same Direction	            Easy
// 5	Move Zeroes                           	Same Direction	            Easy
// 6	Container With Most Water	            Opposite	                Medium
// 7	3Sum	                                Multiple Pointers       	Medium
// 8	Trapping Rain Water	                    Two Pointers            	Hard

import java.util.Scanner;
public class ReverseArray {
    public static int[] input(Scanner sc, int n ){
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        return arr;
    }
    public static void print(int[] arr){
        for(int x: arr){
            System.out.print(x+" ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = input(sc,n);
        int i =0;
        int j = arr.length-1;
        while(i<=j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        print(arr);
        sc.close();
    }
}

