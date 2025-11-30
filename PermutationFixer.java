import java.util.*;

public class PermutationFixer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] freq = new int[n + 1]; 

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x >= 1 && x <= n) {
                freq[x]++;
            }
        }

        int changes = 0;
        for (int i = 1; i <= n; i++) {
            if (freq[i] == 0) {
                changes++; 
            }
        }

        System.out.println(changes);
    }
}
