import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class CoinPilesFast {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        int t = Integer.parseInt(reader.readLine());
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < t; i++) {
            String[] parts = reader.readLine().split(" ");
            long a = Long.parseLong(parts[0]);
            long b = Long.parseLong(parts[1]);

            if ((a + b) % 3 != 0) {
                result.append("NO\n");
            } else if (Math.min(a, b) * 2 < Math.max(a, b)) {
                result.append("NO\n");
            } else {
                result.append("YES\n");
            }
        }

        System.out.print(result);
    }
}
