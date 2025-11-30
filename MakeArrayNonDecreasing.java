import java.util.Scanner;

public class MakeArrayNonDecreasing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        long[] a = new long[n]; 
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        
        long moves = 0;
        for (int i = 1; i < n; i++) {
            if (a[i] < a[i - 1]) {
                moves += a[i - 1] - a[i];
                a[i] = a[i - 1];   
            }
        }
        System.out.println(moves); // print moves 
    }
}
