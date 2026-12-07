import java.util.*;

/**
 * Q9 - Maximum Reward
 * After each purchase, every remaining item's reward drops by 1 (never below 0).
 * Return the max total reward.
 * Full statement: PROBLEMS.md
 */
public class Q9_Solution {

    public static long maxReward(int[] r) {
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
        check("example1", maxReward(new int[]{5, 2, 2, 3, 1}), 7L);
        check("example2", maxReward(new int[]{1, 1, 1}), 1L);
        check("zero", maxReward(new int[]{0}), 0L);
        check("overflow-long", maxReward(new int[]{1_000_000_000, 1_000_000_000, 1_000_000_000}), 2_999_999_997L);

        // Perf: n = 1e5
        Random rnd = new Random(42);
        int[] big = new int[100_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(1_000_000_000);
        }
        perf("n=1e5", () -> maxReward(big));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
