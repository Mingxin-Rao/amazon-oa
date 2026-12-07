import java.util.*;

/**
 * Q16 - Merge Strings With Minimum Conflicts
 * Interleave s1 and s2 keeping each string's order. Placing a char costs the number of
 * already-placed chars strictly greater than it. Return the min total cost.
 * Full statement: PROBLEMS.md
 */
public class Q16_Solution {

    public static long minConflicts(String s1, String s2) {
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
        check("example1", minConflicts("ba", "a"), 1L);
        check("example2", minConflicts("ab", "cd"), 0L);
        check("single-each", minConflicts("z", "a"), 0L);
        check("same-strings", minConflicts("cba", "cba"), 9L);
        check("prefer-small-first", minConflicts("b", "aa"), 0L);

        // Perf: 2000 x 2000 DP (answer can reach ~8e6, still fits int; return long anyway)
        Random rnd = new Random(42);
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < 2000; i++) {
            a.append((char) ('a' + rnd.nextInt(26)));
            b.append((char) ('a' + rnd.nextInt(26)));
        }
        String s1 = a.toString();
        String s2 = b.toString();
        perf("2000x2000", () -> minConflicts(s1, s2));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
