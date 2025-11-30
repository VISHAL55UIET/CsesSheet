import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

public class unique {
    public static void main(String[] args)   throws Exception{
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        HashSet<Integer> set = new HashSet<>(n*2);
        for (int i = 0; i < n; i++) set.add(Integer.parseInt(st.nextToken()));
        System.out.println(set.size());
    }
}
      