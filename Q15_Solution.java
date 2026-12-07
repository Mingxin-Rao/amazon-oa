import java.util.*;

/**
 * Q15 - Circular Delivery Route
 * dist[i] = time between warehouse i+1 and i+2 (last entry: m back to 1). Start at 1,
 * visit requests in order taking the shorter direction. Return total time.
 * Full statement: PROBLEMS.md
 */
public class Q15_Solution {

    public static long totalTime(int m, int[] dist, int[] requests) {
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
        check("example1", totalTime(4, new int[]{1, 2, 3, 4}, new int[]{3, 1}), 6L);
        check("example2", totalTime(3, new int[]{5, 5, 5}, new int[]{1, 2}), 5L);
        check("stay-at-start", totalTime(4, new int[]{1, 2, 3, 4}, new int[]{1}), 0L);
        check("overflow-long", totalTime(2, new int[]{1_000_000_000, 1_000_000_000}, new int[]{2, 1, 2}), 3_000_000_000L);

        // Perf: m = 1e5, 1e5 requests
        Random rnd = new Random(42);
        int m = 100_000;
        int[] d = new int[m];
        int[] req = new int[100_000];
        for (int i = 0; i < m; i++) {
            d[i] = rnd.nextInt(1_000_000_000) + 1;
        }
        for (int i = 0; i < req.length; i++) {
            req[i] = rnd.nextInt(m) + 1;
        }
        perf("m=1e5,q=1e5", () -> totalTime(m, d, req));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
