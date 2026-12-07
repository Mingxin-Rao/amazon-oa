import java.util.*;

/**
 * Q4 - Prefix Anagram Segments
 * For every prefix of s, return the max k such that the prefix splits into k contiguous segments
 * with identical letter counts.
 * Full statement: PROBLEMS.md
 */
public class Q4_Solution {

    public static int[] prefixSegments(String s) {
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
        check("example1", prefixSegments("abba"), new int[]{1, 1, 1, 2});
        check("example2", prefixSegments("abcabc"), new int[]{1, 1, 1, 1, 1, 2});
        check("single", prefixSegments("a"), new int[]{1});
        check("all-same", prefixSegments("aaaa"), new int[]{1, 2, 3, 4});
        check("mixed", prefixSegments("aabbab"), new int[]{1, 2, 1, 1, 1, 1});

        // Perf: n = 1e5 of 'a' -> answer[i] = i + 1 (worst case for divisor enumeration)
        String big = "a".repeat(100_000);
        int[] exp = new int[100_000];
        for (int i = 0; i < exp.length; i++) {
            exp[i] = i + 1;
        }
        perf("n=1e5", () -> check("perf-all-a", prefixSegments(big), exp));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
