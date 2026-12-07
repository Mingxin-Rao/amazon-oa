import java.util.*;

/**
 * Q14 - Make Non-Decreasing
 * One operation adds x > 0 to a contiguous subarray at cost x.
 * Return the min total cost to make the array non-decreasing.
 * Full statement: PROBLEMS.md
 */
public class Q14_Solution {

    public static long minCost(int[] a) {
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
        check("example1", minCost(new int[]{3, 1, 2}), 2L);
        check("example2", minCost(new int[]{5, 4, 3, 2, 1}), 4L);
        check("single", minCost(new int[]{1}), 0L);
        check("already-sorted", minCost(new int[]{1, 2, 2, 3}), 0L);
        check("overflow-long", minCost(new int[]{1_000_000_000, 1, 1_000_000_000, 1, 1_000_000_000, 1}), 2_999_999_997L);

        // Perf: n = 1e5
        Random rnd = new Random(42);
        int[] big = new int[100_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(1_000_000_000) + 1;
        }
        perf("n=1e5", () -> minCost(big));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
