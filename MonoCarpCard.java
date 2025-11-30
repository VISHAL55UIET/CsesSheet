import java.util.*;

public class MonoCarpCard{

    public static void asquare(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        String s = sc.next();

        if (n < k) {
            for (int i = 0; i < n; i++) System.out.print("-");
            System.out.println();
            return;
        }

        long top = 0, bottom = 0, both = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '0') top++;
            else if (ch == '1') bottom++;
            else both++;
        }

        long maxTop = top + both;
        long maxBottom = bottom + both;

        for (int i = 1; i <= n; i++) {
            if ((i <= top) || (i > n - bottom) || (n == both)) {
                System.out.print("-");
            } else if ((i <= maxTop) && (i > n - maxBottom)) {
                System.out.print("?");
            } else {
                System.out.print("+");
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  // number of test cases

        while (t-- > 0) {
            asquare(sc);
        }

        sc.close();
    }
}
