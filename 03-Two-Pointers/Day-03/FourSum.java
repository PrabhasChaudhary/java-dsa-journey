// Given an integer array nums and an integer target, return all unique quadruplets:
// Such that:
// nums[i]+nums[j]+nums[k]+nums[l]=target

import java.util.Arrays;
import java.util.Scanner;
public class FourSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int [n];
        for(int i =0 ; i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int targ = sc.nextInt();

        for(int i =0;i<n-3;i++){
            if(i>0 && arr[i]==arr[i-1]){
                continue;
            }
            for(int j=i+1; j<n-2;j++){
                if(j>i+1 && arr[j]==arr[j-1]){
                    continue;
                }
                int k = j+1;
                int l = n-1;
                while(k<l){
                  long sum = (long)arr[i]+arr[j]+arr[k]+arr[l];
                  if(sum==targ){
                    System.out.println(arr[i]+"+"+arr[j]+"+"+arr[k]+"+"+arr[l]+"="+targ);
                    k++;
                    l--;
                    while(k<l && arr[k]==arr[k-1]){
                     k++;
                    }
                    while(k<l && arr[l]==arr[l+1]){
                        l--;
                    }
                    }
                    else if (sum<targ){
                    k++;
                }
                else{
                    l--;
                
                }
            }
        
        }
        sc.close();
    }
    }}