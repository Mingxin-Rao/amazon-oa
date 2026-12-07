import java.util.*;

/**
 * Q3 - Truck Splitting (reconstructed)
 * A truck of capacity c >= 2 may be split into two trucks of capacity floor(c/2), any number of times.
 * Each truck carries at most one package with weight <= capacity. Can every package be delivered?
 * Full statement: PROBLEMS.md
 */
public class Q3_Solution {

    public static boolean canDeliver(int[] trucks, int[] packages) {
        // TODO: your code here
        return false;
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
        check("example1", canDeliver(new int[]{8}, new int[]{4, 2, 2}), true);
        check("example2", canDeliver(new int[]{8}, new int[]{4, 4, 2}), false);
        check("package-too-heavy", canDeliver(new int[]{3}, new int[]{4}), false);
        check("cannot-split-1", canDeliver(new int[]{1}, new int[]{1, 1}), false);
        check("single", canDeliver(new int[]{1}, new int[]{1}), true);

        // 1e9 split 10 times -> 1024 trucks of 976562
        int[] p1024 = new int[1024];
        Arrays.fill(p1024, 976_562);
        check("deep-split-1024", canDeliver(new int[]{1_000_000_000}, p1024), true);
        int[] p1025 = new int[1025];
        Arrays.fill(p1025, 976_562);
        check("deep-split-1025", canDeliver(new int[]{1_000_000_000}, p1025), false);

        // Perf: n = m = 1e5
        Random rnd = new Random(42);
        int[] t = new int[100_000];
        int[] p = new int[100_000];
        for (int i = 0; i < t.length; i++) {
            t[i] = rnd.nextInt(1_000_000_000) + 1;
            p[i] = rnd.nextInt(1_000_000) + 1;
        }
        perf("n=m=1e5", () -> canDeliver(t, p));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
