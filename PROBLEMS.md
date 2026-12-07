# Amazon SDE OA — Problem Set (18)

These problems are reconstructed from short recollections in public interview posts; they are not official statements.
Problems marked **(reconstructed)** had very thin source descriptions, so the rules below are one self-consistent version.
Every sample output was checked with a brute-force script.

---

## Q1. Inventory Allocation
`inventory` units are sold. `bids[i] = {customerId, quantity, bid, timestamp}`.
- Higher bid is served first.
- Customers with the same bid: if remaining inventory covers the group's total quantity, everyone gets their full quantity; otherwise units are handed out round-robin by timestamp, 1 unit per customer per turn, until inventory runs out.

Return the IDs of customers who receive **zero** units, sorted ascending.

**Constraints:** `0 ≤ n ≤ 1e5`, `1 ≤ quantity, bid, timestamp ≤ 1e9`, `0 ≤ inventory ≤ 1e9`, IDs and timestamps unique.

```
inventory = 18, bids = [[1,5,5,0],[2,7,8,1],[3,7,5,1],[4,10,3,3]]  -> [4]
inventory = 3,  bids = [[1,2,10,5],[2,1,10,2],[3,4,10,9],[4,1,10,7]] -> [3]
```

## Q2. Pick Minimum, Remove Neighbors
Repeat until every element is marked: choose the smallest unmarked element (ties: smallest index), add its value to the score, then mark it and its two adjacent elements (by original index). Return the score.

**Constraints:** `1 ≤ n ≤ 1e5`, `1 ≤ nums[i] ≤ 1e6`.

```
nums = [2,1,3,4,5,2] -> 7
nums = [2,3,5,1,3,2] -> 5
```

## Q3. Truck Splitting (reconstructed)
`trucks[i]` is a truck's capacity, `packages[j]` a package weight. Any truck with capacity `c ≥ 2` may be split into two trucks of capacity `floor(c/2)` each, any number of times. Each truck carries at most one package whose weight is ≤ its capacity. Return whether every package can be delivered.

**Constraints:** `1 ≤ n, m ≤ 1e5`, `1 ≤ trucks[i], packages[j] ≤ 1e9`.

```
trucks = [8], packages = [4,2,2] -> true   (8 -> 4,4 ; 4 -> 2,2)
trucks = [8], packages = [4,4,2] -> false
```

## Q4. Prefix Anagram Segments
For every prefix of lowercase string `s`, return the maximum `k` such that the prefix can be cut into `k` contiguous segments that all have identical letter counts.

**Constraints:** `1 ≤ |s| ≤ 1e5`.

```
s = "abba"   -> [1,1,1,2]
s = "abcabc" -> [1,1,1,1,1,2]
```

## Q5. Uncovered Element Weights
Given `arr` and intervals `[l, r]` (0-indexed, inclusive). Build `B` by concatenating `arr[l..r]` for every interval, in order (an index covered twice appears twice). For every index **not covered by any interval**, its weight is the number of elements in `B` strictly smaller than `arr[i]`. Return the sum of these weights.

**Constraints:** `1 ≤ n, m ≤ 1e5`, `1 ≤ arr[i] ≤ 1e9`. The answer may exceed `int`.

```
arr = [5,1,4,2,3], intervals = [[1,2],[2,3]] -> 6   (B = [1,4,4,2]; 5 -> 4, 3 -> 2)
arr = [3,1,2],     intervals = [[1,1],[1,2]] -> 3   (B = [1,1,2]; 3 -> 3)
```

## Q6. New Delivery Center
Grid of 0/1, where 1 is a delivery center (at least one 1 and one 0 exist). Distance is 8-directional (Chebyshev: `max(|dr|, |dc|)`). Turn exactly one 0 into a 1 to minimize the maximum, over all cells, of the distance to the nearest center. Return that minimum.

**Constraints:** `1 ≤ rows * cols ≤ 2e5`.

```
[[1,0,0],
 [0,0,0],
 [0,0,0]]   -> 1   (new center at (1,1))

[[1,0,0,0,0]] -> 1 (new center at (0,3))
```

## Q7. Minimal Repeating Segment
Given lowercase `s` and `segmentSize`, build a string `t` of length `segmentSize` so that `t` repeated `r` times contains each letter at least as many times as `s` does. Minimize `r`; among those, return the lexicographically smallest `t`. Return `""` if impossible.

**Constraints:** `1 ≤ |s|, segmentSize ≤ 1e5`.

```
s = "aabbbc", segmentSize = 4 -> "abbc"   (r = 2)
s = "zzz",    segmentSize = 4 -> "azzz"   (r = 1)
```

## Q8. Minimum Valid Groups
Put every index of `nums` into a group so that all indices in a group hold the same value, and any two group sizes differ by at most 1. Return the minimum number of groups.

**Constraints:** `1 ≤ n ≤ 1e5`, `1 ≤ nums[i] ≤ 1e9`.

```
nums = [3,2,3,2,3]       -> 2
nums = [10,10,10,3,1,1]  -> 4
```

