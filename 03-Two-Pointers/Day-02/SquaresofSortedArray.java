// Given an integer array nums sorted in non-decreasing order, return an array of the squares of each number, also sorted in non-decreasing order.
// Input:
// nums = [-4, -1, 0, 3, 10]

// Output:
// [0, 1, 9, 16, 100]

import java.util.Scanner;
public class SquaresofSortedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] org = new int[n];
        for(int i =0;i<n;i++){
            org[i]=sc.nextInt();
        }
        int[] sq = new int[n];
        int i = 0;
        int j = n-1;
        int k =n-1;
        while(i<=j){
            int first =(org[i]*org[i]);
            int sec =(org[j]*org[j]);
           if(first>sec){
               sq[k] = first;
               i++;
           }
           else{
            sq[k]= sec;
            j--;
           }
           k--;
        }
        for(int x:sq){
            System.out.print(x+" ");
        }
        sc.close();
    }
}
