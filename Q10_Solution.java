import java.util.*;

/**
 * Q10 - Primary / Backup Server Pairing (reconstructed)
 * Form disjoint pairs with memory[backup] >= memory[primary]; capacity = sum of primaries.
 * Return the max capacity.
 * Full statement: PROBLEMS.md
 */
public class Q10_Solution {

    public static long maxCapacity(int[] memory) {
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
        check("example1", maxCapacity(new int[]{2, 4, 3, 1, 2}), 5L);
        check("example2", maxCapacity(new int[]{1, 2, 1, 2}), 3L);
        check("single", maxCapacity(new int[]{5}), 0L);
        int[] six = new int[6];
        Arrays.fill(six, 1_000_000_000);
        check("overflow-long", maxCapacity(six), 3_000_000_000L);

        // Perf: n = 2e5
        Random rnd = new Random(42);
        int[] big = new int[200_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(1_000_000_000) + 1;
        }
        perf("n=2e5", () -> maxCapacity(big));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