## Q9. Maximum Reward
Items have rewards `r[i]`. You buy items one at a time; after each purchase, every remaining item's reward drops by 1 (never below 0). Return the maximum total reward if you buy all items in the best order.

**Constraints:** `1 ≤ n ≤ 1e5`, `0 ≤ r[i] ≤ 1e9`. Use `long`.

```
r = [5,2,2,3,1] -> 7
r = [1,1,1]     -> 1
```

## Q10. Primary / Backup Server Pairing (reconstructed)
Form any number of disjoint pairs (primary, backup) with `memory[backup] ≥ memory[primary]`. System capacity is the sum of all primaries' memory. Return the maximum capacity.

**Constraints:** `1 ≤ n ≤ 2e5`, `1 ≤ memory[i] ≤ 1e9`. Use `long`.

```
memory = [2,4,3,1,2] -> 5
memory = [1,2,1,2]   -> 3
```

## Q11. Ship Packages
`warehouses[i]` is the warehouse of package `i`. In one operation you ship either two packages from **different** warehouses, or a single package. Return the minimum number of operations.

**Constraints:** `1 ≤ n ≤ 1e5`, `1 ≤ warehouses[i] ≤ 1e9`.

```
warehouses = [1,1,2,3] -> 2
warehouses = [1,1,1,2] -> 3
```

## Q12. Maximum Bandwidth Channels
Choose `k` distinct **ordered** pairs `(x, y)` of nodes (`x = y` allowed; `(x,y)` and `(y,x)` are different). A pair's bandwidth is `bandwidth[x] + bandwidth[y]`. Return the maximum total bandwidth.

**Constraints:** `1 ≤ n ≤ 1e5`, `1 ≤ bandwidth[i] ≤ 1e5`, `1 ≤ k ≤ min(n², 1e10)`. Use `long`; a heap of size `k` will TLE.

```
bandwidth = [1,2,3], k = 3 -> 16   (6 + 5 + 5)
bandwidth = [5,5],   k = 4 -> 40
```

## Q13. Offer Period Detection
Count subarrays `[l, r]` with length ≥ 3 such that `min(p[l], p[r]) > max(p[l+1..r-1])`.

**Constraints:** `1 ≤ n ≤ 1e5`, `1 ≤ p[i] ≤ 1e9`.

```
p = [3,1,2,4] -> 2   ([3,1,2] and [3,1,2,4])
p = [1,2,3]   -> 0
```

## Q14. Make Non-Decreasing
One operation: pick any contiguous subarray and add a positive integer `x` to all of its elements; the cost is `x`. Return the minimum total cost to make the array non-decreasing.

**Constraints:** `1 ≤ n ≤ 1e5`, `1 ≤ a[i] ≤ 1e9`. Use `long`.

```
a = [3,1,2]     -> 2
a = [5,4,3,2,1] -> 4
```

## Q15. Circular Delivery Route
`m` warehouses form a circle. `dist[i]` is the travel time between warehouse `i+1` and `i+2` (the last entry connects `m` back to `1`). Start at warehouse 1 and visit `requests` in order, always taking the shorter direction. Return the total time.

**Constraints:** `2 ≤ m ≤ 1e5`, `1 ≤ |requests| ≤ 1e5`, `1 ≤ dist[i] ≤ 1e9`. Use `long`.

```
m = 4, dist = [1,2,3,4], requests = [3,1] -> 6
m = 3, dist = [5,5,5],   requests = [1,2] -> 5
```

## Q16. Merge Strings With Minimum Conflicts
Interleave `s1` and `s2` (keeping each string's own order). When a character is placed, its conflict count is the number of already-placed characters strictly greater than it. Return the minimum total conflicts.

**Constraints:** `1 ≤ |s1|, |s2| ≤ 2000`, lowercase letters.

```
s1 = "ba", s2 = "a"  -> 1   ("aba")
s1 = "ab", s2 = "cd" -> 0
```

## Q17. Sort One Window, Maximize Lexicographically
`p` is a permutation of `1..n`. You must choose exactly one window of length `k` and sort it ascending. Return the lexicographically largest resulting array.

**Constraints:** `1 ≤ k ≤ n ≤ 1e5`.

```
p = [1,3,2,4], k = 2 -> [1,3,2,4]
p = [3,2,1],   k = 2 -> [3,1,2]
```

## Q18. Maximum Coins From K Consecutive Bags (LC 3413)
Bags sit on a number line. `coins[i] = [l, r, c]` means every bag at positions `l..r` holds `c` coins; segments do not overlap; all other bags are empty. Return the maximum coins collectable from `k` consecutive bags.

**Constraints:** `1 ≤ |coins| ≤ 1e5`, `1 ≤ l ≤ r ≤ 1e9`, `1 ≤ c ≤ 1000`, `1 ≤ k ≤ 1e9`. Use `long`.

```
coins = [[8,10,1],[1,3,2],[5,6,4]], k = 4 -> 10
coins = [[1,10,3]], k = 2                 -> 6
```
