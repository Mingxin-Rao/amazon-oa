# Amazon OA 题目整理（帖子 1063704）

> 来源：[近些年来整理的亚麻 OA（附题目和解题思路）](https://www.1point3acres.com/home/thread/1063704)  
> 原帖发布时间：2024-04-26  
> 说明：本文按原帖内容重新分题、纠正明显拼写并补全结构。原帖没有给出完整题面的条目会明确标注，不凭空补造约束或样例。频率 `×N` 来自原帖作者的统计。
> English statements 与 Java 解法见：[amazon-oa-thread-1063704-english-java.md](./amazon-oa-thread-1063704-english-java.md)

## 题目索引

| # | 题目 | 原帖频率 | 核心方法 |
|---:|---|---:|---|
| 1 | Maximum Twin Sum of a Linked List | ×4 | 快慢指针、反转链表 |
| 2 | Minimum Days to Deliver All Parcels | ×5 | 去重、贪心 |
| 3 | 从 Pile 中取货 | ×4 | Monotonic Stack |
| 4 | Maximum Deviation Among All Substrings | ×5 | 枚举字符对、Kadane/Prefix Sum |
| 5 | Minimum Swaps to Make Binary String Palindrome | ×3 | 贪心、双指针 |
| 6 | 连续下降评分区间计数 | ×2 | Sliding Window / 分段计数 |
| 7 | Segment No More Than K / Shipment Imbalance Variant | ×3 | Sliding Window、Min/Max Deque |
| 8 | Sum of Subarray Ranges | ×4 | Monotonic Stack |
| 9 | Maximum Sum of Channel Medians | ×2 | 排序、贪心 |
| 10 | Vegetarian Restaurants | ×1 | Min Heap（原帖信息有限） |
| 11 | Optimal Utilization / Mixed Cluster Memory | 未注明 | 排序、Two Pointers |
| 12 | Merge Packages by Weight | ×1 | 逆序贪心 / Monotonic Stack |
| 13 | Power of All Subarrays | ×2 | Monotonic Stack、二阶前缀和 |
| 14 | Maximum Length of Valid Server Cluster | ×1 | Sliding Window、Monotonic Deque |
| 15 | Maximum Subarray Length With Product 1 | ×2 | 原帖题面缺失 |
| 16 | Group All 0s and 1s With Minimum Adjacent Swaps | ×2 | 逆序对计数 |
| 17 | Password Strength | ×2 | 统计所有子串的不同字符数 |
| 18 | Move Minimum Left and Maximum Right | 未注明 | 下标计算 |
| 19 | INSERT / SHIP Package Queue | 未注明 | Queue |
| 20 | DNA Sequencing: Next Non-Palindrome String | 未注明 | 构造、Palindrome Check |
| 21 | Select Three Pages | 未注明 | 原帖题面不完整 |
| 22 | MEX of Subarrays / Array of Arrays | 未注明 | TreeSet（暴力思路） |
| 23 | Valid Discount Coupons | 未注明 | Stack / 递归结构 |
| 24 | 其余仅有关键词的题目 | 未注明 | 题面缺失 |

---

## 1. Maximum Twin Sum of a Linked List

**频率：** ×4  
**对应题：** LeetCode 2130

### 题目

给定一个长度为偶数的链表。第 `i` 个节点与倒数第 `i` 个节点构成一对，求所有配对节点值之和的最大值。

### 解法要点

1. 用快慢指针找到链表中点。
2. 断开链表并反转后半段。
3. 两个指针分别从前半段和反转后的后半段出发，逐对计算和并更新最大值。

**复杂度：** 时间 `O(n)`，额外空间 `O(1)`。

---

## 2. Minimum Days to Deliver All Parcels

**频率：** ×5

### 题目

给定数组 `parcels`，每个元素表示某地点待投递的包裹数。每天可以让所有仍有包裹的地点各减少相同的正数，且不能减成负数。求清空全部包裹所需的最少天数。

### 示例

```text
parcels = [2, 3, 4, 3, 3]
```

### 解法要点

最少天数等于数组中不同的正数数量。原因是每次都可以减去当前最小正数，使至少一种包裹数量归零。

**实现：** 用 `HashSet` 收集所有大于 `0` 的值，答案为集合大小。  
**复杂度：** 时间 `O(n)`，空间 `O(n)`。

### 参考

- [Minimum Days to Deliver All Parcels](https://leetcode.com/discuss/interview-question/1998840/amagzon-oa-minimum-days-to-deliver-all-parcels)

---

## 3. 从 Pile 中取货

**频率：** ×4

### 题目

原帖仅写明“pile 里取货”，没有提供输入、操作规则和目标函数，因此无法可靠还原完整题面。

### 解法线索

原帖指出可以用 **Monotonic Stack** 在 `O(n)` 时间内完成。

---

## 4. Maximum Deviation Among All Substrings

**频率：** ×5

### 题目

给定一个字符串。对任意子串和其中两个不同字符 `a`、`b`，定义 deviation 为：

```text
子串中 a 的出现次数 - 子串中 b 的出现次数
```

要求所有合法子串、所有字符对中的最大 deviation。通常要求两个字符都在该子串中出现。

### 解法要点

1. 枚举有序字符对 `(a, b)`，最多 `26 × 26` 对。
2. 把 `a` 视为 `+1`、`b` 视为 `-1`，其他字符忽略。
3. 对转换后的序列做带约束的 Kadane / running prefix sum，并确保子串中至少出现一个 `b`。

**复杂度：** `O(26² × n)`，字母表固定时可视为 `O(n)`。

---

## 5. Minimum Swaps to Make Binary String Palindrome

**频率：** ×3

### 题目

原帖只给出题名：给定一个二进制字符串，通过交换操作使其成为回文串，并求最少交换次数。

### 缺失信息

原帖没有说明允许交换任意两个位置还是只能交换相邻字符；两种版本的算法和答案不同，需以 OA 原题为准。

---

## 6. 连续下降评分区间计数

**频率：** ×2

### 题目

给定评分数组，统计所有连续严格递减的子数组数量。长度为 `1` 的子数组也计入答案。

### 微型例子

```text
ratings = [5, 4, 3, 2, 1]
```

长度为 `5` 的连续下降段贡献：

```text
5 + 4 + 3 + 2 + 1 = 5 × 6 / 2 = 15
```

### 解法要点

扫描数组，维护当前连续下降段长度 `len`。下降关系断开时，把 `len × (len + 1) / 2` 加入答案，最后别忘了结算末尾段。

**复杂度：** 时间 `O(n)`，空间 `O(1)`；答案用 `long`。

---

## 7. Segment No More Than K / Shipment Imbalance Variant

**频率：** ×3

### 题目

原帖将其描述为 warehouse weight difference：寻找满足区间内最大值与最小值之差不超过 `k` 的连续区间，可能要求计数或求最长长度。

### 解法要点

用 Sliding Window `[l, r]`：

- 递减 `Deque` 维护窗口最大值；
- 递增 `Deque` 维护窗口最小值；
- 当 `max - min > k` 时移动左边界并同步弹出过期下标。

**复杂度：** 每个元素至多进出每个队列一次，时间 `O(n)`，空间 `O(n)`。

### 参考

- [Amazon OA 2022 Shipment Imbalance Variant](https://leetcode.com/discuss/interview-question/1815277/amazon-oa-2022-shipment-imbalance-variant)
- [Shipment Imbalance](https://cybergeeksquad.co/2022/02/shipment-imbalance-amazon-oa.html)

---

## 8. Sum of Subarray Ranges

**频率：** ×4  
**对应题：** LeetCode 2104

### 题目

给定数组 `nums`。一个子数组的 range 定义为该子数组最大值减最小值，求所有连续子数组 range 的总和。

### 解法要点

把答案拆为：

```text
所有子数组最大值之和 - 所有子数组最小值之和
```

使用 Monotonic Stack 计算每个元素作为最大值/最小值时能覆盖多少个子数组。注意相等元素一侧用严格比较、另一侧用非严格比较，避免重复计数。

**复杂度：** 时间 `O(n)`，空间 `O(n)`；累加用 `long`。

---

## 9. Maximum Sum of Channel Medians

**频率：** ×2

### 题目

给定数据包数组 `packets` 和频道数量 `k`：

- 每个元素只能分配给一个频道；
- 每个频道至少包含一个元素；
- 一个频道的质量由其中元素的中位数表示；
- 求所有频道中位数之和的最大值。

### 备注

原帖没有给出偶数长度频道的中位数取整规则及完整约束，具体贪心细节应以 OA 原题定义为准。

---

## 10. Vegetarian Restaurants

**频率：** ×1

### 题目

原帖只保留题名，没有提供坐标、距离、返回数量等完整参数。

### 解法线索

原帖标注使用 **Min Heap**。

---

## 11. Optimal Utilization / Mixed Cluster Memory

### 题目

原帖以 “mixed cluster memory front/back” 记录该题：给定 foreground 与 background 两组任务及其内存用量，在不超过容量上限的条件下，寻找总内存用量最大的任务配对。

### 解法要点

分别排序两组列表，然后用 Two Pointers 搜索最接近但不超过容量上限的组合；若多个组合达到同一最优值，需要全部返回。

### 参考

- [Amazon OA — Optimal Utilization](https://leetcode.com/discuss/interview-question/373202)
- [参考实现](https://gist.github.com/siddydutta/0af4498845adf5f875b7575eb2e0ac26)

---

## 12. Merge Packages by Weight

**频率：** ×1

### 题目

给定包裹重量序列。相邻包裹满足指定大小关系时可以合并，合并后的重量为两者之和；经过若干次合并后，求能够得到的最大包裹重量。

### 解法要点

原帖给出两种方向：

- 从后向前做 greedy merge；
- 使用 Monotonic Stack，遇到破坏单调关系的重量时合并之前的元素。

原帖对“允许合并的严格大小关系”描述不完整，编码时需以 OA 原题为准。

---

## 13. Power of All Subarrays

**频率：** ×2

### 题目

给定数组 `subarrayPower`。对每个连续子数组定义分数：

```text
min(subarray) × sum(subarray)
```

求所有子数组分数之和。

### 解法要点

1. 用两个 Monotonic Stack 找到每个元素作为子数组最小值时的左右边界。
2. 用 prefix sum of prefix sum（二阶前缀和）在 `O(1)` 内计算所有覆盖该元素的子数组和之和。
3. 将当前元素作为最小值的贡献累加到答案。

**复杂度：** 时间 `O(n)`，空间 `O(n)`。

### 参考

- [Sum of Scores of Subarrays](https://leetcode.com/discuss/interview-question/1736639/solution-to-amazon-oa-2022-problem-sum-of-scores-of-subarray/1255065)
- [Amazon OA Question](https://leetcode.com/discuss/interview-question/1706805/Amazon-OA-Question-Is-there-an-O)

---

## 14. Maximum Length of Valid Server Cluster

**频率：** ×1

### 题目

给定两个等长数组：

- `processingPower[i]`：服务器运行功率；
- `bootPower[i]`：服务器启动功率。

连续服务器区间 `[i, j]` 的总功耗为：

```text
max(bootPower[i..j])
+ sum(processingPower[i..j]) × (j - i + 1)
```

给定最大允许功耗 `maxPower`，求功耗不超过上限的最长连续区间长度。

### 解法要点

- Sliding Window 维护当前区间；
- `long` 维护 `processingPower` 的窗口和；
- Monotonic Deque 维护窗口内 `bootPower` 最大值；
- 超过 `maxPower` 时持续收缩左边界。

**复杂度：** 时间 `O(n)`，空间 `O(n)`。

### 参考

- [Amazon Online Assessment Questions](https://leetcode.com/discuss/interview-question/1636493/amazon-online-assessment-questions)
- [代码草稿](https://leetcode.com/playground/Mzr3ioGf)

> 原帖特别提醒：引用讨论区中的某个解法没有通过全部测试。

---

## 15. Maximum Subarray Length With Product 1

**频率：** ×2

### 题目

原帖只保留题名，没有说明数组元素范围、是否包含 `0/-1`、以及要求的子数组类型，因此无法可靠补全题意。

---

## 16. Group All 0s and 1s With Minimum Adjacent Swaps

**频率：** ×2

### 题目

给定一个只包含 `0` 和 `1` 的数组。每次只能交换相邻元素，需要把所有 `0` 和所有 `1` 分别聚到两侧；可以是 `0...01...1`，也可以是 `1...10...0`。求最少交换次数。

### 示例

```text
[0, 1, 1, 0, 0] -> [1, 1, 0, 0, 0]
答案：2

[1, 1, 0, 0]
答案：0
```

### 解法要点

分别计算两种最终顺序：

- 变成 `0...01...1`：统计每个 `0` 左边已有多少个 `1`；
- 变成 `1...10...0`：统计每个 `1` 左边已有多少个 `0`。

两者取最小值。它们本质上分别是两种方向的 inversion count。

**复杂度：** 时间 `O(n)`，空间 `O(1)`；答案用 `long`。

---

## 17. Password Strength

**频率：** ×2

### 题目

字符串的 password strength 定义为：所有子串中不同字符数量的总和。给定 `password`，返回其 strength。

### 示例

```text
password = "good"
```

各子串的不同字符数：

```text
g=1, o=1, o=1, d=1
go=2, oo=1, od=2
goo=2, ood=2
good=3
```

总和为 `16`。

### 解法方向

原帖只给了枚举式示例。高效做法可按“每个字符在多少个子串中至少出现一次”计算贡献，用最近出现位置消除重复贡献，做到 `O(n)`。

---

## 18. Move Minimum Left and Maximum Right

### 题目

给定元素互不重复的数组。每次只能交换相邻元素，要求把最小值移动到最左端、最大值移动到最右端，求最少交换次数。

### 解法

设最小值下标为 `indexMin`，最大值下标为 `indexMax`，数组长度为 `n`：

```text
如果 indexMax > indexMin：
    answer = indexMin + (n - 1 - indexMax)

如果 indexMax < indexMin：
    answer = indexMin + (n - 1 - indexMax) - 1
```

第二种情况减 `1`，因为移动最小值经过最大值后，会顺便让最大值向右移动一格。

---

## 19. INSERT / SHIP Package Queue

### 题目

仓库按查询处理包裹：

- `INSERT packageId`：把包裹加入待发货队列；
- `SHIP -`：发走最早进入队列的三个包裹。

对每个 `SHIP` 查询：

- 若队列中至少有三个包裹，按入队顺序返回这三个 ID；
- 否则返回 `["N/A"]`，原帖没有明确此时是否移除已有包裹，通常应不移除。

### 示例查询

```text
INSERT GT23513413
INSERT TQC2451340
SHIP -
INSERT VYP8561991
SHIP -
```

### 解法要点

使用 Queue；Java 中用 `ArrayDeque<String>`。

---

## 20. DNA Sequencing: Next Non-Palindrome String

### 题目

给定字符串，寻找字典序严格大于它的最小字符串，并要求结果不包含长度为 `2` 或 `3` 的回文子串。

### 原帖思路

1. 从右向左找到第一个不是 `'z'` 的字符并加一。
2. 把其后的字符重置为 `'a'`。
3. 检查新字符串是否包含长度 `2` 或 `3` 的回文结构。

### 关键观察

检测时不需要检查所有 `O(n²)` 子串：任何长度至少为 `2` 的回文串都包含长度为 `2` 或 `3` 的中心回文，因此扫描相邻两位和间隔一位即可在 `O(n)` 内验证。

---

## 21. Select Three Pages

### 题目

原帖只留下：选择三个按升序排列的 page，并且相邻两个不能属于同一类型。

缺少 page 的数值定义、类型表示、优化目标和返回值，无法可靠还原完整题面。

---

## 22. MEX of Subarrays / Array of Arrays

### 题目

原帖只说明与 subarray 的 MEX（minimum excluded non-negative integer）有关，没有给出最终要求是求和、计数还是构造数组。

### 原帖暴力思路

枚举所有子数组，用一个动态集合维护当前子数组缺失的最小非负整数；原帖建议使用 `TreeSet`，其最小元素就是当前 MEX。

> 该描述不足以确定最优复杂度，需先取得完整题面和约束。

---

## 23. Valid Discount Coupons

### 题目

判断字符串是否 valid，规则如下：

1. 空字符串是 valid。
2. 如果 `A` 是 valid，在其首尾添加同一个字符得到 `cAc`，结果仍是 valid。
3. 如果 `A` 和 `B` 都是 valid，则拼接 `AB` 也是 valid。

### 示例

```text
EABBACDDFFCE
```

推导：

```text
BB valid -> ABBA valid
DD、FF valid -> DDFF valid -> CDDFFC valid
ABBA + CDDFFC valid -> ABBACDDFFC valid
E + ABBACDDFFC + E -> EABBACDDFFCE valid
```

### 解法要点

可用 Stack：从左到右扫描，如果当前字符与栈顶相同，则弹栈；否则入栈。最终栈为空则 valid。

### 参考

- [原帖引用的 Playground](https://leetcode.com/playground/93eNkS5z)

---

## 24. 原帖仅有关键词、无法还原题面的条目

以下内容在原帖中只有题名或几个关键词，没有足够信息写出可靠题目：

- 整体右移后的 match count；
- Minimum Steps to Make Array Non-Decreasing；
- Student Rank；
- 原帖列表中的若干音译编号（文本显示为“尔尔留尔”“摇铃四期”），无法确认对应题号或题名。

这些条目建议拿到 OA 截图、函数签名或完整样例后再补充。

---

## 原帖链接汇总

- [帖子正文](https://www.1point3acres.com/home/thread/1063704)
- [帖子中引用的另一篇讨论](https://www.1point3acres.com/home/thread/885897)
- [Minimum Days to Deliver All Parcels](https://leetcode.com/discuss/interview-question/1998840/amagzon-oa-minimum-days-to-deliver-all-parcels)
- [Shipment Imbalance Variant](https://leetcode.com/discuss/interview-question/1815277/amazon-oa-2022-shipment-imbalance-variant)
- [Shipment Imbalance 题解](https://cybergeeksquad.co/2022/02/shipment-imbalance-amazon-oa.html)
- [Optimal Utilization](https://leetcode.com/discuss/interview-question/373202)
- [Optimal Utilization 参考实现](https://gist.github.com/siddydutta/0af4498845adf5f875b7575eb2e0ac26)
- [Sum of Scores of Subarrays](https://leetcode.com/discuss/interview-question/1736639/solution-to-amazon-oa-2022-problem-sum-of-scores-of-subarray/1255065)
- [Amazon OA Question](https://leetcode.com/discuss/interview-question/1706805/Amazon-OA-Question-Is-there-an-O)
- [Maximum Length of Valid Server Cluster](https://leetcode.com/discuss/interview-question/1636493/amazon-online-assessment-questions)
- [Server Cluster 代码草稿](https://leetcode.com/playground/Mzr3ioGf)
- [INSERT / SHIP Package 相关讨论](https://leetcode.com/discuss/interview-question/1788738/Amazon-or-SDE-II-or-OA-Feb-2022)
- [Valid Discount Coupons Playground](https://leetcode.com/playground/93eNkS5z)
