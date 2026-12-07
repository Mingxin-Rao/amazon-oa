import java.util.*;

/**
 * Q6 - New Delivery Center
 * 1 = center. Distance is 8-directional (max(|dr|, |dc|)). Turn exactly one 0 into 1 to minimize
 * the max distance from any cell to its nearest center. Return that minimum.
 * Full statement: PROBLEMS.md
 */
public class Q6_Solution {

    public static int minMaxDistance(int[][] grid) {
        // TODO: your code here
        return 0;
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
        check("example1", minMaxDistance(new int[][]{{1, 0, 0}, {0, 0, 0}, {0, 0, 0}}), 1);
        check("example2", minMaxDistance(new int[][]{{1, 0, 0, 0, 0}}), 1);
        check("one-zero", minMaxDistance(new int[][]{{1, 0}}), 0);
        check("two-zeros", minMaxDistance(new int[][]{{1, 0, 0}}), 1);
        check("center-already", minMaxDistance(new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}), 1);
        check("column", minMaxDistance(new int[][]{{1}, {0}, {0}, {0}, {0}, {0}}), 2);

        // Perf: 447 x 447 (~2e5 cells), single center in a corner
        int[][] g = new int[447][447];
        g[0][0] = 1;
        perf("447x447", () -> minMaxDistance(g));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
