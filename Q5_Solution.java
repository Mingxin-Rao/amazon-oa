import java.util.*;

/**
 * Q5 - Uncovered Element Weights
 * B = concatenation of arr[l..r] for every interval. For each index not covered by any interval,
 * weight = number of elements in B strictly smaller than arr[i]. Return the sum of weights.
 * Full statement: PROBLEMS.md
 */
public class Q5_Solution {

    public static long uncoveredWeightSum(int[] arr, int[][] intervals) {
        // TODO: your code here
        return 0L;
    }

    // ---------------- test driver ----------------
    private static int pass = 0, fail = 0;

    private static void check(String name, Object got, Object expected) {
        if (Objects.deepEquals(got, expected)) {
            pass++;
            System.out.println("PASS  " + name);
        } else {
            fail++;
            System.out.println("FAIL  " + name + "  expected=" + show(expected) + "  got=" + show(got));
        }
    }

    private static String show(Object o) {
        if (o instanceof int[]) {
            int[] a = (int[]) o;
            if (a.length > 20) {
                return "int[" + a.length + "]";
            }
            return Arrays.toString(a);
        }
        return String.valueOf(o);
    }

    private static void perf(String name, Runnable r) {
        long t0 = System.nanoTime();
        r.run();
        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("perf  " + name + "  time=" + ms + "ms" + (ms < 1000 ? "  OK" : "  TOO SLOW"));
    }

    public static void main(String[] args) {
        check("example1", uncoveredWeightSum(new int[]{5, 1, 4, 2, 3}, new int[][]{{1, 2}, {2, 3}}), 6L);
        check("example2", uncoveredWeightSum(new int[]{3, 1, 2}, new int[][]{{1, 1}, {1, 2}}), 3L);
        check("all-covered", uncoveredWeightSum(new int[]{1, 2, 3}, new int[][]{{0, 2}}), 0L);
        check("no-intervals", uncoveredWeightSum(new int[]{4, 1}, new int[][]{}), 0L);
        check("duplicates", uncoveredWeightSum(new int[]{2, 2, 2}, new int[][]{{0, 0}}), 0L);

        // Overflow + perf: 1e5 copies of [0, 99999] over 1e5 ones; last element 2 is uncovered
        // |B| = 1e10, weight of the 2 = 1e10  (do NOT build B explicitly)
        int[] arr = new int[100_001];
        Arrays.fill(arr, 1);
        arr[100_000] = 2;
        int[][] iv = new int[100_000][];
        for (int i = 0; i < iv.length; i++) {
            iv[i] = new int[]{0, 99_999};
        }
        perf("n=m=1e5", () -> check("overflow-long", uncoveredWeightSum(arr, iv), 10_000_000_000L));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
