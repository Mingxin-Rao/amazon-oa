import java.util.*;

/**
 * Q2 - Pick Minimum, Remove Neighbors
 * Repeatedly take the smallest unmarked element (ties: smallest index), add it to the score,
 * and mark it plus its two original neighbors. Return the score.
 * Full statement: PROBLEMS.md
 */
public class Q2_Solution {

    public static long findScore(int[] nums) {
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
        check("example1", findScore(new int[]{2, 1, 3, 4, 5, 2}), 7L);
        check("example2", findScore(new int[]{2, 3, 5, 1, 3, 2}), 5L);
        check("single", findScore(new int[]{5}), 5L);
        check("all-equal-tie-by-index", findScore(new int[]{1, 1, 1, 1}), 2L);

        // Overflow + perf: n = 1e5, all values 1e6 -> 50000 picks * 1e6 = 5e10
        int[] big = new int[100_000];
        Arrays.fill(big, 1_000_000);
        perf("n=1e5", () -> check("overflow-long", findScore(big), 50_000_000_000L));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
