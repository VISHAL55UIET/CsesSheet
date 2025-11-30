import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SubarraySumSlidingWindow {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String[] firstLine = reader.readLine().split(" ");
        int n = Integer.parseInt(firstLine[0]);
        long x = Long.parseLong(firstLine[1]);

        String[] elements = reader.readLine().split(" ");
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(elements[i]);
        }

        int start = 0;
        long sum = 0;
        long count = 0;

        for (int end = 0; end < n; end++) {
            sum += a[end];
            while (sum > x && start <= end) {
                sum -= a[start];
                start++;
            }

            if (sum == x) {
                count++;
            }
        }

        System.out.println(count);
    }
}
