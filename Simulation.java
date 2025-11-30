import java.util.*;

public class Simulation {

    public int[] simulationResult(int[] windows, int[] queries) {
        Set<Integer> seen = new HashSet<>();
        List<Integer> cur = new ArrayList<>();
        for (int i = queries.length - 1; i >= 0; i--) {
            int q = queries[i];
            if (seen.contains(q)) continue;
            cur.add(q);
            seen.add(q);
        }

        //  for windows  windows
        for (int w : windows) {
            if (!seen.contains(w)) {
                cur.add(w);
            }
        }
        int[] result = new int[cur.size()];
        for (int i = 0; i < cur.size(); i++) {
            result[i] = cur.get(i);
        }

        return result;
    }

    public static void main(String[] args) {
        Simulation sim = new Simulation();

        int[] windows = {1, 2, 3, 4, 5};
        int[] queries = {2, 3, 2, 1};
        int[] result = sim.simulationResult(windows, queries);
        System.out.println(Arrays.toString(result));
    }
}
