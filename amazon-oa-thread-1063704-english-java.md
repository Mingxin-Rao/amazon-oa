# Amazon OA — English Problem Statements and Java Solutions

Source: [1Point3Acres thread 1063704](https://www.1point3acres.com/home/thread/1063704)

This file complements the [Chinese structured notes](./amazon-oa-thread-1063704-整理.md). The English statements below are paraphrased rather than copied verbatim. When the source post is ambiguous, the assumption used by the Java solution is stated explicitly.

All snippets assume:

```java
import java.util.*;
```

## 1. Maximum Twin Sum of a Linked List

### English problem

Given the head of an even-length linked list, node `i` is paired with node `n - 1 - i`. Return the maximum sum among all twin pairs.

### Java

```java
class Solution {
    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode reversed = reverse(slow);
        int answer = Integer.MIN_VALUE;
        ListNode left = head;
        ListNode right = reversed;

        while (right != null) {
            answer = Math.max(answer, left.val + right.val);
            left = left.next;
            right = right.next;
        }
        return answer;
    }

    private ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
```

Time `O(n)`, extra space `O(1)`.

---

## 2. Minimum Days to Deliver All Parcels

### English problem

`parcels[i]` is the number of parcels at location `i`. On one day, choose a positive number and subtract it from every location that still has parcels, without making any count negative. Return the minimum number of days needed to reduce every count to zero.

### Java

```java
class Solution {
    public int minimumDays(int[] parcels) {
        Set<Integer> positiveCounts = new HashSet<>();

        for (int count : parcels) {
            if (count > 0) {
                positiveCounts.add(count);
            }
        }
        return positiveCounts.size();
    }
}
```

The answer is the number of distinct positive values. Time `O(n)`, space `O(n)`.

---

## 3. Substring With Largest Variance

### English problem

The variance of a substring is the largest difference between the occurrence counts of any two characters that both appear in that substring. Return the largest variance among all substrings.

### Java

```java
class Solution {
    public int largestVariance(String s) {
        int[] total = new int[26];
        for (int i = 0; i < s.length(); i++) {
            total[s.charAt(i) - 'a']++;
        }

        int answer = 0;

        for (int major = 0; major < 26; major++) {
            for (int minor = 0; minor < 26; minor++) {
                if (major == minor || total[major] == 0 || total[minor] == 0) {
                    continue;
                }

                int difference = 0;
                int minorCount = 0;
                int remainingMinor = total[minor];

                for (int i = 0; i < s.length(); i++) {
                    int current = s.charAt(i) - 'a';

                    if (current == major) {
                        difference++;
                    } else if (current == minor) {
                        difference--;
                        minorCount++;
                        remainingMinor--;
                    } else {
                        continue;
                    }

                    if (minorCount > 0) {
                        answer = Math.max(answer, difference);
                    }

                    if (difference < 0 && remainingMinor > 0) {
                        difference = 0;
                        minorCount = 0;
                    }
                }
            }
        }
        return answer;
    }
}
```

Time `O(26² × n)`, space `O(1)`.

---

## 4. Minimum Adjacent Swaps to Make a String Palindromic

### Assumption

The source only says “minimum swaps to make a binary string palindrome.” This solution assumes only adjacent swaps are allowed. Return `-1` when no palindrome can be formed.

### English problem

Given a string, return the minimum number of adjacent swaps needed to rearrange it into a palindrome. If no palindromic permutation exists, return `-1`.

### Java

```java
class Solution {
    public long minAdjacentSwaps(String s) {
        int[] frequency = new int[256];
        for (int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i)]++;
        }

        int odd = 0;
        for (int count : frequency) {
            if ((count & 1) == 1) {
                odd++;
            }
        }
        if (odd > 1) {
            return -1;
        }

        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        long swaps = 0;

        while (left < right) {
            if (chars[left] == chars[right]) {
                left++;
                right--;
                continue;
            }

            int match = right;
            while (match > left && chars[match] != chars[left]) {
                match--;
            }

            if (match == left) {
                swap(chars, left, left + 1);
                swaps++;
            } else {
                while (match < right) {
                    swap(chars, match, match + 1);
                    match++;
                    swaps++;
                }
                left++;
                right--;
            }
        }
        return swaps;
    }

    private void swap(char[] chars, int i, int j) {
        char temporary = chars[i];
        chars[i] = chars[j];
        chars[j] = temporary;
    }
}
```

Time `O(n²)`, space `O(1)` besides the character array.

---

## 5. Number of Smooth Descent Periods of a Stock

### English problem

A smooth descent period is a non-empty contiguous segment in which every price after the first is exactly one less than the previous price. Return the total number of smooth descent periods.

### Java

```java
class Solution {
    public long getDescentPeriods(int[] prices) {
        long answer = 0;
        long currentLength = 0;

        for (int i = 0; i < prices.length; i++) {
            if (i > 0 && prices[i - 1] - prices[i] == 1) {
                currentLength++;
            } else {
                currentLength = 1;
            }
            answer += currentLength;
        }
        return answer;
    }
}
```

Time `O(n)`, space `O(1)`.

---

## 6. Count Segments Whose Weight Difference Is at Most K

### Assumption

The source mixes “segment no more than k” and “warehouse weight difference.” This solution interprets the task as counting contiguous subarrays for which `max - min <= k`.

### English problem

Given an integer array `weights` and an integer `k`, return the number of non-empty contiguous subarrays whose maximum value minus minimum value is at most `k`.

### Java

```java
class Solution {
    public long countValidSegments(int[] weights, int k) {
        Deque<Integer> maximums = new ArrayDeque<>();
        Deque<Integer> minimums = new ArrayDeque<>();
        int left = 0;
        long answer = 0;

        for (int right = 0; right < weights.length; right++) {
            while (!maximums.isEmpty()
                    && weights[maximums.peekLast()] <= weights[right]) {
                maximums.pollLast();
            }
            maximums.offerLast(right);

            while (!minimums.isEmpty()
                    && weights[minimums.peekLast()] >= weights[right]) {
                minimums.pollLast();
            }
            minimums.offerLast(right);

            while ((long) weights[maximums.peekFirst()]
                    - weights[minimums.peekFirst()] > k) {
                if (maximums.peekFirst() == left) {
                    maximums.pollFirst();
                }
                if (minimums.peekFirst() == left) {
                    minimums.pollFirst();
                }
                left++;
            }

            answer += right - left + 1L;
        }
        return answer;
    }
}
```

Time `O(n)`, space `O(n)`.

---

## 7. Sum of Subarray Ranges

### English problem

The range of a subarray is its maximum value minus its minimum value. Return the sum of the ranges of all non-empty contiguous subarrays.

### Java

```java
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfMaximums(nums) - sumOfMinimums(nums);
    }

    private long sumOfMinimums(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        long sum = 0;

        for (int right = 0; right <= nums.length; right++) {
            while (!stack.isEmpty()
                    && (right == nums.length
                    || nums[stack.peek()] >= nums[right])) {
                int index = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                sum += (long) nums[index] * (index - left) * (right - index);
            }
            if (right < nums.length) {
                stack.push(right);
            }
        }
        return sum;
    }

    private long sumOfMaximums(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        long sum = 0;

        for (int right = 0; right <= nums.length; right++) {
            while (!stack.isEmpty()
                    && (right == nums.length
                    || nums[stack.peek()] <= nums[right])) {
                int index = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                sum += (long) nums[index] * (index - left) * (right - index);
            }
            if (right < nums.length) {
                stack.push(right);
            }
        }
        return sum;
    }
}
```

Time `O(n)`, space `O(n)`.

---

## 8. Maximum Quality Sent Through Channels

### English problem

Distribute all packet values among `channels` non-empty channels. The quality of a channel is the median of its packet values, and total quality is the sum of all channel qualities. Return the maximum total quality, rounded up to the nearest integer.

### Java

```java
class Solution {
    public long maximumQuality(int[] packets, int channels) {
        Arrays.sort(packets);
        int combinedSize = packets.length - channels + 1;
        long answer = 0;

        for (int i = combinedSize; i < packets.length; i++) {
            answer += packets[i];
        }

        if ((combinedSize & 1) == 1) {
            answer += packets[combinedSize / 2];
        } else {
            int rightMiddle = combinedSize / 2;
            long middleSum = (long) packets[rightMiddle - 1]
                    + packets[rightMiddle];
            answer += (middleSum + 1) / 2;
        }
        return answer;
    }
}
```

Optimal grouping: use the `channels - 1` largest packets as singleton channels and place all remaining packets in the final channel. Time `O(n log n)`.

---

## 9. Optimal Utilization

### English problem

Each foreground application and background application is represented as `[id, memory]`. Choose one application from each list so their total memory does not exceed `capacity` and is as large as possible. Return every ID pair that reaches the optimal total.

### Java

```java
class Solution {
    public List<int[]> optimalUtilization(
            int capacity,
            int[][] foreground,
            int[][] background) {

        Arrays.sort(background, Comparator.comparingInt(item -> item[1]));
        List<int[]> answer = new ArrayList<>();
        int best = -1;

        for (int[] front : foreground) {
            int target = capacity - front[1];
            int index = upperBound(background, target) - 1;

            if (index < 0) {
                continue;
            }

            int total = front[1] + background[index][1];
            if (total < best) {
                continue;
            }
            if (total > best) {
                best = total;
                answer.clear();
            }

            int memory = background[index][1];
            while (index >= 0 && background[index][1] == memory) {
                answer.add(new int[] {front[0], background[index][0]});
                index--;
            }
        }
        return answer;
    }

    private int upperBound(int[][] applications, int target) {
        int left = 0;
        int right = applications.length;

        while (left < right) {
            int middle = left + (right - left) / 2;
            if (applications[middle][1] <= target) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return left;
    }
}
```

Time `O(m log m + n log m + output)`.

---

## 10. Maximum Package Weight After Merging

### Assumption

A package may merge into its right neighbor when its weight is strictly smaller than the current merged weight on the right.

### English problem

Given package weights in order, repeatedly merge a package with the package immediately to its right when the left package is lighter. The merged package has their combined weight. Return the largest weight obtainable.

### Java

```java
class Solution {
    public long maximumFinalWeight(int[] weights) {
        long merged = weights[weights.length - 1];
        long answer = merged;

        for (int i = weights.length - 2; i >= 0; i--) {
            if (weights[i] < merged) {
                merged += weights[i];
            } else {
                merged = weights[i];
            }
            answer = Math.max(answer, merged);
        }
        return answer;
    }
}
```

Time `O(n)`, space `O(1)`.

---

## 11. Sum of Total Strength of Wizards / Power of All Subarrays

### English problem

For every non-empty contiguous subarray, define its power as `minimum(subarray) × sum(subarray)`. Return the sum of the powers of all subarrays modulo `1_000_000_007`.

### Java

```java
class Solution {
    private static final long MOD = 1_000_000_007L;

    public int totalStrength(int[] strength) {
        int n = strength.length;
        int[] previousLess = new int[n];
        int[] nextLessOrEqual = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty()
                    && strength[stack.peek()] >= strength[i]) {
                stack.pop();
            }
            previousLess[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty()
                    && strength[stack.peek()] > strength[i]) {
                stack.pop();
            }
            nextLessOrEqual[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = (prefix[i] + strength[i]) % MOD;
        }

        long[] prefixOfPrefix = new long[n + 2];
        for (int i = 0; i <= n; i++) {
            prefixOfPrefix[i + 1]
                    = (prefixOfPrefix[i] + prefix[i]) % MOD;
        }

        long answer = 0;

        for (int i = 0; i < n; i++) {
            int left = previousLess[i];
            int right = nextLessOrEqual[i];

            long rightPrefixSum = difference(
                    prefixOfPrefix[right + 1],
                    prefixOfPrefix[i + 1]);
            long leftPrefixSum = difference(
                    prefixOfPrefix[i + 1],
                    prefixOfPrefix[left + 1]);

            long totalSubarraySums = (
                    rightPrefixSum * (i - left)
                    - leftPrefixSum * (right - i)) % MOD;

            answer = (answer
                    + strength[i] * totalSubarraySums) % MOD;
        }

        return (int) ((answer + MOD) % MOD);
    }

    private long difference(long first, long second) {
        return (first - second + MOD) % MOD;
    }
}
```

Time `O(n)`, space `O(n)`.

---

## 12. Maximum Number of Robots Within Budget / Valid Server Cluster

### English problem

For a contiguous cluster `[l, r]`, power consumption is:

```text
max(bootPower[l..r])
+ (r - l + 1) × sum(processingPower[l..r])
```

Return the maximum cluster length whose consumption does not exceed `maxPower`.

### Java

```java
class Solution {
    public int maximumServers(
            int[] bootPower,
            int[] processingPower,
            long maxPower) {

        Deque<Integer> maximumBoot = new ArrayDeque<>();
        long processingSum = 0;
        int left = 0;
        int answer = 0;

        for (int right = 0; right < bootPower.length; right++) {
            processingSum += processingPower[right];

            while (!maximumBoot.isEmpty()
                    && bootPower[maximumBoot.peekLast()] <= bootPower[right]) {
                maximumBoot.pollLast();
            }
            maximumBoot.offerLast(right);

            while (left <= right
                    && bootPower[maximumBoot.peekFirst()]
                    + (right - left + 1L) * processingSum > maxPower) {
                if (maximumBoot.peekFirst() == left) {
                    maximumBoot.pollFirst();
                }
                processingSum -= processingPower[left];
                left++;
            }

            answer = Math.max(answer, right - left + 1);
        }
        return answer;
    }
}
```

Time `O(n)`, space `O(n)`.

---

## 13. Maximum Subarray Length With Product 1

### Assumption

The source gives only the title. This implementation assumes the array contains `-1`, `0`, and `1`, and asks for the longest contiguous subarray whose product is exactly `1`.

### English problem

Given an array containing only `-1`, `0`, and `1`, return the maximum length of a contiguous subarray whose product is `1`.

### Java

```java
class Solution {
    public int maximumLengthWithProductOne(int[] nums) {
        int[] earliest = new int[] {-1, Integer.MAX_VALUE};
        int negativeParity = 0;
        int answer = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                earliest[0] = i;
                earliest[1] = Integer.MAX_VALUE;
                negativeParity = 0;
                continue;
            }

            if (nums[i] == -1) {
                negativeParity ^= 1;
            }

            if (earliest[negativeParity] != Integer.MAX_VALUE) {
                answer = Math.max(answer, i - earliest[negativeParity]);
            } else {
                earliest[negativeParity] = i;
            }
        }
        return answer;
    }
}
```

Time `O(n)`, space `O(1)`.

---

## 14. Minimum Adjacent Swaps to Group All Zeros and Ones

### English problem

Given a binary array, use adjacent swaps to group all zeros on one side and all ones on the other. Either order is allowed. Return the minimum number of swaps.

### Java

```java
class Solution {
    public long minimumSwaps(int[] nums) {
        long zerosSeen = 0;
        long onesSeen = 0;
        long swapsForZerosFirst = 0;
        long swapsForOnesFirst = 0;

        for (int value : nums) {
            if (value == 0) {
                swapsForZerosFirst += onesSeen;
                zerosSeen++;
            } else {
                swapsForOnesFirst += zerosSeen;
                onesSeen++;
            }
        }
        return Math.min(swapsForZerosFirst, swapsForOnesFirst);
    }
}
```

Time `O(n)`, space `O(1)`.

---

## 15. Password Strength

### English problem

The strength of a password is the sum, over every non-empty substring, of the number of distinct characters in that substring. Return the password strength.

### Java

```java
class Solution {
    public long passwordStrength(String password) {
        int[] lastPosition = new int[Character.MAX_VALUE + 1];
        Arrays.fill(lastPosition, -1);

        long answer = 0;
        int n = password.length();

        for (int i = 0; i < n; i++) {
            char current = password.charAt(i);
            answer += (long) (i - lastPosition[current]) * (n - i);
            lastPosition[current] = i;
        }
        return answer;
    }
}
```

For `"good"`, the answer is `16`. Time `O(n)`, space `O(1)` relative to the fixed Java `char` alphabet.

---

## 16. Move the Minimum to the Front and Maximum to the Back

### English problem

All values in the array are distinct. In one operation, swap two adjacent elements. Return the minimum operations needed to move the minimum value to index `0` and the maximum value to index `n - 1`.

### Java

```java
class Solution {
    public int minimumSwaps(int[] nums) {
        int minimumIndex = 0;
        int maximumIndex = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[minimumIndex]) {
                minimumIndex = i;
            }
            if (nums[i] > nums[maximumIndex]) {
                maximumIndex = i;
            }
        }

        int answer = minimumIndex + nums.length - 1 - maximumIndex;
        if (maximumIndex < minimumIndex) {
            answer--;
        }
        return answer;
    }
}
```

Time `O(n)`, space `O(1)`.

---

## 17. INSERT / SHIP Package Queue

### English problem

Process queries on a package queue:

- `INSERT id`: append `id` to the queue.
- `SHIP -`: remove and return the earliest three package IDs.

For each `SHIP`, return the three IDs in queue order. If fewer than three packages are available, return `["N/A"]` and leave the queue unchanged.

### Java

```java
class Solution {
    public List<List<String>> performQueries(List<List<String>> queries) {
        Deque<String> packages = new ArrayDeque<>();
        List<List<String>> answer = new ArrayList<>();

        for (List<String> query : queries) {
            String operation = query.get(0);

            if (operation.equals("INSERT")) {
                packages.offerLast(query.get(1));
            } else if (operation.equals("SHIP")) {
                if (packages.size() < 3) {
                    answer.add(List.of("N/A"));
                } else {
                    List<String> shipment = new ArrayList<>(3);
                    shipment.add(packages.pollFirst());
                    shipment.add(packages.pollFirst());
                    shipment.add(packages.pollFirst());
                    answer.add(shipment);
                }
            }
        }
        return answer;
    }
}
```

Amortized time `O(1)` per query, excluding the returned output.

---

## 18. Lexicographically Smallest Beautiful String / DNA Sequencing

### English problem

Given a string `s` using the first `k` lowercase letters, find the lexicographically smallest string that is strictly greater than `s`, uses the same alphabet, and contains no palindromic substring of length two or three. Return an empty string if none exists.

### Java

```java
class Solution {
    public String smallestBeautifulString(String s, int k) {
        char[] chars = s.toCharArray();
        char limit = (char) ('a' + k);

        for (int index = chars.length - 1; index >= 0; index--) {
            for (char candidate = (char) (chars[index] + 1);
                    candidate < limit;
                    candidate++) {

                if (!isValid(chars, index, candidate)) {
                    continue;
                }

                chars[index] = candidate;
                if (fillSmallestSuffix(chars, index + 1, limit)) {
                    return new String(chars);
                }
            }
        }
        return "";
    }

    private boolean fillSmallestSuffix(
            char[] chars,
            int start,
            char limit) {

        for (int index = start; index < chars.length; index++) {
            boolean placed = false;

            for (char candidate = 'a'; candidate < limit; candidate++) {
                if (isValid(chars, index, candidate)) {
                    chars[index] = candidate;
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                return false;
            }
        }
        return true;
    }

    private boolean isValid(char[] chars, int index, char candidate) {
        if (index >= 1 && chars[index - 1] == candidate) {
            return false;
        }
        if (index >= 2 && chars[index - 2] == candidate) {
            return false;
        }
        return true;
    }
}
```

Time `O(n × k)`, space `O(n)` for the character array.

---

## 19. Sum of MEX Values of All Subarrays

### Assumption

The source only says “MEX array of array.” This version returns the sum of the MEX of every non-empty contiguous subarray.

### English problem

The MEX of an array is the smallest non-negative integer not present in it. Return the sum of the MEX values of all non-empty contiguous subarrays.

### Java — baseline solution

```java
class Solution {
    public long sumOfSubarrayMex(int[] nums) {
        int n = nums.length;
        long answer = 0;

        for (int left = 0; left < n; left++) {
            int[] frequency = new int[n + 2];
            int mex = 0;

            for (int right = left; right < n; right++) {
                int value = nums[right];
                if (value >= 0 && value <= n + 1) {
                    frequency[value]++;
                }

                while (frequency[mex] > 0) {
                    mex++;
                }
                answer += mex;
            }
        }
        return answer;
    }
}
```

Time `O(n²)`, space `O(n)`. A faster solution depends on the original constraints and exact requested output.

---

## 20. Find Valid Discount Coupons

### English problem

A coupon string is valid when it can be constructed using these rules:

1. The empty string is valid.
2. If `A` is valid, then `cAc` is valid for any character `c`.
3. If `A` and `B` are valid, then `AB` is valid.

Given coupon strings, determine whether each one is valid.

### Java

```java
class Solution {
    public List<Integer> findValidCoupons(List<String> coupons) {
        List<Integer> answer = new ArrayList<>(coupons.size());

        for (String coupon : coupons) {
            if (isValid(coupon)) {
                answer.add(1);
            } else {
                answer.add(0);
            }
        }
        return answer;
    }

    private boolean isValid(String coupon) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < coupon.length(); i++) {
            char current = coupon.charAt(i);

            if (!stack.isEmpty() && stack.peekLast() == current) {
                stack.pollLast();
            } else {
                stack.offerLast(current);
            }
        }
        return stack.isEmpty();
    }
}
```

Time `O(n)` per coupon, space `O(n)`.

---

## Items That Still Need the Original Prompt

The source post does not contain enough information to write trustworthy English statements or Java solutions for these entries:

- Take items from a pile;
- Vegetarian Restaurants;
- Select Three Pages in ascending order with adjacent type restrictions;
- Shift the entire array and count matches;
- Minimum Steps to Make an Array Non-Decreasing;
- Student Rank.

For these, a screenshot, function signature, constraints, or at least one complete input/output example is required.

## Useful mappings

- Maximum Twin Sum of a Linked List → LeetCode 2130
- Number of Smooth Descent Periods of a Stock → LeetCode 2110
- Substring With Largest Variance → LeetCode 2272
- Sum of Subarray Ranges → LeetCode 2104
- Sum of Total Strength of Wizards → LeetCode 2281
- Maximum Number of Robots Within Budget → LeetCode 2398
- Lexicographically Smallest Beautiful String → LeetCode 2663
