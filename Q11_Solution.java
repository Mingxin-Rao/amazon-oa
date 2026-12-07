import java.util.*;

/**
 * Q11 - Ship Packages
 * One operation ships two packages from different warehouses, or one package.
 * Return the minimum number of operations.
 * Full statement: PROBLEMS.md
 */
public class Q11_Solution {

    public static int minOperations(int[] warehouses) {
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
        check("example1", minOperations(new int[]{1, 1, 2, 3}), 2);
        check("example2", minOperations(new int[]{1, 1, 1, 2}), 3);
        check("single", minOperations(new int[]{7}), 1);
        check("all-distinct-odd", minOperations(new int[]{1, 2, 3, 4, 5}), 3);
        check("all-same", minOperations(new int[]{7, 7, 7}), 3);
        check("large-ids", minOperations(new int[]{1_000_000_000, 999_999_999}), 1);

        // Perf: n = 1e5
        Random rnd = new Random(42);
        int[] big = new int[100_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(1_000_000_000) + 1;
        }
        perf("n=1e5", () -> minOperations(big));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
