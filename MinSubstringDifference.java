import java.util.*;
public class MinSubstringDifference {
    public static void asquare(Scanner sc) {
        int n = sc.nextInt();
        String s = sc.next();

        int totalA = 0, totalB = 0;
        for (char c : s.toCharArray()) {
            if (c == 'a') totalA++;
            else totalB++;
        }

        int target = totalA - totalB;

        if (target == 0) {
            System.out.println(0);
            return;
        }

        int[] diff = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            diff[i] = diff[i - 1] + (s.charAt(i - 1) == 'a' ? 1 : -1);
        }

        Map<Integer, Integer> map = new HashMap<>();
        int ans = n + 1;
        map.put(0, 0);

        for (int i = 1; i <= n; i++) {
            int needed = diff[i] - target;
            if (map.containsKey(needed)) {
                int len = i - map.get(needed);
                ans = Math.min(ans, len);
            }

            // Only store the first occurrence (to ensure minimum length)
            map.putIfAbsent(diff[i], i);
        }

        if (ans == n + 1) ans = n;

        if (ans == n) {
            System.out.println("-1");
        } else {
            System.out.println(ans);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            asquare(sc);
        }
    }

 }
