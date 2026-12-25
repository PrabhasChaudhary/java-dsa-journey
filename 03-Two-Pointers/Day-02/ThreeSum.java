// Given an integer array nums, return all unique triplets [nums[i], nums[j], nums[k]] such that:
// nums[i]+nums[j]+nums[k]=0
import java.util.Arrays;
import java.util.Scanner;
public class ThreeSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int [n];
        for(int i =0 ; i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i =0 ; i<n-2;i++){
            if (i > 0 && arr[i] == arr[i - 1]){
                continue;
            }
           
            int j = i+1;
            int k =n-1;
            while(j<k){
                int sum = arr[i]+arr[j]+arr[k];
                if(sum==0){
                    System.out.println(arr[i]+"+"+arr[j]+"+"+arr[k]+"= 0");
                    j++;
                    k--;
                    while(j < k && arr[j] == arr[j-1]){
                             j++;
                            }

                     while(j < k && arr[k] == arr[k+1]){
                              k--;
                              }}
                else if (sum<0){
                    j++;
                }
                else{
                    k--;
                }
            }
        }
        sc.close();
    }
}
