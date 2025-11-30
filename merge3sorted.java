import java.lang.*;
import java.util.*;
class merge3sorted{
    static ArrayList<Integer> merge3sorted(int A[], int B[],  int C[]) {
        ArrayList<Integer> ans = new ArrayList<Integer>();
        int l1 = A.length;
        int l2 = B.length;
        int l3 = C.length;
        int i = 0, j = 0, k = 0;
        while (i < l1 || j < l2 || k < l3) {
            int a = Integer.MAX_VALUE,
                b = Integer.MAX_VALUE,
                c = Integer.MAX_VALUE;
            if (i < l1)
                a = A[i];
            if (j < l2)
                b = B[j];
            if (k < l3)
                c = C[k];
            if (a <= b && a <= c) {
                ans.add(a);
                i++;
            }
            else if (b <= a && b <= c) {
                ans.add(b);
                j++;
            }
            else {
                if (c <= a && c <= b) {
                    ans.add(c);
                    k++;
                }
            }
        }
        return ans;
    }
}

class GFG {
    public static void main(String[] args)
    {
        int[] A = { 1, 2, 3, 5 };
        int[] B = { 6, 7, 8, 9 };
        int[] C = { 10, 11, 12 };

        merge3sorted sol = new merge3sorted();
        ArrayList<Integer> final_ans
            = sol.merge3sorted(A, B, C);
        printeSorted(final_ans);
    }
    static void printeSorted(ArrayList<Integer> list)
    {
        for (Integer x : list)
            System.out.print(x + " ");
    }
}