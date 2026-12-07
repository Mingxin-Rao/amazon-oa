import java.util.*;

/**
 * Q1 - Inventory Allocation
 * bids[i] = {customerId, quantity, bid, timestamp}
 * Return customerIds that receive ZERO units, sorted ascending (empty list if none).
 */
public class Q1_Solution {
    public static List<Integer> getUnallocatedCustomers(int[][] bids, int inventory) {
        List<Integer> ans = new ArrayList<>();
        int n = bids.length;

        Arrays.sort(bids, (a, b) -> {
            if (a[2] != b[2]) {
                return Integer.compare(b[2], a[2]);   // bid desc
            } else {
                return Integer.compare(a[3], b[3]);   // timestamp asc
            }
        });

        long inv = inventory;
        int slow = 0;
        while (slow < n) {
            int fast = slow;
            long groupSum = 0;
            while (fast < n && bids[fast][2] == bids[slow][2]) {
                groupSum += bids[fast][1];
                fast++;
            }
            int k = fast - slow;

            if (inv >= groupSum) {
                inv -= groupSum;                       // whole group fully served
            } else {
                int served = (int) Math.min(inv, k);   // first `served` people get >= 1
                for (int j = slow + served; j < n; j++) {
                    ans.add(bids[j][0]);
                }
                break;
            }
            slow = fast;
        }

        Collections.sort(ans);
        return ans;
    }

    // ---------------- test driver ----------------
    private static int pass = 0, fail = 0;

    private static void check(String name, int[][] bids, int inventory, List<Integer> expected) {
        List<Integer> got = getUnallocatedCustomers(bids, inventory);
        if (got.equals(expected)) {
            pass++;
            System.out.println("PASS  " + name);
        } else {
            fail++;
            System.out.println("FAIL  " + name + "  expected=" + expected + "  got=" + got);
        }
    }

    public static void main(String[] args) {
        // Example 1
        check("example1",
                new int[][]{{1, 5, 5, 0}, {2, 7, 8, 1}, {3, 7, 5, 1}, {4, 10, 3, 3}},
                18, List.of(4));

        // Example 2: one tied group, inventory < group size -> round-robin by timestamp
        check("example2",
                new int[][]{{1, 2, 10, 5}, {2, 1, 10, 2}, {3, 4, 10, 9}, {4, 1, 10, 7}},
                3, List.of(3));

        // Edge: empty input
        check("empty", new int[][]{}, 10, List.of());

        // Edge: single customer, fully served
        check("single-served", new int[][]{{7, 3, 1, 1}}, 5, List.of());

        // Edge: inventory exactly equals top group's total -> next group gets nothing
        check("exact-boundary",
                new int[][]{{1, 2, 9, 1}, {2, 3, 9, 2}, {3, 1, 8, 3}},
                5, List.of(3));

        // Edge: all same bid, output must be sorted by id (not by timestamp)
        check("sorted-output",
                new int[][]{{9, 5, 4, 1}, {2, 5, 4, 2}, {5, 5, 4, 3}, {1, 5, 4, 4}},
                2, List.of(1, 5));

        // Overflow: group quantity sum = 3e9 > Integer.MAX_VALUE
        check("overflow-long",
                new int[][]{{1, 1_000_000_000, 100, 1}, {2, 1_000_000_000, 100, 2},
                        {3, 1_000_000_000, 100, 3}, {4, 1, 50, 4}},
                1_000_000_000, List.of(4));

        // Perf: n = 1e5, values up to 1e9
        int n = 100_000;
        Random rnd = new Random(42);
        int[][] big = new int[n][];
        for (int i = 0; i < n; i++) {
            big[i] = new int[]{i + 1, rnd.nextInt(1_000_000_000) + 1, rnd.nextInt(1000) + 1, i};
        }
        long t0 = System.nanoTime();
        List<Integer> res = getUnallocatedCustomers(big, 1_000_000_000);
        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("perf  n=1e5  time=" + ms + "ms  resultSize=" + res.size()
                + (ms < 1000 ? "  OK" : "  TOO SLOW"));

        System.out.println("\n" + pass + " passed, " + fail + " failed");
    }
}
