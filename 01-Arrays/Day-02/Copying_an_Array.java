import java.util.Arrays;
public class Copying_an_Array {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int[] newarr = Arrays.copyOf(arr,arr.length);
        int[] b = arr;
        for(int x:newarr){
            System.out.print(x+" ");
        }
        System.out.println();
        for(int x:b){
            System.out.print(x+" ");
        }
        // b[1] =99;
        newarr[1]=99;
        System.out.println();
        for(int x : arr){
            System.out.print(x+" ");
        }


    }
}
