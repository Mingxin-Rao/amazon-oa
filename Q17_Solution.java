import java.util.*;

/**
 * Q17 - Sort One Window, Maximize Lexicographically
 * p is a permutation of 1..n. Sort exactly one window of length k ascending.
 * Return the lexicographically largest result.
 * Full statement: PROBLEMS.md
 */
public class Q17_Solution {

    public static int[] maxAfterSort(int[] p, int k) {
        // TODO: your code here
        return new int[0];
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
        check("example1", maxAfterSort(new int[]{1, 3, 2, 4}, 2), new int[]{1, 3, 2, 4});
        check("example2", maxAfterSort(new int[]{3, 2, 1}, 2), new int[]{3, 1, 2});
        check("k=1", maxAfterSort(new int[]{2, 1, 3}, 1), new int[]{2, 1, 3});
        check("k=n", maxAfterSort(new int[]{3, 1, 2}, 3), new int[]{1, 2, 3});
        check("has-increasing-run", maxAfterSort(new int[]{2, 1, 3}, 2), new int[]{2, 1, 3});
        check("strictly-decreasing", maxAfterSort(new int[]{4, 3, 2, 1}, 3), new int[]{4, 1, 2, 3});

        // Perf: n = 1e5 strictly decreasing, k = 5e4
        int n = 100_000;
        int[] big = new int[n];
        for (int i = 0; i < n; i++) {
            big[i] = n - i;
        }
        perf("n=1e5", () -> maxAfterSort(big, 50_000));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
