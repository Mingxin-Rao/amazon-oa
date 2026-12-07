import java.util.*;

/**
 * Q13 - Offer Period Detection
 * Count subarrays [l, r] with length >= 3 and min(p[l], p[r]) > max(p[l+1..r-1]).
 * Full statement: PROBLEMS.md
 */
public class Q13_Solution {

    public static long countOfferPeriods(int[] p) {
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
        check("example1", countOfferPeriods(new int[]{3, 1, 2, 4}), 2L);
        check("example2", countOfferPeriods(new int[]{1, 2, 3}), 0L);
        check("single", countOfferPeriods(new int[]{5}), 0L);
        check("equal-ends", countOfferPeriods(new int[]{2, 1, 2}), 1L);
        check("all-equal", countOfferPeriods(new int[]{2, 2, 2}), 0L);
        check("plateau-inside", countOfferPeriods(new int[]{5, 1, 1, 5}), 1L);

        // Perf: n = 1e5
        Random rnd = new Random(42);
        int[] big = new int[100_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(1_000_000_000) + 1;
        }
        perf("n=1e5", () -> countOfferPeriods(big));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
