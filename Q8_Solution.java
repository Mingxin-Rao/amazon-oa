import java.util.*;

/**
 * Q8 - Minimum Valid Groups
 * Group indices so each group holds one value and group sizes differ by at most 1.
 * Return the minimum number of groups.
 * Full statement: PROBLEMS.md
 */
public class Q8_Solution {

    public static int minGroups(int[] nums) {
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
        check("example1", minGroups(new int[]{3, 2, 3, 2, 3}), 2);
        check("example2", minGroups(new int[]{10, 10, 10, 3, 1, 1}), 4);
        check("single", minGroups(new int[]{7}), 1);
        check("all-distinct", minGroups(new int[]{1, 2, 3}), 3);
        check("uneven", minGroups(new int[]{1, 1, 1, 1, 1, 2, 2}), 3);
        check("large-values", minGroups(new int[]{1_000_000_000, 1_000_000_000}), 1);

        // Perf: n = 1e5, few distinct values (large frequencies)
        Random rnd = new Random(42);
        int[] big = new int[100_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(3) + 1;
        }
        perf("n=1e5", () -> minGroups(big));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
