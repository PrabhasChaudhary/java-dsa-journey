import java.util.Scanner;
public class Second_Smallest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int small = Integer.MAX_VALUE;
        int sec = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]<small){
                sec= small;
                small=arr[i];
            }
            else if (arr[i]<sec && arr[i]!=small){
                sec =arr[i];
            }
        }
        if(sec==Integer.MAX_VALUE){
             System.out.println("Second Smallest: -1");
        } else {
            System.out.println("Second Smallest: " + sec);
        }
        sc.close();
    }
}
