import java.util.Scanner;

public class Second_Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int larg = Integer.MIN_VALUE;
        int sec = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > larg) {
                sec = larg;
                larg = arr[i];
            } else if (sec < arr[i] && arr[i] != larg) {
                sec = arr[i];
            }
        }
        if (sec == Integer.MIN_VALUE) {
            System.out.println("Second Largest: -1");
        } else {
            System.out.println("Second Largest: " + sec);
        }
        sc.close();
    }
}
