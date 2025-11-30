import java.util.Scanner;

public class nmissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long sum = (long) n * (n + 1) / 2;

        for (int i = 0; i < n - 1; i++) {
            int x = sc.nextInt();
            sum -= x;
        }

        System.out.println(sum);
    }
}
