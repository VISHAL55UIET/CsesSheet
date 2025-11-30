import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Chars{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long x = Long.parseLong(st.nextToken());
            long y = Long.parseLong(st.nextToken());

            long ans;
            if (x >= y) {
                if (y % 2 == 0) {
                    ans = (y * y) + x;   // direct C++ translation
                } else {
                    ans = ((y - 1) * (y - 1)) + x;
                }
            } else {
                if (x % 2 == 0) {
                    ans = ((x - 1) * (x - 1)) + y;
                } else {
                    ans = (x * x) - y + 1;
                }
            }
            sb.append(ans).append("\n");
        }

        System.out.print(sb.toString());
    }
}
