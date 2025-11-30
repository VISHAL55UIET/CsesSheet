import java.io.*;

public class PointOrientation {
    public static void main(String[] args) throws IOException {
        // Fast input/output
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int t = Integer.parseInt(br.readLine());  

        while (t-- > 0) {
            String[] parts = br.readLine().split(" ");
            long x1 = Long.parseLong(parts[0]);
            long y1 = Long.parseLong(parts[1]);
            long x2 = Long.parseLong(parts[2]);
            long y2 = Long.parseLong(parts[3]);
            long x3 = Long.parseLong(parts[4]);
            long y3 = Long.parseLong(parts[5]);
            long cross = (x2 - x1) * (y3 - y1) - (y2 - y1) * (x3 - x1);

            if (cross > 0) {
                sb.append("LEFT\n");
            } else if (cross < 0) {
                sb.append("RIGHT\n");
            } else {
                sb.append("TOUCH\n");
            }
        }
        System.out.print(sb.toString());
    }
}
