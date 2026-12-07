# Amazon 美国 SDE 暑期实习 OA 和面经汇总

扫描 141 篇帖子 · 读取 54 条评论 · 99 条有效信息源 · 小红书 + Reddit

## 核心结论

找到了 Amazon 美国 SDE/AI 方向实习的 OA 真题回忆与面经：26/27 summer intern 的两道 coding、coding+AI coding、Work Simulation/Work Style 题型，以及多篇两轮/四轮 VO 面经、timeline 和 AS/AI-ML 岗经验。

来源: #10, #4, #80, #69, #52, #89, #9, #66, #51, #17

## 信息源看板 (99)

### 1. 陪练亚麻 27summer OA aicoding已进面

小红书 · 帖子 · 十年算法 · 2026年7月23日 16:05
原帖: https://www.xiaohongshu.com/explore/6a623bb60000000011005620?xsec_token=YBvfMthPDMzjLMBu5kCcggpbDsVCO7EZyTrwqqGguJjeU%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8322vjpt8c72705n47kcukm8ju7558t9g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=62a597169e6025baab5b197b6748cbd4&t=6ae947f8 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8322vjpt8c727g5n47kcukm8jup00vdv0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c502bc23e990d79dd63a8eb0c9b38efd&t=6ae947f8 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8322vjpt8c72805n47kcukm8juto66u20?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=f0ad76c5e5b1114fdbda54fccbe945cb&t=6ae947f8

> 陪练亚麻 27summer OA aicoding已进面
> 亚麻27usmmer Intern已批量发放，岗位也是少比去年，大家赶紧投，越早越稳
> 这周连续明天都做一到两场亚麻aicoding，
> 整体都非常熟悉，今天这场刻意控时了第一题 15min，第二题 20-25min 哈
> 	
> 收到亚麻OAVO都可以来约
> OA都是一次A
> VO面前都是会提前mock
> 亚麻ng最近上岸了好几个同学了
> 	
> 第一题，要你吧多个区间拼成新数组，并计算所有未被区间覆盖的元素权值和，其中权值等于新的数组中，严格小于当前数的元素数量，我们用差分先统计每个位置被选中的次数，再按元素排序，并求一下带权的前缀和，最后对每个没有被覆盖的元素二分找一下严格更小的数量就好了
> 	
> 第二题，题目要你修复评论创建和编辑接口，使得评论正确关联问题和当前用户，并按要求返回响应，创建的时候要校验内容，问题还有用户，保存评论并记录新增的活动，编辑的时候还要验证评论是否存在且当前用户是作者，更新内容并设置 isEdited=true，最后转换为 DTO返回就好了，controller 我们新增一下判断，使得能返回对应的 400/403 之类的状态码就行
> #亚麻aicoding[话题]# #Amazonoa[话题]# #27summer[话题]# #27Intern[话题]# #美国留学生求职[话题]# #北美求职[话题]# #亚麻vo[话题]# #加拿大求职[话题]# #湾区求职[话题]##sde找工[话题]#

### 2. 芝士碎🧀的帖子

小红书 · 帖子 · 芝士碎🧀 · 2026年10月15日 23:06
原帖: https://www.xiaohongshu.com/explore/6ad15c69000000001b020246?xsec_token=YBclU9esRb1OSaFy2iPdZZ_FC7mpj2OsgvhO3k6TfVF0k%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g008326c4o52b4q6g5qjk0gvks101414bino?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=df9a9ddbc653e1a8ae156c8fb85dc72e&t=6ae947fa https://sns-i11.rednotecdn.com/1040g008326c4o52b4q605qjk0gvks101f3696tg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=f68905092a9b864085dabbda27229f8f&t=6ae947fa

> 亚麻实习 OA 已开，分享 10.15 最新题
> 	
> 亚麻 intern 已开，oa 就在前面等着你们了，可以快快投一下
> 今年亚麻 intern 仍然是 70min 两 coding
> 没啥问题，搞不定的可以 t 窝
> hackerrank 和 codesignal 的都熟悉
> 	
> 如上图
> Q1，需要你把里面的数按 (出现次数，数的大小) 这样排个序，我们先用哈希表统计一遍所有数出现的个数，然后 sort 的时候 lambda x: (cnt[x] ,x) 这样排序一下返回就好
> 	
> Q2，要你把字符串分成若干组出现次数相同的组，我们考虑哈希，然后枚举最前面那段是什么，对于后续段而言，我们只需要用前缀和来求这段区间哈希，来和最开始的那个对比看是否一样即可，不一样就 break，后面暴力的这段循环是调和级数的复杂度 nlogn
> 	
> oa and vo ➡️ support#
> 	
> #亚麻oa[话题]# #27intern[话题]# #27summer[话题]# #北美求职[话题]# #美国留学生[话题]# #留学生找工[话题]# #sde找工[话题]#

### 3. 七月份亚麻Amazon sde 26ng OA

小红书 · 帖子 · 昨日下雨 · 2026年7月2日 15:52
原帖: https://www.xiaohongshu.com/explore/6a4689420000000021008279?xsec_token=YB7xex_jfvXBeUT3Otmsus_GBxGiQT1BawSrtcvFc9n_g%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg3224hgthknobg5q7tqh2toaahrd0qs6o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=9085f0d8751fa9ba95ae8c1db95b94af&t=6ae947fa https://sns-i11.rednotecdn.com/1040g2sg3224hgthkno7g5q7tqh2toaahbqb4u5o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=fed0137091b34d4590ab00f3416b077a&t=6ae947fa

> 七月份亚麻Amazon sde 26ng OA
> 昨天的亚麻OA，四十分钟这样子搞定，坐等VO通知，🉑辅助OA VO，分享一下思路
> 	
> Movie
> 思路：
> 只改 get_recommendations。空状态判断要是 rated 和 watched 都为空；推荐候选只取高分电影 rating >= 7.0；watched 推荐 source 写 watched；去重后按 score 倒序取前 10；成功返回 recommendations。
> 	
> Grid不方便值
> 思路：
> 先用 8 方向 BFS 算每个格子到最近 1 的距离。然后二分答案 k，找出当前距离大于 k 的 0，这些点必须能被同一个新增 1 覆盖。覆盖区域用行列交集判断。
> 	
> Py Java cpp都写过，VO的话coding  ood SystemDesign全程辅助定位#亚麻[话题]# #amazon[话题]# #亚马逊[话题]# #Amazon[话题]# #留学生求职[话题]# #美国留学生[话题]# #留学生找工作[话题]# #北美求职[话题]# #面经[话题]#

### 4. Amazon 26 SDE summer intern OA分享

小红书 · 帖子 · KHC · 2025年11月13日 18:32
原帖: https://www.xiaohongshu.com/explore/69162442000000001b031a7d?xsec_token=YBducU4AA8dBR6c1Xzj4APS7bW2ux-sK4VYxCa1Thl1B8%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg31or99u8b1qdg5pk16u71oksus9khv48?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=52bbf0f59892f055784ea1165bb83a7e&t=6ae947fa

> Amazon 26 SDE summer intern OA分享
> 开的当天投递
> 11.11 收到OA
> 2题coding，好像是70min，用的hackerrank难度应该是medium
> Q1：
> 需要从仓库发出n个包裹，数组warehouses是每个包裹所在的仓库编号。如果剩余两个或以上未发出的包裹，可以同时发出两个所在仓库不同的包裹，否则只能发出一个包裹。返回最少操作次数发出所有包裹。
> 用map记录每个仓库的包裹数量，然后将（cnt，warehouses）推入最大堆，每次pop两个，cnt - 1之后如果大于0推回堆中，最后只剩一个的时候直接加上剩余包裹数量。AC
> Q2：
> 有n个节点和k个数据通道，bandwidth数组存储每个节点的带宽。定义一个数据通道的带宽为其两端节点带宽之和，一对节点之间只能有一个数据通道，但是（x，y）和（y，x）不算重复。两端节点可以是同一个，即允许（x，x）。要求设计数据通道两侧节点使k个通道带宽总和最大并返回带宽之和。
> 感觉和leetcode寻找和最小的k对一样，先对bandwidth排序，然后将带宽最大的一个节点和其他所有节点配对并记录索引推入堆中。每次pop记录当前带宽总和，将索引移动一位，如果未越界则推回堆中。最后返回总和。TLE只过了7/15[哭惹R]
> 	
> 后面还有3个不限时的BQ选择题, 一个是工作场景回复邮件给不同回复打分, 一个是单选最符合个人风格的描述，另一个是给两段描述选自己更像哪一边，不是很懂有没有标答（工作场景的应该有）
> 	
> 背景只刷过不到30题leetcode[汗颜R]
> #找实习[话题]# #Amazon[话题]# #OA[话题]# #亚麻[话题]# #SDE[话题]# #intern[话题]#

### 5. Amazon SDE Intern 2026 Summer TL

小红书 · 帖子 · momo · 2026年2月13日 06:52
原帖: https://www.xiaohongshu.com/explore/698eca40000000001a036143?xsec_token=YBlLHGQndPpqIEILDiqG029XFT6VFj1G1Nqf_DB3Ee1nk%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031sh3uu4klm0g5o8kn5mg8oq9skai3jg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=5c0856dce8d1bf2cfbb294415a68f88c&t=6ae947fa https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031sjn4r9nlme05o8kn5mg8oq9l2kk04o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=83eb20487dfe0c0f4d710b217760d070&t=6ae947fa

> Amazon SDE Intern 2026 Summer TL
> 贡献一条tl：
> 10/28/2025 投递（翻了半天终于找到了😂）
> 12/15/2025 oa
> 1/8/2026 保温邮件（oa completed)
> 1/15/2026 vo invitation
> 1/27/2026 vo time confirmed
> 2/3/2026 vo 1st round
> 2/4/2026 vo 2nd round
> 2/11/2026 offer survey
> 2/13/2026 interview experience feedback survey
> 	
> 感谢所有帮助过我，支持我的人！找工是个非常痛苦的过程，特别是每天早上睁眼起床看见一邮箱拒信的时候。
> 	
> Update:
> bq项目问的很详细，基本上拷打（不是）了40分钟 包括project实现细节，某个地方为什么这样设计等等。建议准备充足一些。
> 面试经典bq问题（例如图2）也有被问到。建议把故事打磨细致，用STAR法则去叙述（这个也是老生常谈了）。
> 还有就是要多找人帮忙mock 我面试前和朋友mock了好几次，每一次都有很大收获
> bq部分基本上就这些，coding部分就比较看运气和平时积累。很多人私信问我会不会考ood，我没有被考到，但我朋友去年面试的时候被考到了。我的建议是如果时间够就准备一下。
> #亚麻[话题]# #amazon[话题]# #intern[话题]# #暑期实习[话题]# #北美实习[话题]#

### 6. Amazon  27intern OA ，简直不要太简单

小红书 · 帖子 · oavo克星 · 2026年7月21日 18:09
原帖: https://www.xiaohongshu.com/explore/6a5fb5da000000000101c83e?xsec_token=YBbsjAmsAZBFDNAqA96WIWqrOXk3f6gSU-wZ8vIV6lGhs%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8322t536jt7o705q1tqtmnahd9l06j708?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=686e732ab7ccfa3b3d6ac5eb9b003ad9&t=6ae947fb https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8322t536jt7o7g5q1tqtmnahd951h23ug?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=da2b81cd9962f655063600033be3a993&t=6ae947fb

> Amazon  27intern OA ，简直不要太简单
> 27summer也是开放了
> 搞不定的随时来约
> OA都是一次A C
> VO面前会先mock
> 下面简单分享一下两道解题思路
> 第一题
> 每轮取出当前最小的数，将其与左右相邻的数一并移除，累加该数到答案中。用小根堆维护最小值，配合懒删除标记处理已移除元素。每次取堆顶有效元素后，标记其左右两侧为已删除即可。
> 第二题
> 核心思路是将每辆车的载重量反复除以 2，把中间所有可能的值保存下来，与物品价值降序排序后逐一对比。用最大的可用车辆匹配最大的物品，以此类推，若全部能覆盖则可行，否则无解。贪心策略可保证该方案的全局最优性。
> 亚麻 微软 谷歌 TikTok apple做很多了
> 拿offer也不少了
> #北美求职[话题]# #sde找工[话题]# #美国留学生求职[话题]# #ng找工[话题]# #北美秋招[话题]# #amazonoa[话题]# #Amazon[话题]# #27intern[话题]##summer[话题]# #留学生秋招[话题]#

### 7. Amazon sde intern 四次保温挂

小红书 · 帖子 · Yvon · 2026年3月26日 03:42
原帖: https://www.xiaohongshu.com/explore/69c4ab3f00000000200387c1?xsec_token=YBItyCsP0QrQ1pI1FZKXHXGXW12y6PGhv0lqYtLEMskhc%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831u5nc43mio8g5nv9qeg09agh3ec1908?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c6efe347368a137ec2a209da4507129c&t=6ae947fb https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831u5nc43mio905nv9qeg09agh0omcfi8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=9b3e80696a3261b05c76f32fc62bdfa5&t=6ae947fb

> Amazon sde intern 四次保温挂
> 11.13投递，3.10oa，3.15提交oa，3.17保温，4.6第二次保温，4.15第三次保温，4.22第四次保温。
> 5.8夏季招聘终止，申请自动改到秋季。
> 	
> 不抱希望，正在投国内。流程给大家作参考。
> 	
> oa题比我看过的都简单，核心代码模式。
> 1.贪心。服务器配对容量最大化问题。
> 2.差分数组。对任意连续子数组增加一个正整数 x，使得最终数组变成非递减序列。最小化所有增加值 x的总和。
> 	
> #大厂[话题]# #留学生实习[话题]#

### 8. Amazon SDE 26 Summer Intern面经

小红书 · 帖子 · 不存在bug · 2026年2月3日 16:11
原帖: https://www.xiaohongshu.com/explore/69821e290000000022023e5f?xsec_token=YBsQmf25eAqyYVhQEBApjuZsVrfkKOFAMu6yoMsAluzK0%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g00831s4oakm1ls6g5p75bd1g9u4fsmnc60o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=f502ce7897535152f23336b7ae5c2e09&t=6ae947fb

> Amazon SDE 26 Summer Intern面经
> Amazon OA就是我跟了，然后收到vo通知之后也是找我，差不多是全流程根进了。
> TL：
> 12.13 OA 第二天就把OA✅
> 1.27  VO两轮完成✅
> 周一收到offer（亚麻效率很快）
> 	
> oa就是正常hackerrank两道medium题，没什么好说的。
> 	
> vo是一次约两轮back-to-back，约了一天完成中间休息30min，两轮流程都是2bq
> +follow up+1coding。coding就是leetcode变种题而已，medium-easy水平。
> 	
> 分享一下round1：
> 相互介绍一下，也没有深挖拷打简历。
> bq分别是关于problem solving和ddl的。然后followup都是问一下过程细节而不是技术细节。
> coding：给一组数组，求其幂集。
> 挺简单的，亚麻比较在乎就是沟通表达、一个好思路，以及经典的问复杂度。
> 	
> 难度和上年差不多，不过有些组会coding会改成ood。不过亚麻今年vo确实比往年发的少，也可能还没有发完。大家也不焦虑，没有消息就是最好的消息。
> 【OA】【VO】100+，提前mock全程跟。
> #面经[话题]# #北美留学生[话题]# #sde找工[话题]# #Amazon面试[话题]# #北美求职[话题]# #亚麻实习[话题]# #亚麻intern[话题]# #26intern[话题]# #留学生实习[话题]# #Google面试[话题]#

### 9. Amazon SDE实习Timeline

小红书 · 帖子 · momo · 2026年3月3日 03:44
原帖: https://www.xiaohongshu.com/explore/69a65908000000002603c231?xsec_token=YBcrrkw_CCTwTKlx8g9iBceuDGyX1afeVpI060_w4z3FI%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031t83u1ille005oo5mtm3ogq4id6gpi0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ae691e6cb36ff4945349e6f4177fe5b9&t=6ae947fc

> Amazon SDE实习Timeline
> 分享一下Timeline：
> 10/27 Submit
> 12/10 OA Invitation
> 12/15 OA Completion
> 2/2 VO Survey
> 2/24 BackToBack VO
> 3/2 Offer[派对R][派对R][派对R]
> 	
> 6/1 - 8/21 Internship
> 8/28 Incline Email
> 9/29 Return Offer [得意R]
> 	
> 总体来说面试内容很简单。code是neetcode 250两道原题，bq是3道常规bq + 1道新bq[棒R]问的是AI生成的结果和预期不符的经历，为什么会不符，怎么解决的，学到了什么。大家可以着重想一下AI相关的新bq题[棒R]
> 	
> 但是，两轮面试过程都不是很顺利[完啦R]第一轮面试官觉得我写的代码思路上正确，实现上有问题，我拼命dry run test case解释给她听，结果到40min她还没听懂，就只能说bq了[完啦R]第二轮有个edge case，manager再次觉得我写错了，解释了一遍他还是觉得我错了，但说没关系不重要[完啦R][完啦R][完啦R]
> 	
> 找工不易，祝各位offer多多[棒R][棒R][棒R]
> 	
> #amazon[话题]# #sde找工[话题]# #sde实习[话题]# #csintern[话题]# #cs找工[话题]# #美国实习[话题]#

### 10. 🇺🇸Amazon亚麻 27 SDE Intern OA

小红书 · 帖子 · Zhenya · 2026年10月18日 12:54
原帖: https://www.xiaohongshu.com/explore/6ad1e3dc000000001c02c694?xsec_token=YBclU9esRb1OSaFy2iPdZZ_AXsZNa1xDQ4jsG8a9UJJWM%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326cl9l70kq005qfta36gg504rauh4d8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=6390158a37b2a3ecef26485d65ad7e5e&t=6ae947fd https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326cl9l9ike005qfta36gg5041cjqfl0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=5a40c68309dd7144dfff18b8ad8b3bd1&t=6ae947fd https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326cl9ledke005qfta36gg504eup32a0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=20dd4e931a978a627fe9d326d3da9974&t=6ae947fd https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326cl9lc34e005qfta36gg504kfllkbo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=d41157cf7d1faa3e4530ddf206756002&t=6ae947fd

> 🇺🇸Amazon亚麻 27 SDE Intern OA
> 🇺🇸最近大批同学陆续收到Amazon 27 summer SDE intern的OA链接，给正在刷题备战的留子同步下美区目前的真实情况。
> 	
> 整套OA完整由三大部分组成：Coding Assessment、Work Simulation、Work Style Assessment，整体预留接近2小时会比较稳妥。 编码模块限时70分钟，两道Medium难度coding题，非常考验时间分配，很多同学会在细节逻辑上纠结太久导致做不完。
> 	
> 比较高频的两道回忆变体题：
> 🟨Q1：购买商品获得最大Reward 每选购一件商品，其余商品的reward每轮‑1（数值最低不会小于0），要挑选最优购买顺序，求取总reward最大值。
> 🟨Q2：Offer Period Detection 判断子区间，当区间长度≥3，且区间首尾的最小值大于区间内部全部元素的最大值，则判定为有效offer period，需要识别出全部符合条件的区间。
> 	
> Amazon OA的题库体量很大，除算法coding之外，Work Simulation会大量考察亚马逊Leadership Principles领导力原则。常考算法方向集中在贪心、DP、数组、区间模拟、模拟类题目。 比起盲目海量刷题，更推荐吃透高频题目的底层解题思路，把同类变体归纳总结，做题手感会提升很多。
> 	
> 我整理了高频OA面经合集，里面大部分是历年高频题与变体，方便大家用来训练解题思路。
> 👉需要的【亚麻】
> #美国ng找工[话题]# #美国留学生求职[话题]# #Amazon[话题]# #sde求职[话题]# #面试技巧[话题]# #OA[话题]# #amazon面试[话题]#

### 11. Amazon SDE Summer Intern 2025 OA

小红书 · 帖子 · Dnfis · 2025年1月12日 07:36
原帖: https://www.xiaohongshu.com/explore/678370e8000000001800d236?xsec_token=YBOU--WRJ6zg6y9Sgev-wAQUJ-9AAmrR0cdhcN_leT2zA%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g00831ci1opehgm005pnlq3pne3tgq4go11o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=6cfc41b26edf9e6705c2bfb6c47b69d6&t=6ae947fd https://sns-i11.rednotecdn.com/1040g00831ci1opehgm0g5pnlq3pne3tgv08j3i8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8e88197a9ef139f3603818fd5607e750&t=6ae947fd https://sns-i11.rednotecdn.com/1040g00831ci1opehgm105pnlq3pne3tgjlq9q40?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=12cfbeae240a9695fc8a80fa0f68b1b0&t=6ae947fd https://sns-i11.rednotecdn.com/1040g00831ci1opehgm1g5pnlq3pne3tgeaql4g8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=94bb6cca70dea59c1992762176369d4d&t=6ae947fd

> Amazon SDE Summer Intern 2025 OA
> 最近剛寫完，準備的時候從小紅書得到很多幫助，想說回饋一下社群。
> 	
> 兩題都算蠻簡單的，尤其第一題我有在小紅書看過，兩題的解答我放在留言區，避免暴雷XD
> 	
> #sde[话题]# #北美sde实习[话题]# #北美sde求职[话题]# #amazon[话题]#

### 12. 27intern亚麻OA新题，太空飞船

小红书 · 帖子 · oavo克星 · 2026年10月31日 16:51
原帖: https://www.xiaohongshu.com/explore/6ae61c7e000000001802c24a?xsec_token=YBSHiv8LKrJUCW61JOpOpJBrgN6xsK_8ezi6gLaaK2E0U%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg3270d0ltr787g5q1tqtmnahd9sm897q8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=5d5cfdad8c97b291165e330104127c67&t=6ae947fe https://sns-i11.rednotecdn.com/1040g2sg3270d0ltr78805q1tqtmnahd9m6qo8t8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8f3e41b2548dcd72507d5f605a4b4bdb&t=6ae947fe https://sns-i11.rednotecdn.com/1040g2sg3270d0ltr78705q1tqtmnahd9c8c1kio?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=32cc2f2e26c58f5ba00690c986a9a753&t=6ae947fe

> 27intern亚麻OA新题，太空飞船
> 亚麻27intern也是一道编程一道aicoding了，难度和ng一样，两题+性格测试控时45分钟搞定，分享下思路
> 	
> 第一题，构造一个长度为 segmentSize 的字符串，要使得他重复最少的次数后，每个字母的出现次数至少都大于等于原字符串里面的次数，并且还要字典序最小，我们考虑二分这个次数，看最小多少次合法，然后将剩余的空位全部填 0 就行
> 	
> 第二题，题目要你实现 customlist 里面的电影的添加和删除，并返回指定的状态码和消息，主要是要在 service 里面校验用户，电影和 list，然后再检查一下重复和归属关系后，修改对应的 list 并 save保证持久化
> 	
> 十月亚麻 scale ai 谷歌stripe Doordash TT
> 微软这些都陪练很多了，全部顺利通过
> 没把握的来，offer比较稳#北美求职[话题]# #亚麻oa[话题]# #亚马逊求职[话题]# #amazon实习[话题]# #27intern[话题]# #湾区实习[话题]# #美国留学生求职[话题]# #西雅图实习[话题]#

### 13. 8.29 亚麻OA刚写完 AI Coding难度又上去了

小红书 · 帖子 · codeQuestion · 2026年8月28日 17:29
原帖: https://www.xiaohongshu.com/explore/6a91c5750000000026035609?xsec_token=YBSghXbgoEeBtz_Q8G_JNpo-6vjfqDHhbJ6_9SxEG0sr0%3D&xsec_source=pc_search
图片: https://sns-i27.rednotecdn.com/1040g008324e1gu6572605pvrj3v3jqhhdb9cjcg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1f4aab1a2201fdf5f88834266659c498&t=6ae947fe

> 8.29 亚麻OA刚写完 AI Coding难度又上去了
> 刚结束一场Amazon SDE的OA，还热乎赶紧分享。现在不是刷了LeetCode应该问题不大，结果今年的OA都更考验综合工程能力。分享一下，给还没考的同学说一下
> 先说下题型2道Coding + Work Simulation
> 第一题：环形配送最短时间
> 题目背景是Amazon的无人机配送系统，m个仓库围成一个环，给你相邻仓库的通行时间和一串配送请求，从仓库1出发，计算完成所有请求的最短总时间。
> 思路：这题考的是环形数组 + 前缀和。任何两个节点在环上只有两条路——顺时针和逆时针：
> 用前缀和预处理顺时针距离，逆时针距离 = 环总周长 - 顺时针距离，每次请求取两者最小值累加就行
> 复杂度是O(m + n)
> 第二题 AI Assisted Coding：库存分配 + 接口修复
> 这题是一个复合题，前半段是算法逻辑，后半段是修复接口。网上也有人分享过类似题目：要求实现库存分配，按“出价高者优先，同价时间先到先得”的规则分配库存，最后返回完全没分到货的客户ID。
> 后半段是AI Coding，给了个超长的README + 一套baseline代码，平台内置AI助手但不太聪明。主要问题是sendMoney相关的逻辑有坑：账户更新顺序反了、起始和终止时间传反了、limit求和字段写错了，需要对着README和测试用例一点点修
> 	
> 搞不定可以交流~
> #亚麻oa[话题]# #Amazon[话题]# #ng找工[话题]#  #留学生求职[话题]# #amazon面试[话题]# #北美码农[话题]# #hackerrank[话题]# #c1[话题]# #Microsoft[话题]# #Uber[话题]# #tiktok#Citadel

### 14. Amazon SDE 26 Summer Intern OA过经

小红书 · 帖子 · Celestine · 2026年2月3日 15:42
原帖: https://www.xiaohongshu.com/explore/6981bcaa000000000a0339d5?xsec_token=YBmTTJcogGcSyhR0pPR_8VaRDC8SYGs2onaAB21XpwkQI%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831s33tcbljs2g5q6klumod74ddta1jmo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ab1ed3f27e5ecf9a8c047989244e91cf&t=6ae947fe https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831s33tcbljs405q6klumod74dhme48m8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=f2b7479230d2ccc1e261ccdec43376e3&t=6ae947fe https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831s33tcbljs1g5q6klumod74dof362n8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=55157316a7327b37bb106eb0a6a5c04e&t=6ae947fe https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831s33tcbljs505q6klumod74d930d3to?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b54aaebaca243eb3ef9cf56eb5b3d623&t=6ae947fe https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831s33tcbljs305q6klumod74de3r17vo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=28993a094a541d521b8a5990653ee617&t=6ae947fe https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831s33tcbljs105q6klumod74dnne5mo0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=6e9c0e52f0320be896e1453816f88b63&t=6ae947fe

> Amazon SDE 26 Summer Intern OA过经
> 26 Summer Intern
> 12/16/2025 收到
> 2 道 coding，限时 70min
> 我手边也有一些四处搜集拍到的 OA 题目，差不多 70 题，很多都值得一刷，（OA）share给大家~
> #Amazon[话题]# #Amazon面试[话题]# #美国intern[话题]# #美国实习[话题]# #美国留学生[话题]# #留学生找工作[话题]# #亚麻intern[话题]#

### 15. 亚麻SDE intern 26 tl

小红书 · 帖子 · momo · 2026年3月4日 18:43
原帖: https://www.xiaohongshu.com/explore/69a87d56000000001b014b48?xsec_token=YBHKXjw79zqm6agaAQ0GMfBqVz1Xv8gmsrchBsA62h61c%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831tbmem39lk8g4b0ot4tvm6v01r0tec8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=592bd11c59d5705945f02ca5698a134e&t=6ae947fe https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831tbmem39lk804b0ot4tvm6v0dlstcag?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=5e520686afb16801567fd73dceeea9d7&t=6ae947fe https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031tcn20pllm0g4b0ot4tvm6v0q679ieo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=f031fe1ec6f2c509adb77500d06829b4&t=6ae947fe

> 亚麻SDE intern 26 tl
> 10/28/2025 投递（刚开就投了）
> 12/16/2025 OA
> 2/6/2026 recruiter check in
> 2/18/2026 onsite survey
> 3/2/2026 onsite (in person)
> 3/5/2026 offer
> 	
> 祝大家都能找到心仪的工作，找工是很困难的过程，但是大家不要失去希望！大家都可以的！
> 	
> 面经update：
> 1. 面试的形式是2 back to back，每一个都是bq/resume + coding，听说今年面试的组就是如果进了之后要工作的组
> 2. bq很重要bq很重要bq很重要！两个面试bq/resume占比的时间都是最多的，而且每个问题都问得非常细，包括一些design decision；考了很多bq的经典考题，但是都是amazon leadership principle上强调过的，准备大概6-8个故事，最好每个重要leadership principle能有两个STAR的故事match就好了
> 3. coding其实考得没有很难，leetcode刷company tag的题目，记得一定要把自己的过程说出来告诉面试官，debug的时候也是，要说为什么作出这个决定

### 16. 25 summer amazon sde intern终上岸🥺

小红书 · 帖子 · i - i * · 2025年2月28日 00:09
原帖: https://www.xiaohongshu.com/explore/67c0febe000000002803dfb1?xsec_token=YBPZKP0KaLN4NHMdr0oHmL9ZXmZ9LMVIo0KkrkrHAbtnY%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031ee4t82jgk0g5ohrsst8cmtvpbbm0j8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ffac88d9d514f4b657fed6f59a1c638d&t=6ae947ff

> 25 summer amazon sde intern终上岸🥺
> 等死我了 焦虑得不行 等麻了天天发求锦鲤 终于不用偷偷掉小珍珠了[哭惹R]
> 	
> 更新一下timeline，应该没人比我等的时间更长了，挑战一下xhs最长timeline：
> 24.10.17 官网投递 SDE internship-2025US
> 24.12.10 收到OA
> 24.12.16 做OA
> 25.1.30 收到VO invitation
> 25.2.13 VO
> 25.2.24 VO feedback survey
> 25.2.27 11点26分发邮件催offer 是直接reply的vo的那个邮箱 sp-sde-intern-interview那个邮箱
> 25.2.27 14点27分 Offer！
> 	
> 感想好多 但是一时半会想不起来 反正 感谢我的followers 有的时候觉得有陌生网友的陪伴还挺不错的 可以一起讨论 还感谢一直没放弃的自己吧 希望大家都能上岸[喝奶茶R] 北美找工记录可以暂时停更啦！超级开心！！
> 暑假可以去西雅图了[色色R] 有没有人收我mountain view的三个月转租哈哈哈
> #intern[话题]# #上岸[话题]# #amazon[话题]# #sde[话题]#

### 17. tiktok&亚麻 25summer 暑期实习面经分享

小红书 · 帖子 · Mao · 2024年11月25日 05:34
原帖: https://www.xiaohongshu.com/explore/67440c7b0000000002028caf?xsec_token=YBu8Pj1WkNDDxEcjhCnmR2VrwtCApc-M824fGnnKoAgK4%3D&xsec_source=pc_search
图片: https://sns-i27.rednotecdn.com/1040g2sg31aknbr6fnc705ofsjd841l432cojm78?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=922ad8c53a51158e450155d059b21727&t=6ae947ff https://sns-i27.rednotecdn.com/1040g00831ak4ohmg7a0g5ofsjd841l43791p7po?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=afbaffe0178cd2cf8cbb06d45b440dcc&t=6ae947ff

> tiktok&亚麻 25summer 暑期实习面经分享
> 投了互联网＋金融sde,mle五十来个岗位，拿到pinterest, amazon, snowflake的oa（做下来感觉p家的题很多而且不简单，amazon相对比较简单），tiktok的无oa面试和amazon的面试。简单分享一下面经。
> 	
> tiktok的mle岗是国内的面试官，全程中文，问项目经历着重问了有无模型亲自构建和训练的经历，感觉是发offer的关键之一。算法题一道写softmax，一道是二维矩阵子矩阵最小和，属于线性规划的一种。总体来说面试官话不算很多。
> 	
> amazon的面试官也是中国人，整体感觉更像coffee chat，问了模型的微调和效果评估相关的问题，而且面试官也会介绍他们组训练模型的情况，更像是互相交流，话很多，气氛比较热络。算法题没有常规的leetcode，手搓了一个transformer，把基本的layers写上，后面再补一下细节就好。整体给人的感觉比较轻松，没有那么紧张。btw，准备了很多leadership principle的题最后也没问hh
> 	
> 时间线上，tiktok九月中旬投的，十月中旬面试。amazon九月底投，十月底面，之后在wl里，十一月中旬给了offer~
> 	
> #暑期实习[话题]# #大厂实习[话题]# #实习面试[话题]# #tiktok实习[话题]# #amazon实习[话题]#

### 18. 分享面经攒人品- AWS

小红书 · 帖子 · momo接offer · 2026年7月8日 21:18
原帖: https://www.xiaohongshu.com/explore/6a4ebea2000000000e031400?xsec_token=YBjzHVo2Ora9QdS-ZE3qzpFddM3zayclWmbauK53T6B0U%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/oss-sg/notes_pre_post/1040g3mo322cinphe7q005p2rudok52had9rfo5g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=e0e5760bc67773a9566571aad9010844&t=6ae94816

> 分享面经攒人品- AWS
> 岗位是AWS的，有些问题会跟安全相关但也没有那么深
> 第一轮OA，AI coding部分是给你一个代码库和它们的ai，找到问题修复，其实就是刚开始测试全挂，修好让它们全过，根据readme里的需求。建议真正做题之前熟悉一下sample。我用的java，给的页面是类似vs code，不好用所以要熟悉一下。
> 第二轮tech screening，写一个类似NACLs的library，可以根据不同rules allow或者deny request
> 然后是两天的四轮onsite。
> - hiring manager的system design，设计一个管理上千device的系统
> - coding，写一个Logger，按时间顺序打印message，可以用treemap
> - coding，写一个cli可以执行用户命令，打印过去十个命令
> - BQ，是的又一轮纯BQ，干聊，设计四个以上LP。
> 最后，Amazon一定要好好准备它的Leadership Principles，不要有重复的例子。所以至少找出10个不同的之前工作里的经验，不行就编，但要注意细节！
> 希望对大家有帮助。#面经[话题]# #北美求职[话题]# #程序员[话题]#

### 19. 亚麻Amazon OA 27intern

小红书 · 帖子 · 如意offer · 2026年10月22日 00:10
原帖: https://www.xiaohongshu.com/explore/6ad95472000000002403a712?xsec_token=YBJlH54rYCQ2qxUjl9ej_DjZvvEDt3McZ-WOKYk38LjMs%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326jtku79l0dg5pob6ghne9cegstd7do?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a76d4dcb83599c8889ae4b08df407342&t=6ae94819 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326jtku79l0d05pob6ghne9ce49bdl4o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=d71e4c478b72e490dd4b654aacc0e28e&t=6ae94819

> 亚麻Amazon OA 27intern
> 最近麻子的 intern 也开始发 OA 了。
> intern 的 OA 早就不是两道普通 coding 题了——现在跟 ng 全职一样，也有 aicoding 这种题型。这种我做了上百场，基本都在舒适区，可全程辅助、support。
> 如上图：
> 库存分配题：先按 bid 降序、timestamp 升序处理；同价用户按时间顺序轮询分配，最后返回一次都没拿到商品的用户 ID。
> Issue 创建题：校验 title / team / parentIssue，按 team 生成递增的 TEAM_KEY-编号，真正创建 Issue / Sub-Issue，并返回完整 issue 数据。
> 有问题的直接甩过来就行～
> #北美求职[话题]# #面经[话题]# #sde找工[话题]# #美国留学生[话题]# #ng找工[话题]# #留学生求职[话题]# #Amazon[话题]#

### 20. 亚马逊SDE1 27intern oa还是两道coding

小红书 · 帖子 · 精粹澳白 · 2026年10月22日 16:14
原帖: https://www.xiaohongshu.com/explore/6ada366b000000002c03b52a?xsec_token=YB3m33TSuoRHkIKKgiIkY44vIsSn93z_gaHVUeGlp9FAM%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g008326kpb805k66g5ql8n8qks600imvriqg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1d5d4d8f4cd86cae5ca0ffde6dc057f0&t=6ae94819

> 亚马逊SDE1 27intern oa还是两道coding
> 上半年就在传intern也要像ng这样要有aicoding，不过最近十月份做了好几个都是两道正常coding，中等难度，没啥问题，都是20分钟保定，轻松ac
> 	
> 第一题类似于lc200/695，给定一个m×n的网格表示一个配送区域。每个单元格包含1表示一个房子，或0表示一个空地点，求网络中1的联通分量数
> 	
> 第二题给定一个二叉树的根节点，以螺旋顺序输出所有节点
> 	
> 按照我上半年遇到亚麻oa经验，可以重点关注
> 数组和字符串
> 哈希和常用 DSA 模式
> 二叉树及其遍历
> 图、网格、DFS 和 BFS
> 贪心算法和动态规划
> 	
> 没把握可以辅助，可问
> #24h新鲜面经[话题]# #亚麻oa[话题]# #谷歌oa[话题]# #留学生找工作[话题]# #北美求职[话题]# #留学生求职[话题]# #27intern[话题]#

### 21. 亚麻27实习OA，新鲜分享OA面经

小红书 · 帖子 · 全栈废物 · 2026年10月27日 18:27
原帖: https://www.xiaohongshu.com/explore/6ae0ed01000000002000b780?xsec_token=YB1dfM31JO1ARvkXUpoPeiqJOI_FZ-PK5kYLxuSr8rUlo%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326rb2mj95qdg5ppbdku7dljem6un5no?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c508ff9be2671be5369462162afde0e0&t=6ae94819 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326rb2mj95qd05ppbdku7dlje2k90qpo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a1e1a6ff7e438662f528f0ffcded4577&t=6ae94819

> 亚麻27实习OA，新鲜分享OA面经
> 老样子hackerrank一个coding一个aicoding
> 半个钟就可以ac，可辅助
> 不熟悉的人还是有点小难度的，全a才有机会vo
> 	
> Q1：合并两个字符串，每次从一端取字符，求产生的冲突（前面比当前字符大的数量）较小的合并代价。
> 二维 DP，dp[i][j] 表示第一个串取前 i 个、第二个串取前 j 个字符时的较小冲突数。转移时选第一个串或第二个串的下一个字符，累加各自前面比它大的字符数量，取较小值。
> 	
> Q2：实现关注通知功能，处理分支合并后的关注、电影新增和通知查看流程。
> 顺着关注、新增、查看流程排查。补全重复关注和无效取关的判断逻辑，确保关注状态准确。完善通知生成机制，正确更新已读状态和未读数量。
> 	
> #留学生找工作[话题]# #北美求职[话题]# #面经[话题]# #留学生求职[话题]# #sde找工[话题]# #亚麻oa[话题]# #27summer[话题]# #北美码农[话题]#

### 22. Amazon SDE aicodingOA面经分享

小红书 · 帖子 · 留学生OA VO 辅助 · 2026年8月23日 15:19
原帖: https://www.xiaohongshu.com/explore/6a8b0f65000000001700bb30?xsec_token=YBJ_7HLYtjeS73qXwjzXdkP3mXkDgBF-TX8zshPRwymNM%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg3247fnleq7uig5qh7m85gg700mj947c8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=3c62cdba2aa88d68b521ae99b2cc0daa&t=6ae94819

> Amazon SDE aicodingOA面经分享
> 亚麻27summer Intern已开始，但是ng还是有的，想稳的可以找我全程指导完成，oa vo都可以，七八月份offer拿了不少，绝对可靠。
> 	
> T1：亚马逊仓库容器均衡问题  40min
> n个容器围成圆圈，相邻距离1，每个容器需存相同数量产品。只能沿固定方向移动产品，移动成本为距离×数量，求最小总成本使所有容器产品数相等。
> 思路：先计算目标数量（总产品数/n）。对每个容器，计算其“累积差值”，最小成本为所有累积差值的绝对值之和（因圆圈中固定方向移动的最优解等价于线性累积差值的绝对值和）。
> 	
> T2：MovieDB通知功能bug  60min
> 用户关注演员后，新电影上线应收到通知，但当前未收到，且通知计数错误
> 。需复现：用户关注演员→管理员发布该演员新电影→用户未收到通知，通知计数异常。
> 思路：模拟“用户关注”到“管理员发片”的全流程。先用普通账号关注演员，再切管理员号发布该演员的新片，最后切回用户号验证。重点检查通知是否送达以及未读数是否准确，以此证明系统推送逻辑失效及计数显示Bug。
> #面试求职[话题]# #面经[话题]# #留学生实习[话题]# #留学生求职[话题]# #留学生秋招[话题]# #留学生找工作[话题]# #美国找工作[话题]# #英文面试[话题]# #亚麻面试[话题]# #留学生oa[话题]#

### 23. 27summer 亚麻  OA 熟透了12min秒过

小红书 · 帖子 · 算法小栈 · 2026年8月4日 15:50
原帖: https://www.xiaohongshu.com/explore/6a720a520000000022015f6f?xsec_token=YBL_iPIqVy9LyMvA8RTRRVzy6KPTUrMhPnC0MABgjZE5c%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g008323f1sojin25g5q7bc4lttlc3tm82t6g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=62cddc441d13f8155ad0487f79ca4046&t=6ae94819 https://sns-i11.rednotecdn.com/1040g008323f1sojin24g5q7bc4lttlc3scej07g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=96db5adf72ec4a1768862366ef0ba9d3&t=6ae94819 https://sns-i11.rednotecdn.com/1040g008323f1sojin26g5q7bc4lttlc3vrlqa78?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=91be47bd62c8b0df8cb1d6e19bdfb210&t=6ae94819

> 27summer 亚麻  OA 熟透了12min秒过
> 亚麻家今年秋招OA出新题了，但都是换汤不换药，基本都是aicoding演变出来没啥难度，七月亚麻aicoding也是做了二十多个都顺利进面了，来来回回就那几套题，下面简单分享下这场思路
> 	
> 七月OA开始帮忙到终面的七八个都很顺利，拿offer的也不少
> OA这种都是一次过
> VO面前都是会提前mock  搞不定来问
> 	
> 第一题：做法就是枚举每组的大小，看看每种数字出现次数能不能均匀地塞进这些组里，能的话就算出总组数，取最小的那个。
> 	
> 第二题：把每辆卡车的载重不断除以2，得到一堆可用的容量值，然后所有容量和包裹都从大到小排序，依次匹配，看容量能不能覆盖住所有包裹。能就是合法，不能就是非法。
> #北美求职[话题]# #留学生秋招[话题]# #27summer[话题]# #amazonoa[话题]# #亚麻aicoding[话题]# #美国留学生求职[话题]# #英国留学生求职[话题]# #西雅图找工[话题]# #湾区找工[话题]#

### 24. 27 summerintern亚麻70min oa来咯！

小红书 · 帖子 · niuniucoder · 2026年10月5日 15:30
原帖: https://www.xiaohongshu.com/explore/6ac3bf3f000000001303e058?xsec_token=YBvgZ9mDze_KdY1k0jHYmOdvkH3OgDrqrWn1eH8BV3R4U%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg325uqb5rjl0d05pvn54m2nq06gf11poo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c792dd82a68b2d5ad0537ac70a693a89&t=6ae9481b https://sns-i11.rednotecdn.com/1040g2sg325uqb5rjl0dg5pvn54m2nq06u1omh6o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=2619aa2546e2b3448054c4460d36eda3&t=6ae9481b https://sns-i11.rednotecdn.com/1040g2sg325uqb5rjl0a05pvn54m2nq062ljlm5g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=6d7308e7927658e1975e3a5bfc2355d2&t=6ae9481b https://sns-i11.rednotecdn.com/1040g2sg325uqb5rjl0ag5pvn54m2nq06f88ckjg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a308d93a16fd7f7bb9c84925e2340fbd&t=6ae9481b https://sns-i11.rednotecdn.com/1040g2sg325uqb5rjl0905pvn54m2nq064ckhnu8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b84bcae98c68f7b913402c935367e6c6&t=6ae9481b https://sns-i11.rednotecdn.com/1040g2sg325uqb5rjl07g5pvn54m2nq06v1t48b8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=18cc944909d2fe6dd90abf53e0e4fdf0&t=6ae9481b

> 27 summerintern亚麻70min oa来咯！
> 陪跑内推一个同学，bg十分优秀，目前收到有两个人都是27 summer intern oa的，是70min的两coding形式。
> 	
> 大家不要被误导，再次澄清下，目前亚麻intern是70min两个lc类型，ng社招 sde2的是40min lc＋60min ai coding。不要再看虚假面经被误导。
> 目前intern仍然是前者，后续如果有update牛哥会及时更新，不管那种都是轻松搞定！
> 	
> 没有收到的也不用急，耐心等等。
> 	
> #湾区找工[话题]# #亚麻oa[话题]# #amazonoa[话题]# #oa辅助[话题]# #27intern[话题]# #美国phd找工[话题]# #usc[话题]# #cmu[话题]# #nyu[话题]# #亚麻sde2[话题]#

### 25. 27Amazon ai coding OA稳进面

小红书 · 帖子 · Offer天选之子 · 2026年8月8日 16:31
原帖: https://www.xiaohongshu.com/explore/6a7759f20000000005028b7e?xsec_token=YBJbdhl5_RCjr-lxW5AN2kNa9kNFFKK2RchlBtlf7IVKE%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg323k7v4tv7a005ob5c6qgkgkeiiv4100?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=530347877f5e60f19a3b5bdb36e9d930&t=6ae9481b

> 27Amazon ai coding OA稳进面
> 此前七月前也陆续帮助过多位同学走完OA到终面全流程，顺利拿下正式offer，本次分享两道算法题思路，没把握的同学也可以找我help。
> 	
> 第一题：枚举所有可行分组规模，统计数组内各个数字的出现频次，校验频次能否均匀划分至各组。满足均分条件就统计整体分组数目，筛选出组数最小的取值作为结果即可。
> 	
> 第二题：改动customlist里addmovie、deletemovie两个接口，先做数据校验：新增时判断影片是否已存在，删除时检查目标影片不在列表中。校验通过后执行元素增减并持久化数据，最后在controller层封装提示文案，根据校验结果分别返回400、404状态码即可。
> 	
> #亚马逊oa[话题]#  #Amazonoa[话题]# #aicoding[话题]# #27summer[话题]# #美国留学生求职[话题]# #北美求职[话题]# #量化实习[话题]# #sde找工[话题]# #英国留学生求职[话题]#

### 26. 10.20  Amazon OA 两道，27intern 首发

小红书 · 帖子 · 。。 · 2026年10月21日 15:11
原帖: https://www.xiaohongshu.com/explore/6ad8d6230000000031026373?xsec_token=YBuidkVEPjNhcvGrL_pBtb3QJBspdQ2FrzWriZFU_uo7k%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g008326jeantb566g5pujm55ing554n46n40?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=2513a155d5bcbbf87dcfe2e8ecc4b008&t=6ae9481b https://sns-i11.rednotecdn.com/1040g008326jeantb56505pujm55ing559uchuh8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=525991269c80fbcc75cd0d9a1c03ca9e&t=6ae9481b

> 10.20  Amazon OA 两道，27intern 首发
> 最近麻子的 intern 也开始发 OA 了
> intern 不再是两道普通 coding 了
> intern 根 ng 全职一样有 aicoding
> 这种类型做了上百场了，都是舒适区
> 可辅助 support
> 	
> 如上图
> 库存分配题：先按 bid 降序、timestamp 升序处理；同价用户按时间顺序轮询分配，最后返回一次都没拿到商品的用户 ID。
> 	
> Issue 创建题：校验 title/team/parentIssue，按 team 生成递增的 TEAM_KEY-编号，真正创建 Issue/Sub-Issue，并返回完整 issue 数据。
> 	
> 有问题的直接甩过来就行#oa辅助 #vo辅助
> 	
> #北美求职[话题]# #亚麻oa[话题]# #27summer[话题]# #27intern[话题]# #留学生找工作[话题]# #美国留学生[话题]# #hackerrank[话题]# #

### 27. Amazon 27summer OA aicoding 全A了

小红书 · 帖子 · 如意offer · 2026年9月4日 00:44
原帖: https://www.xiaohongshu.com/explore/6a9a1485000000002502d89f?xsec_token=YBDx8E_BtftwRvtTYeMVfTg2L550SvEWDRCc-MrkMwssQ%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0324m54hga7k005pob6ghne9cefmfhqr0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ae7e28ed991bd7bd2efc809525189820&t=6ae9481c https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0324m54hn3nu005pob6ghne9cef5b8sb8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=efb1a49d325955e76d1a17fb1b8f2ff0&t=6ae9481c

> Amazon 27summer OA aicoding 全A了
> 收到亚麻OAVO都可以来约
> OA都是一次A
> VO面前都是会提前mock
> 亚麻ng最近上岸了好几个同学了
> 	
> 第一题 区间覆盖+权值和计算
> 	
> 核心目标是把若干个区间合并之后，统计所有没被任何区间覆盖到的元素的权值总和，这里每个元素的权值定义为：把所有元素重排序之后，数组里严格小于当前元素的元素总个数。
> 解法完全在线性扫描+排序的时间复杂度就能搞定：先用差分数组快速标记，统计出每个下标位置被区间覆盖到的次数，筛选出所有完全没被覆盖的元素。之后把全量元素按数值升序排序，统计带权前缀和，最后对每一个未被覆盖的元素，直接二分查找快速定位出严格小于它的元素总数，累加起来就是最终的权值总和，全程不会跑冗余遍历。
> 	
> 第二题 评论CRUD接口修复
> 	
> 要补全评论的创建、编辑两个接口的逻辑，保证评论实体能正确关联所属问题ID和当前操作的登录用户，按需求返回规范响应。
> 创建评论流程：先做三层参数校验，校验评论内容非空、对应关联的问题ID合法、当前登录用户身份有效，校验通过后持久化存评论实体，同时同步生成一条对应的新增评论埋点活动记录。
> 编辑评论流程：先做权限双重校验，确认要修改的评论实体真实存在，且当前登录用户正好是这条评论的作者本人，校验通过后更新评论内容，同时把标记位isEdited置为true，最后把实体转换为统一DTO结构返回。
> 最后在Controller层统一补全异常分支的判断逻辑，参数非法时返回400状态码，越权操作时返回403状态码，就完全符合接口要求了。
> #面经[话题]# #北美求职[话题]##ng求职[话题]# #美国留学生[话题]##留学生求职[话题]##AmazomOA[话题]##AmazonVO[话题]#

### 28. 亚麻27internoa全ac

小红书 · 帖子 · niuniucoder · 2026年10月26日 21:44
原帖: https://www.xiaohongshu.com/explore/6adfc9bd000000000502d05c?xsec_token=YBM1XqRzqIuyWjpm5BppAYvUGpCF8q9Ut29jZPVfhOE0o%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50jg5pvn54m2nq06i937vpg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=603ff994bd6cf288d4f4cfdf732c0b45&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50hg5pvn54m2nq064ibav3g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=13a5b548dafa8e5e4175862ab00f4625&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50f05pvn54m2nq06f6f8pr8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=6ebfe235839cf09ecfc43852db257fe5&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50e05pvn54m2nq06gpcp6s0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=e5280959206ee4f8b37e623a0da2f252&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50eg5pvn54m2nq068g7tob0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c4497c8195460e3a3e95923b691c14e1&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50gg5pvn54m2nq06dqi58d8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1fba0cf80b9b4beafdc36fa00fd6f7ca&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50fg5pvn54m2nq06ll925og?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=2a88f313aa6feb969a18fab839b0ebb4&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50g05pvn54m2nq06uknrs3g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c0ee9f9b27cf21702472f9a2604bf034&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50i05pvn54m2nq06soaen00?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=29823df2336adced0b11ecaffe2128a1&t=6ae9481c https://sns-i11.rednotecdn.com/1040g2sg326q7cuqu50ig5pvn54m2nq06un1dvdo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=bd8d5992fbb9f02f54a84eeac1bc40df&t=6ae9481c

> 亚麻27internoa全ac
> 牛哥名校陪跑的几个，陆续收到oa，亚麻27intern的，今年ng收尾，马上接上来年intern了，之前做过的还是2coding 70min。现在有的40+60min，一个coding一个ai coding，不确定以后是不是大规模intern向ng 社招形式靠拢。各位ai coding说实话很难一时半会提升。亚麻vo不考。所以oa阶段没必要花费太大精力准备。好好熟悉下oa新形势。all in vo复习才是最佳策略！
> 	
> 另外亚麻AS也有在约，这个得准备bq coding,paper内容。ng得秒个五六轮，做好复习准备。
> 	
> #亚麻oa[话题]# #oa辅助[话题]# #amazonoa[话题]# #亚麻面经[话题]# #亚麻intern[话题]# #亚麻offer[话题]# #amazonoffer[话题]# #美国phd找工[话题]# #appliedscientist[话题]# #亚麻vo[话题]#

### 29. 十一月Amazon oa轻松pass

小红书 · 帖子 · 精粹澳白 · 2026年11月1日 16:23
原帖: https://www.xiaohongshu.com/explore/6ae76795000000002501c534?xsec_token=YBv_lTQdVu38yoMYhEMoyyryw8Ogdzs-fV7eBlYiwup7g%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg3271lh3g3mgk05ql8n8qks600jpu39f0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=2e353b746aa38f25ad3ba7e01d2e0b25&t=6ae9481c

> 十一月Amazon oa轻松pass
> 有些是两道coding，看时长，十一月刚刚做的亚麻oa， 第二题是aicoding
> 没把握support辅助
> 	
> T1给一个排列数组和窗口大小 k，要求恰好选一个长度为 k 的连续窗口内部升序重排，让操作后的数组字典序最大，因为升序本身就是窗口的最小排列、重排只会让数组在窗口起点变小或不变，所以有长度≥k 的递增段就直接返回原数组，否则从最右窗口起、左边递增时左移，用窗口最小值与左邻比较选破坏最小的窗口排序就正反扫一遍就做完了
> 	
> aicoding 要你修 searchMovies，支持关键词 q 跨所有字段匹配，还要叠加类型、评分、年份、导演、编剧这些筛选，结果按评分降序、同分按热度降序，我们就先调 searchMoviesAdvanced 按其余条件筛出候选，再补 q 在所有字段做不区分大小写包含匹配、genre 任一命中即保留，最后按 rating 再 popularity 降序排就好了
> 	
> #谷歌oa[话题]# #亚麻oa[话题]# #27intern[话题]# #北美求职[话题]# #亚麻OA测试[话题]##amazon实习[话题]# #留学生实习[话题]#

### 30. Amazon 27 intern OA 全AC

小红书 · 帖子 · 内推小报童 · 2026年10月28日 08:57
原帖: https://www.xiaohongshu.com/explore/6ae1b8ee000000002a031b94?xsec_token=YB-4rEbzkj0lpAqM0s00aWZhTY8yvUcH1cdwS7k4Aj5nA%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0326s3v89j5g005qihsr0k0101mgsgsp0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=12ce532f71da09c96a9412d42df5b685&t=6ae9481c

> Amazon 27 intern OA 全AC
> 帮身边几个同学陆续做完亚麻27 intern的OA，全部顺利AC了，来同步下今年OA的新变化。
> 	
> 之前intern OA大多是2coding 70min，
> 现在有不少场次改成 40+60min 的组合：一道常规coding + 一道AI Coding。
> 体感上AI coding想稳定拿分门槛更高，短时间很难快速提分。
> 	
> 结合亚麻的招聘节奏说下策略：
> 亚麻VO是不考察OA原题的，所以OA阶段不用死磕、投入过量精力。
> 核心思路：熟悉OA新题型规则、保证能过线即可，重心all in VO准备才是性价比最高的选择。
> 	
> 顺带一提，亚麻AS（Applied Scientist）岗也陆续开始邀约面试，这个路线准备方向不一样：BQ、coding、论文内容都要准备，NG一般5-6轮面试，备考周期要预留充足。
> 	
> 马上就要大批量开下一年intern岗了，还在准备北美tech找工的同学可以提前规划起来。
> 	
> #亚麻面试辅助[话题]# #OA[话题]#  #amazonoa[话题]# #亚麻intern[话题]##亚麻面经[话题]#  #亚马逊实习[话题]# #北美找工[话题]# #SDEintern[话题]# #amazonintern[话题]#

### 31. 11月份的第一场Amazon OA顺利通关

小红书 · 帖子 · oa vo通关王 · 2026年11月1日 15:42
原帖: https://www.xiaohongshu.com/explore/6ae75dfd000000001e0153eb?xsec_token=YBv_lTQdVu38yoMYhEMoyyrxfmkE2BeJ6yzthyWWRVRv4%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g0083271kapgq6i605of2kqmk1dte2ktl50o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=fa5e8777c0f01a596b94fa99f832213f&t=6ae9481d

> 11月份的第一场Amazon OA顺利通关
> intern的一个oa，coding部分100分钟，一个传统coding一个ai coding，非常熟悉了40分钟就pass了。
> 第一题比较简单，分享一下第二题题
> 这道题是 ​​Bug Fix 类​​，核心思路：
> 当前 issue 创建后没有正常出现在 board 和 issue list 中，需要排查模型层和路由层。
> 1. ​​检查模型字段映射​​：确认 Issue  model 的 init 参数是否和数据库 schema 一致，重点看 is_subissue、parent_id 等字段有没有漏传。
> 2. ​​检查创建接口的返回值​​：create_issue 方法是否正确返回了新建对象，还是返回了 None。
> 3. ​​检查序列化逻辑​​：board view 查询时是否遗漏了新建的 issue，比如默认加了 where(status='open') 但新 issue 的 status 没被正确设置。
> 逐层排查，从 create_issue → DB 写入 → query 返回 → 前端渲染，找到断链处修复。
> 	
> 可以辅助oa vo
> 想稳的tt，全程实时辅助
> #留学生实习[话题]# #亚麻面试[话题]# #亚麻笔试[话题]# #亚麻oa[话题]# #亚麻vo[话题]# #oa辅助[话题]# #vo辅助[话题]# #hackerrank[话题]# #Amazon面试[话题]# #美国找工作[话题]#

### 32. 9.8亚麻Amazon sde intern还是两道编程题

小红书 · 帖子 · 暴力解全部（接oa vo） · 2026年9月8日 16:36
原帖: https://www.xiaohongshu.com/explore/6aa039970000000026017ffe?xsec_token=YBatLWGvKT5rS40IVUEjRUQJHvsWvUhBHWbS9qrf1yOR0%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8324s577k82m6g5oojenllahqablc5dt8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c966baef1b875cddab350475f4292042&t=6ae9481f https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8324s577k82m605oojenllahqaijupgug?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8f905cf4a8ed1e80ac4c262be3a24921&t=6ae9481f

> 9.8亚麻Amazon sde intern还是两道编程题
> Amazon intern OA还是两道普通的编程题，没有aicoding，都是medium难度，简单说一下题意和思路
> 	
> Q1
> 给了一个全是小写字母的字符串，要找到里面只出现一次的字符最先出现的那个字符的位置，要是字符串里没有只出现一次的字符，就返回-1
> 思路就是先用哈希表统计每个字符出现次数，然后从左往右扫一遍，找到第一个次数为1的字符位置就行，找不到就返回-1呗
> 	
> Q2
> 给了一个数组，每个数字代表某gu的利润，要找出数组里所有不同的gu对，让这两个gu的利润加起来刚好等于目标值target就行
> 思路就直接遍历数组用set记出现过的数，对当前x看target-x在不在set里边，在的话就把排序后的数对丢进另一个set去重，最后返回集合大小就行
> #亚麻oa[话题]# #27intern[话题]# #Amazon面试[话题]# #Amazon实习[话题]# #北美实习[话题]# #北美找工[话题]# #留学生找工[话题]#

### 33. 7.27Amazon aicoding思路吃透

小红书 · 帖子 · Calvin · 2026年7月27日 15:45
原帖: https://www.xiaohongshu.com/explore/6a677d15000000001102c4d5?xsec_token=YBMEpG0PxMVJeVcCm6M4Wf6IoOPjC93nRJcr9Lkh6nuXo%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k03234o8cldms005qbr989ocj07tuqqfh8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=363d627e71fd66496f709dd8ed5e5474&t=6ae9481f

> 7.27Amazon aicoding思路吃透
> 两道题都不偏，核心逻辑捋顺了，OA稳进面没问题，需要的记📝
> 	
> 第一题 差分统计覆盖次数，筛出未覆盖的数，排个序，预处理前缀和，然后对每个未覆盖数二分查找比它小的个数，累加就是答案
> 	
> 第二题 新增评论先校验内容、工单和当前登录人，存评论顺手记条日志。编辑的话，先查评论在不在，再确认是不是本人发的，是的话更新内容，标记一下已编辑，最后统一转DTO返回，Controller层记得加异常处理，参数不对就400，没权限就403，搞定
> 	
> #Amazon真题[话题]# #留学生求职[话题]# #亚马逊OA[话题]# #sde[话题]# #ng[话题]# #北美求职[话题]# #亚马逊面试[话题]##留学生实习[话题]# #summerintern[话题]#

### 34. OA/VO都不完美的亚麻intern面经

小红书 · 帖子 · 蒋老师带带我🦖 · 2025年2月6日 03:04
原帖: https://www.xiaohongshu.com/explore/67a426a9000000002a000a92?xsec_token=YBObarYKDpAzRmZKY5Q7KAsZw4EJVqtOwTp5S-3tH58mg%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g00831dhvupougs005o7rpig082ajtdemt28?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=0054202a30ee9fd9b6277e48c35b5752&t=6ae9481f

> OA/VO都不完美的亚麻intern面经
> OA：
> Coding：两道题，70分钟，两道题难度都很高，最终完成了1个半，有道题test case没有全过
> 行为测试：油管上有一个视频讲亚麻LP怎么选答案的关键词（ACE AMAZON WORK STYLE ASSESSMENT），Bahroz Abbas的频道，我认为他讲得已经非常全面了，包括回答每个问题的策略
> 总结：题目没有做完仍然拿到了VO，这两道OA太难了，始终记得面试筛选永远是你和其他竞争者比，你觉得难，其他人也不会容易，所以OA做不完也可以有机会很快拿到VO。
> 	
> VO：
> 组招 AI/ML sde intern, 印度面试官
> 整体结构：BQ 15分钟 - Coding 40分钟 - 反问5分钟
> BQ：两道经典bq题目，没有超纲没有简历拷问
> Coding1 - 一道双指针解法的题，后来查了下和LC撕撕散像但也不是，比较简单我就秒了
> Coding2 - 某OOD + heap/quickSelect算法（经人提醒我删掉细节了）后半部分部分没写完，口述实现得方式以及时间复杂度
> 总结：一开始他就跟我讲要考两道题，同时说招的这个岗对数据结构算法要求较高，出了两道题都不是tag的，我心想我肯定凉凉了，索性就一直和他交流对应我的想法，边说话边写代码，他问了我包括为什么用这个方法，heap是什么结构，为什么堆上是最小的这种比较基础的问题，全程没有什么笑脸。
> 以上就是我的面经，每一轮都有瑕疵，都涉险过关，我的猜测可能因为是组招，他出同样的题让不同的候选人来做，所以你是否能过取决于竞争者的表现，所以侥幸拿到了offer[微笑R]
> 	
> 给大家的建议，我准备亚麻准备了2周：
> - 虽然亚麻tag 近30天没特别的用，但是刷好前100道题，能让你熟悉基本的套路
> - 亚麻OOD今年intern考核比之前多，可以在LC上看下麻的OOD面经，经典题目停车场，locker，访问网页记录，播放器近30天清单，tickets登录等有点概念
> - 注意收集地里/小红书/LC讨论区/reddit LC讨论区的近两周面经，万一遇到原题呢
> - 一定要在VO前每天mock两个人，有条件的可以找印度人熟悉听感
> 	
> 私信问其他人面经被ghost，所以请珍惜愿意分享面经的博主吧（比如我哈哈哈），我希望国人好好帮助国人，社区越来越好
> #面经[话题]# #留学生找工作[话题]# #amazon[话题]#

### 35. [面筋攒人品]面完Amazon感觉身边都是好人

小红书 · 帖子 · Jerry学长敲代码中 · 2026年10月27日 09:32
原帖: https://www.xiaohongshu.com/explore/6ae06fbf000000002b01bab1?xsec_token=YBkRwD0RJ_-yGLOEWATAc3RhBxQJYRFSvIdwkBbsibH48%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/spectrum/1040g34o326qr77klk4105pl33r1ne1g0jeb89n8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c6d7916d45ad8608b5fd8b09aacf4bb9&t=6ae94834 https://sns-i11.rednotecdn.com/spectrum/1040g34o326qsa7ri4a0g5pl33r1ne1g01h802q0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=28be8da4f66fe161f0a4f6945f252605&t=6ae94834

> [面筋攒人品]面完Amazon感觉身边都是好人
> 看到最近Amazon在给26/27ng发OA了，来说下相关情况
> 	
> Amazon一直会考传统算法题，但真正拉开差距的，往往不只是能不能写出代码，而是能不能处理follow-up、分析复杂度，以及把代码写得稳定
> 	
> 🔹 Array / Hash Map / Sliding Window：基础题型依然要练，重点是代码正确性、边界条件和复杂度。
> 	
> 🔹 Tree / Graph / BFS / DFS：不只要会套模板，还要能解释为什么这样做，以及有没有更优解。
> 	
> 🔹 System Design：前两天R2考了URL Shortener，涉及Base62生成短码、Redis缓存、高并发读写和异步点击统计，要讲清楚设计取舍
> 	
> 🔹 Data Structure Design：LRU Cache、Queue、Heap等经典结构，除了实现功能，也要解释Time Complexity和Space Complexity
> 	
> 🔹 Follow-up短码冲突怎么处理、缓存什么时候失效；算法题也可能继续加限制
> 	
> 🔹 Coding之外，VO还可能考察Leadership Principles，准备好真实的项目经历，尤其是遇到困难、解决冲突、承担Ownership和做出取舍的例子
> 	
> 📌 OA和VO怎么准备？
> 	
> OA重点练限时Coding、正确性和边界条件；VO除了代码，还要主动Clarify需求、解释思路，并准备好回答Trade-offs
> 	
> Amazon不同role、批次的流程和题目会有差异，不存在固定题库，但大部分问题都较为常见和通用。
> 	
> 与其盲目刷大量LeetCode，不如把高频题型练到能独立实现、解释思路、处理Follow-up。
> 	
> 📩【AMA】
> #Amazon[话题]# #美国留学生[话题]#  #Amazon面试[话题]##LeetCode[话题]#  #26NG[话题]#  #27Summer[话题]#  #美国找工作[话题]# #27ng[话题]#  #SWE求职[话题]#

### 36. 10.15 Amazon亚麻sde intern 两轮顺利面经

小红书 · 帖子 · 慕云树下 · 2026年10月15日 14:04
原帖: https://www.xiaohongshu.com/explore/6ad0dd68000000001801afc4?xsec_token=YBK78jbRzrOXSEIV436CfjwgdbGu6tea4aZxs6Vs4ouV4%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g008326bkvpn6506g5qkuq2oku100r983n8o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=bd0fef509d7fc970627e004e82dbf56d&t=6ae94833

> 10.15 Amazon亚麻sde intern 两轮顺利面经
> vo1：BQ + Coding
> 是个ABC小姐姐，开场 BQ 主要围绕项目经历展开，介绍做过的项目以及自己负责的部分，然后自然过渡到 Coding考字符串与数据处理，全程配合的非常顺利
> 	
> Coding：设计一个日志统计工具，输入多条用户操作记录，统计每个用户的活跃次数，并支持按活跃次数查询排名靠前的用户。
> 	
> 思路：用 HashMap 统计每个用户的操作次数，再根据次数排序输出结果。如果查询频繁，可以考虑维护有序结构，减少重复排序的开销。
> follow-up: focus your preparation on two points
> 1 .how to optimize time complexity; and
> 2. how to compute statistics in batches and merge the results when the data is too large to load into memory all at once.
> 	
> VO2：BQ + Coding
> 以 BQ 为主，关注复盘与方案优化
> 	
> 这一轮重点准备 Critical Feedback、Failure 和 Long-term Goal 相关问题，回答失败经历时，不只描述问题，还要说明自己承担了什么责任、采取了哪些改进措施，以及之后如何避免类似问题，面前都有好好准备，最后顺利结束
> 	
> Coding：设计一个简化版限流器，限制每个用户在指定时间窗口内能够发起的请求次数。超出限制时拒绝请求，窗口内请求未超限则正常放行。
> 	
> 思路：使用 HashMap 保存用户对应的请求时间记录。每次收到请求时，清理窗口之外的旧记录，再判断当前窗口内的请求数量是否达到上限，最后决定是否放行。
> Follow-up:
> 1. How do you control memory usage caused by a large number of users?
> 2. If the service is deployed across multiple machines, how do you ensure rate-limiting rules remain consistent?
> 3 How do you trade off between fixed-window and sliding-window approaches?
> 	
> 最近intern 亚麻 🐶歌 TT stripe call ai都辅助很多了，基本全部OA开始帮忙到终面全部顺顺利利#27intern[话题]# #27summer[话题]# #Amazon面试[话题]# #亚麻vo[话题]# #亚麻实习[话题]# #美国留学生实习[话题]# #北美求职[话题]# #留学生实习[话题]#

### 37. Amazon 27intern OA  轻轻松松AC

小红书 · 帖子 · OA VO 实战 · 2026年7月31日 14:32
原帖: https://www.xiaohongshu.com/explore/6a6cb21300000000260370e4?xsec_token=YBQggM1bZes90IoyFeDPdp0axEKcOzDFz6Xu1cWrc2G3Y%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k83239qukmbms005qi2ccdk0202c3ipjko?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=56e6a87fba4fdb2708fdce274be6829a&t=6ae94834 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k83239qukohn2005qi2ccdk0202lp6q6go?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c4b579fb5f4cd07fd29fdbcd854e544e&t=6ae94834 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k83239qukqu74005qi2ccdk0202ar25u00?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=e76f74ae1e3611e79874e680f10f4c2f&t=6ae94834

> Amazon 27intern OA  轻轻松松AC
> 最近做的27summer OA都一次通过，VO前也会先mock，搞不定的可DD。
> 简单分享下两道解题思路
> 	
> 第一题：思路其实挺简单的，核心在于利用合适的数据结构（比如优先队列）来维护状态，同时配合懒删除标记来处理失效元素，按轮次推进就可以了。
> 	
> 第二题：这题的关键在于预处理。通过不断变换数值来穷举所有可能的状态，然后结合贪心策略进行降序匹配，挨个验证覆盖情况就能得出结果。
> 	
> TikTok 亚麻 谷歌 微软等
> 都有在做
> 	
> #AmazonOA[话题]##Intern[话题]# #暑期实习[话题]# #27届实习[话题]# #大厂面经[话题]##北美求职[话题]##留学生秋招[话题]# #oc[话题]# #vo[话题]#

### 38. 亚麻27summer OA 两题10min 一次秒

小红书 · 帖子 · oa vo辅助来Offer · 2026年8月3日 16:22
原帖: https://www.xiaohongshu.com/explore/6a70c04b00000000320317a2?xsec_token=YBsg_NN5xXCqLgjrof7Vw5QLdOn8yr-EEoVFce8EeolWs%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8323dpjpo670705qh467j0gc0328vkcc0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ad6d267ecde4cbb29b7f552afd2b3f7d&t=6ae94834 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8323dpjpo6707g5qh467j0gc03v8jbvjo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=135e1b27651a0c06ca3d16c6b367b620&t=6ae94834

> 亚麻27summer OA 两题10min 一次秒
> 亚麻家题早已轻车熟路了，题型基本都是老套路，换汤不换药都是十分钟内AC一题，秋招开始逐渐开放了，收到OA VO都可以来约 ，下面讲下两题思路
> 	
> 第一题：从数组中选数，选了一个数就不能选它左右相邻的数，使选出的总和最小
> 用小根堆优先取当前最小的未选数，选中后把左右相邻的数标记为已访问（不能再选），重复直到堆空。
> 因为每次拿的都是全局最小的可用数，所以最终总和就是最小可能值。
> 	
> 第二题：对字符串的每个前缀，判断它最多能分成几个相同的子串
> 先用前缀和数组 p 统计每个前缀中每个字母的出现次数。
> 然后枚举长度 d 和倍数 j，检查前 j*d 个字符中每个字母的出现次数是否正好是前 d 个字符的 j 倍。
> 如果是，说明这个前缀可以分成 j 个相同的段，记录下来。最后返回每个位置对应的最大分段数。
> 	
> 北美各大小厂 亚麻 谷歌 TT 微软 akuna  optiver等OA VO都很熟悉了
> 拿offer也不少
> OA都是一次AC
> VO面前会提前mock
> #北美求职[话题]# #27summer[话题]# #亚麻oa[话题]# #amazon面试[话题]# #sde找工[话题]# #ng找工[话题]# #湾区找工[话题]# #googlevo[话题]# #美国留学生求职[话题]# #英国留学生求职[话题]#

### 39. Amazon summer intern waitlist

小红书 · 帖子 · Puggo · 2026年4月14日 19:17
原帖: https://www.xiaohongshu.com/explore/69de92d0000000001b02265a?xsec_token=YBCFwwSmfqMY7M43N3TEDHGJJjfY_vyBNxceKM5J-FXoQ%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831uv0q0tg2i0g5p5ektoikd6jr997hb8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=d3d87415cac6d2343172d56fc827e080&t=6ae94834

> Amazon summer intern waitlist
> 4.28 Update：上周被 ghost 了一整周，加上 tt 实习开始时间快到了，就只能申请 tt 的 cpt 了。因为学校不允许 cpt 申请后更换雇主，无奈只好拒了 team match 面。这个 summer intern 找工就此划上句号。感谢所有人的帮助和支持，我感觉我真的非常幸运！
> 	
> 上周面完两轮 vo，今天收到面试通过，但似乎是原组没有hc，被丢进池子等tm的邮件
> 	
> timeline:
> 去年 12 月 OA
> 3.10 vo survey
> 4.2 vo confirmation
> 4.8 vo1
> 4.9 vo2
> 4.14 收到面试通过但原组无 hc 于是泡池子的邮件
> 4.20 match 到一个组约 hm 面
> 4.27 啥b hr ghost 了我一周，等不及了我 cpt 都办了，这么拖谁还面啊[失望R]不面了
> 4.28 拒绝后续流程
> 4.30 进 waitlist，但由于 usc 不给 fall full time 所以并无卵用 [微笑R]
> 	
> 最后放一个 amazon intern 的进度统计，感兴趣的 uu 可以点一个
> #亚麻实习[话题]# #亚马逊实习[话题]# #美国暑期实习[话题]#

### 40. 亚麻vo过经

小红书 · 帖子 · 一颗草莓 · 2026年4月14日 09:04
原帖: https://www.xiaohongshu.com/explore/69de032e00000000230114ee?xsec_token=YBCFwwSmfqMY7M43N3TEDHGD-3VJpsJXfMCw1_HNYk-Kg%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031uufq1koj40g5nbjt28gb7hflfd16rg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=369c8ec169495f39cf0bb9e4066ef92d&t=6ae94834

> 亚麻vo过经
> vo前在xhs看的面经帮到我很多 来回馈社会一下💖
> 	
> - bq问了tight deadline, 收到的批评，怎么处理一个很模糊的需求, 有follow up深挖技术细节，没有拷打简历
> 	
> - bq一定要准备gen ai相关问题！一位问的很general，问我使用ai的经验，另一位面试官问的很细他问我怎么architect ai chat bot
> 	
> -coding运气好碰到特别简单的题目！一道判断parenthesis能不能合上，第二轮是two sum，解出来之后出了一道变体
> 	
> 🌟其实我面试过程超级紧张 面完在xhs疯狂搜索相同的经验希望能得到安慰 但是当时没能看到类似的帖子 现在可以放心告诉大家就算尴尬或者有答得不好的地方也不要灰心！！我们可以的！！

### 41. 亚麻intern vo（已offer）

小红书 · 帖子 · 南北绿豆（ng找工版） · 2026年4月14日 01:16
原帖: https://www.xiaohongshu.com/explore/69dd955b0000000023020b50?xsec_token=YBCy1TT4DjiHsJuiJ6VnShcFQBWYgecwGoG6K1tST3nnc%3D&xsec_source=pc_search
图片: https://sns-i27.rednotecdn.com/notes_pre_post/1040g3k031uu2hucu1m005o6jcgd856ikltpsno0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=131e01c182dc84ead17482c42bec4a37&t=6ae94834

> 亚麻intern vo（已offer）
> bq：support另一个peer的经历
> 比较challenging的经历
> 后面的不太记得了 不怎么难回答反正 套用的都是之前的故事
> 之前实习里用到了aws ec2所以稍微followup了一个实现上的小问题
> mgr问了用ai辅助编程的经验
> 	
> coding：一个n-ary找subnodes数量 一个找greatest depth 一个lc210变式（只给出given course需要的dependency顺序+存在loop）解法是加一个set来track dfs的call stack检测到loop就退出
> timeline：
> 2.28投递
> 3.4 oa invite
> 3.8 完成oa
> 3.9 3.17 保温邮件x2
> 3.30约面
> 4.10两轮面试 一轮eng 一轮mgr
> 4.14 offer
> #北美生活[话题]# #北美求职[话题]# #北美实习[话题]# #北美找工[话题]# #sde找工[话题]# #转码上岸[话题]# #留学生求职[话题]# #北美程序员[话题]##亚麻面试[话题]# #转码[话题]#

### 42. 亚麻AS Intern - 25天上岸经验分享

小红书 · 帖子 · 才不是至尊宝 · 2025年4月30日 05:11
原帖: https://www.xiaohongshu.com/explore/6811b0eb000000000b015ad7?xsec_token=YBAsO_xdfcQIw4MGBRBids3q7sQrc3P-cVxbQhZZCEHec%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031gsuq620ji005nc1eha0b473kl0dt78?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=403e70e36aa77b1a0d0fbcee922268d0&t=6ae94837 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031gsuq620ji0g5nc1eha0b47373108v0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=198a952eac0e1225cba1406923fb3ed3&t=6ae94837 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031gsuq620ji105nc1eha0b473haslsuo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ea80dc8cb98effa6a81b0b6d10f86e1e&t=6ae94837 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031gsuq620ji1g5nc1eha0b473psbdi88?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=cb7807548090e3635aa751210eefadba&t=6ae94837 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031gsuq620ji205nc1eha0b473kivs3p0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=5f206e0379cd1e0f6403aaccb4a97801&t=6ae94837 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031gsuq620ji2g5nc1eha0b473iksf6ig?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=dc540a955bbf1372d2c1ac77262b0c59&t=6ae94837 https://sns-i11.rednotecdn.com/1040g00831gt9sedjju005nc1eha0b473hi3orso?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=7c6fcd039d77195a4ccb8baa3237bb4d&t=6ae94837 https://sns-i11.rednotecdn.com/1040g00831gt9sedjju0g5nc1eha0b4734t9btvo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=f07b0e940aa79854574bdd042ec9d4da&t=6ae94837

> 亚麻AS Intern - 25天上岸经验分享
> 上岸了上岸了！历时25天，把好运传给想上岸的人儿！
> 📍p2: Timeline
> 	
> ✳️ p3-4: VO面经
> 	
> 🔆 p5-6: 面试准备tips
> 	
> 💫p7-8: 面试准备资料，整合了个repo，更新中！
> 	
> 点开portal看到offer的瞬间，其实脑中闪过好多画面：上次认认真真准备面试，还是六年前本科毕业的时候；上次收到offer内心狂喜，是三年前申请phd的时候，不知不觉间已经走了这么远的路，不敢说轻舟已过万重山，但也感谢自己在每次可以努力的时候没有偷懒。当然，感觉更多的是幸运吧，整个过程中都一直收到各种支持和帮助，外加一点点个人努力，才有了这个结果，这个我自己很满意的学期。
> 任何向前迈出的一步都意味着一次新的开始，喜欢这种一直在路上的感觉，也希望分享下这次上岸的经验，希望可以帮到需要的人！祝早日上岸, 冲！
> 	
> #大语言模型[话题]# #亚马逊[话题]# #暑假实习[话题]# #留学生求职[话题]# #申请季[话题]#

### 43. Amazon intern vo准备心得

小红书 · 帖子 · 东耕西牧 · 2025年3月18日 00:52
原帖: https://www.xiaohongshu.com/explore/67d8c3cc000000001d027bf9?xsec_token=YBfEYhWlz6piCY-eaVq6kqU6GA6Jj4Xy3MeVFPwo0FtFA%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg31f5c4iq05u605nutcr2088fagjrj870?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=256b58ca54491a644b3e00bf5bfb182a&t=6ae94837

> Amazon intern vo准备心得
> 在准备亚麻vo期间看了很多大家分享的经验，收获了很多帮助，所以想总结一点自己的经验和心得，希望能帮到大家[害羞R]
> 	
> 关于自我介绍：自我介绍不一定会问，但是万一问到了，说的磕磕绊绊会留下不好的第一印象！可以把自己的经历围绕岗位串一下，突出从本科到现在在这方面的成长，长度在两分钟左右
> 	
> 关于bq：有时间的话建议看一下亚麻官方的LP视频，每条LP下面其实有不少小细节，可以融到自己的bq里：比如earn trust中提到了1. be honest and straight forward 2. challenge respectfully 3. acknowledge mistakes and improve，想不到故事细节怎么填充的时候就可以从这些地方找灵感。基本上是一个bq对应几个LP，每个LP又有相关细节，所以可以从这个结构入手准备每个bq！
> 	
> 此外，有些常考的bq其实非常相似，比如tight ddl和quick decision，这两个基本可以用同一个故事回答，但是如果只准备了一个故事，面试官连续问了这两个问题就糟了。最好的方法是准备几个“全能”故事，能够通过增删细节应对所有bq。
> 	
> 但是我准备的时候发现，很难为同一个故事编写N个版本的细节来对应每个bq。我的方案是针对每类bq，把自己准备的故事排一个回答优先级，优先使用适用范围窄的故事！比如有两个故事A和B，A只能回答ddl一类的bq，但是B有足够多的细节回答ddl和其他几个bq，如果面试官先问ddl，应该优先说故事A：如果先说了B，面试官要是下一个bq问out of res，A和B就都没用了[石化R]
> 	
> 最后，说bq时不要让面试官觉得你在背稿子！bq本质还是故事，所以用口语化一点的方式说出来也没事。最好通过语调和重音“诱导”面试官注意你故事中的action/贴合LP等重点部分，让面试官有东西可以记录
> 	
> 关于coding：这部分我准备的一般，没什么特别的经验分享[笑哭R]vo前刷tag题的时候就可以边写边说思路，练熟confirm edge case等步骤，别vo的时候一紧张就忘了
> #amazon实习[话题]# #amazon面试[话题]# #sde找工[话题]#

### 44. 亚麻Intern VO前，我只刷了这38道leetcode

小红书 · 帖子 · 欣欣欣 · 2025年3月14日 06:57
原帖: https://www.xiaohongshu.com/explore/67d3d34c000000001d02e390?xsec_token=YB418uaxPI5MnDvrNWVQwi4w7WSVwYf__9ZE3WpWn4B4w%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmq7g4a5vecss54fjl7eqst8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ce447bd0e5b513e04113bda2aa8cd7aa&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmq804a5vecss54fj4j95ki8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8be2307cde28ebe7fe9a713bbe12053b&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmq8g4a5vecss54fj5uggujo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1a4c7862bad646fa37495c6c74e9e260&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmq904a5vecss54fj4fvpfbo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=7d654f6fbeafeb7cf3404fe26ba9de7d&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmq9g4a5vecss54fj0328n8o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a3f48c74b705e0ad200da16790283c6b&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmqa04a5vecss54fjgtn0q1o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=12b88901b13962a97a7f96f5f22c576d&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmqag4a5vecss54fjacf9uc0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b747d8a9a219253758eb04a8fc70741e&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmqb04a5vecss54fjogrrp40?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=7454653eb00637207831bff9d51bd742&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmqbg4a5vecss54fj6ojdrfg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8d21d7c59b2ed0df7d88287e8e0e2bb1&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmqc04a5vecss54fj09fb670?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=27af0ae2d40ae13f395be37a8b379d5b&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31f0j524nmqcg4a5vecss54fjb8c0un0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=913cbf8ec0754b852f6de3a3d10408bf&t=6ae94837

> 亚麻Intern VO前，我只刷了这38道leetcode
> 说来惭愧，作为一个转码选手，招聘季之前并没有系统地刷题。做题，多数是由于收到OA，就去做大家分享的题。直到确认了Amazon的coding面试，我才正式开始准备。拿到offer，可能是由于运气？但还是想跟大家分享一下，VO前我怎么刷题，希望能给大家一些参考。
> 	
> Data structures & algorithms的考点都围绕下面的Key Topics。每个topic，我重点刷3道LC （题号见图）。
> 1. Arrays & Strings
> 2. HashMaps & HashSets
> 3. Linked Lists
> 4. Stack & Queue
> 5. Recursion & Backtracking
> 6. Binary Search
> 7. Sorting & Searching
> 8. Trees & Graphs
> 9. Dynamic Programming
> 	
> 刷题方法：
> 先给自己20分钟时间尝试写出来，没写出来，精读LC的 Editorial Solutions，理解透彻后再重头写。Complexity最优的solution会优先，但我不会放过intuitive的solution，因为Amazon强调了能get it done更重要！每次写题，我都遵循先写思路后写code的原则。当天有时间的话，我也会做做（看看）Similar Questions。
> 	
> Tagged题：很重要！
> 所有Topic过了一遍后，我才开始做Tagged题，周末要带娃，周一就面试，时间有限，我就只做完了top 10 frequent。大概是前几天深耕有效果，发现自己居然也能写出medium的题了，可能也是这给了我莫大的信心。
> 	
> VO时，给到我的是top10变种题，看到题目的时候完全没想到自己是做过的，题干完全不一样，是聊完思路，开始写code之后我才发现这个解法有点熟悉！过程也有点磕碰，在面试小哥的引导下，才写出了正确的solution。🥲
> 	
> 感谢你看到最后，彩蛋：Amazon的Interview prep for SDE （Recruiter 发的link）中有在不同的地方画重点，给大家在最后一张图分享我的摘抄 😉
> 	
> #刷题[话题]# #leetcode[话题]# #amazon[话题]# #intern[话题]# #interview[话题]#

### 45. 亚麻Amazon intern 面经（Offer版）

小红书 · 帖子 · Sulight · 2025年3月9日 03:11
原帖: https://www.xiaohongshu.com/explore/67cd06db000000000e004eb2?xsec_token=YBp7jHYh6GAmDXXNtEUQV0IY23NNB-DZ2SHQ15QRP4bdA%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831epskena6e8g5n0uem0h89sun5r22g0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a31a0d2a2b3eeef37b89d485835f69c1&t=6ae94837 https://sns-i11.rednotecdn.com/1040g2sg31eptdt51mg7g5n0uem0h89su6q2t888?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=6e5ec0c09479963caf4d261cac16aff1&t=6ae94837 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831epskena6e905n0uem0h89su8vubl00?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=3966f029a63f45b5f7c5934bcfbfeec5&t=6ae94837

> 亚麻Amazon intern 面经（Offer版）
> Timeline: 11.19 oa - 11.20 做oa - 2.20vo - 3.5 offer
> 	
> 1️⃣ OA（Coding + Work Style Assessment）
> 两部分是连着的，做完Coding部分直接跳到Work Style Assessment（很多人ghost这部分没写好
> 	
> 2️⃣ VO
> 🌟 流程：双方自我介绍 - BQ - Coding - 反向BQ
> 💬 BQ:  30分钟
> 印度面试官，问的常规的两个问题：
> 1 tight ddl make decision without complete info
> 2 help peers
> Follow Up 很多，每个都问得很细，比如让解释故事中出现技术的日常使用场景
> 面试官发现我听不懂他的口音，第二个问题直接打在了Chime上（笑
> 对故事的deep dive 很多，用STAR准备好就好
> 	
> 💬 Coding：20分钟讲思路，10分钟写码
> 考了medium 325，换成了当sum = 0
> 先讲思路，follow up search和insert的时间复杂度
> 最后只剩下10分钟了，我提醒对方时间可能不够才开始让我写码，最后我大概10分钟以内写完了
> 	
> 💬 反向bq：问了expected to do if I were hired for the position；是不是组招
> 	
> -
> 🔥 建议：
> 1. Amazon leetcode不难，可以刷刷近30天的tag题；主要是bq要好好准备
> 2. 从OA到VO完全是纯玄学，OA全过也有可能收不到VO。可以托朋友去问流程，但不知道有没有帮助
> 3. 在OA之前就可以看亚麻军规14LP了，对Work Style Assessment也有用
> 4. VO整体时间自己把握，代码要写完
> 5. 最近亚麻VO考了蛮多OOD，我看的是github上有人整理的20高频版 ycwkatie/OOD-Object-Oriented-Design
> 	
> 🔚最后祝大家找工顺利🎈🍀
> #留学生实习[话题]# #亚马逊[话题]# #Amazon[话题]# #sde[话题]#

### 46. Amazon intern vo tl + 面经

小红书 · 帖子 · 东耕西牧 · 2025年3月17日 21:30
原帖: https://www.xiaohongshu.com/explore/67d89484000000001e003c6a?xsec_token=YBfEYhWlz6piCY-eaVq6kqUxyoBwcSUDNUlBLs6c8v9Dk%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031f55g5m66m005nutcr2088fatg1nto8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=cd6768305836dd52683854151d8fc4c4&t=6ae94838

> Amazon intern vo tl + 面经
> 12/28 收到oa
> 1/9 完成oa
> 1/30 收到AUTA AADA的aws intake，然而并没有看到[捂脸R]
> 2/3 AUTA follow up，填写intake
> 2/17 收到vo survey
> 2/19 vo confirm，可以看到面试官名字
> 3/3 vo
> 面试官是个很友善的印度小哥，双方自我介绍大概5min，bq问的是tight ddl和out of responsibility，面试官没有follow-up，点评了几个我bq中的细节
> 	
> coding第一题整体像简化版的LRU，大概是记录用户登录，以及return登录时间最久远的user
> 	
> 第二题是lc int转罗马数字的，刚写到一半，面试官就说OK我明白你的思路了，马上到点了就不用写完了
> 	
> 最后反问环节问了他现在做的project和amazon的一天，然后正好45min结束
> 	
> 3/17 下午一点半offer！location是east palo alto，求个组织哇！
> 	
> Update: 3/24下午收到rate vo survey
> 	
> 准备期间各种焦虑崩溃，vo之后又是漫长的等待，超级感谢这期间分享经验的xhs友友们[害羞R]大家有什么问题都可以私信或者评论！#amazon实习[话题]# #sde找工[话题]# #amazon面试[话题]# #亚麻面试[话题]#

### 47. Amazon intern面经分享

小红书 · 帖子 · Capy贝贝 · 2025年3月26日 00:15
原帖: https://www.xiaohongshu.com/explore/67e34706000000000302a1ae?xsec_token=YBK8cQA0HxPkvg1dsjKdM8T-aXwGJ9qdRBtpvJR66KSS8%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg31ffkl745n4005ps0hdji7l82r9g2ta0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=0e479b652d47fc37bc21cb19181f7c28&t=6ae94855

> Amazon intern面经分享
> 最近 Amazon 开放了大量实习岗位，分享一轮面试的考察内容，供大家参考。
> Interview Process
> 本轮面试包含Behavioral Questions (BQ) 和 Coding 两个部分。
> -Behavioral Questions (BQ)
> 面试官提了三个问题：
> 1️⃣Tell me about a time you went above and beyond for a customer.
> 2️⃣Describe a situation where you took ownership of a problem.
> 3️⃣Give me an example of a time when you received critical feedback and how you responded.
> 建议使用 STAR (Situation, Task, Action, Result) method 进行回答，重点突出所采取的行动及最终影响。
> -Coding
> Problem:
> Given a string, find the length of the longest substring without repeating characters.
> Solution:
> 使用 Sliding Window + HashSet 进行优化：
> · 维护一个窗口，保证其中字符不重复，并使用 HashSet 存储当前窗口内的字符。
> · 遇到重复字符时，移动左指针缩小窗口，确保无重复字符。
> · 遍历字符串，实时更新最长子串的长度。
> Time Complexity: O(n)
> Space Complexity: O(n)
> Interview Experience
> 本轮面试官是一位白人小哥（终于不是烙印）。整个过程中鼓励多表达思路，即使未完全确定答案，也会讨论逐步优化解法。整体氛围较为友好轻松。
> 近期 Amazon 发放了不少实习 offer，希望这份面经对大家有所帮助，祝大家顺利拿到 offer #北美求职[话题]# #amazon[话题]# #面经[话题]# #北美找工[话题]# #求职辅助[话题]# #cs[话题]# #intern[话题]# #留学生找工作[话题]# #OA[话题]# #上岸[话题]#

### 48. Amazon SDE Intern已过，复盘+题目总结

小红书 · 帖子 · 我们不生产代码 · 2025年9月29日 16:32
原帖: https://www.xiaohongshu.com/explore/68dab4b400000000130150d2?xsec_token=YBhHiGeJh5vtNsbGT5-cRdJ3Z_FvPTMhPC_jcBU8A4Too%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6g805pptgl9nds7daihrfpo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=948e7cf70792680e782f1795040313e6&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6gbg5pptgl9nds7dc43f1go?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8c5d4fd7cc697fc0ee202e88add62056&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6g8g5pptgl9nds7dr40o7mg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=50a8d5ddeacb5a7222f9b1c7529c6f93&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6g905pptgl9nds7d2rnej1o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=749e31cbd1a00114fb350619aa37b641&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6gcg5pptgl9nds7diskec3g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b375ed3081b448be34ef63375ab20e41&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6ga05pptgl9nds7dtjrbnc8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8843f48147861c3a3868be4b7f9c8d88&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6gag5pptgl9nds7d6dftsk0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a1b512c40b0da72487cb5f6385f4873a&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831n02o1om6g9g5pptgl9nds7do5s8078?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b59bf1449db23601607c63fe038184d8&t=6ae94855

> Amazon SDE Intern已过，复盘+题目总结
> Amazon SDE实习面通常是2-3轮，每轮45-60分钟，形式基本都是15分钟LP + 30分钟技术题。
> 1. Leadership Principles (LPs)
> 这是亚麻的文化核心，重要性与技术题平起平坐。需要准备至少5-6个能够体现不同LP的故事，并用STAR法则清晰地讲出来。常见的考察点包括 Customer Obsession, Ownership, Dive Deep, Bias for Action, Learn and Be Curious。
> 	
> 2. 技术面数据结构与算法 (DSA):
> [向右R]基础 (必须滚瓜烂熟):
> Arrays & Strings: 各种操作，双指针法。
> Hash Maps & Hash Sets: 快速查找、计数、去重。
> Linked Lists: 翻转、快慢指针、合并。
> [向右R]进阶 (面试核心):
> Trees: 各种遍历 (pre-order, in-order, post-order, level-order), BST的性质和操作。
> Heaps (Priority Queues): Top K 问题，中位数问题。
> Graphs: BFS (最短路径), DFS (连通性、拓扑排序)。
> [向右R]高阶 (难题区分点):
> Dynamic Programming: 知道什么时候用DP，能写出状态转移方程。
> Trie: 字符串前缀相关问题。
> 	
> 3. 系统设计基础 (OOD)
> 实习生面试不要求设计完整的分布式系统，但会考察面向对象设计(OOD)思想。比如，让你设计一个停车场类、一个电梯系统，或者一个URL shortener的核心类结构。重点是识别出需要哪些class，每个class有哪些attributes和methods，以及它们之间的关系。
> 	
> 篇幅有限，我整理了四大技术模块，匹配亚马逊16 条领导力原则，并提供了各模块典型问题的详细解决方案与答题思路。有需要的宝(SDE)我看到都会share~
> #Amazon[话题]# #面经[话题]# #Amazon面试[话题]# #美国sde面试[话题]# #sdeintern[话题]# #美国intern[话题]# #美国秋招[话题]# #斩获offer的秘决[话题]#

### 49. 贡献一个Amazon SDE微过面经

小红书 · 帖子 · Alpha Cathy羊 · 2026年10月28日 09:16
原帖: https://www.xiaohongshu.com/explore/6ae1a10e0000000026000a3c?xsec_token=YB8k4RbxmS7nxfHUcaGPc8nKaWmvu5Vizxe4vcTd3DGog%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/spectrum/1040g34o326s0u1h9k42g5pfee2th9monka3941o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b15b937530d3fa7aeddb5f3091a84fe8&t=6ae94855 https://sns-i11.rednotecdn.com/spectrum/1040g34o326s0u1h9k43g5pfee2th9monrhjeakg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ee4095d143094c95d77892b1b9506cac&t=6ae94855 https://sns-i11.rednotecdn.com/spectrum/1040g34o326s0u1h9k4405pfee2th9monhq94lro?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=19d49b97aa9165fe9ea1ea0f90f3e60c&t=6ae94855 https://sns-i11.rednotecdn.com/spectrum/1040g34o326s0u1h9k44g5pfee2th9monfgmdpmg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=4b1b50277d7aba459b6fb4e56078f54b&t=6ae94855

> 贡献一个Amazon SDE微过面经
> 最近一位同学刚面完 Amazon SDE，趁着流程和面试内容还记得比较清楚，整理了一下面试经验，也给正在准备的同学做个参考🍀
> 	
> Amazon SDE 的面试，Coding 和 Leadership Principles（LP）都很重要。平时刷题是一方面，BQ 也得提前准备，不能等到面试前才开始整理故事
> 	
> 📌 面试流程参考
> 一般会涉及 OA、Recruiter / Technical Phone Screen，以及后续的 Virtual Onsite，具体安排会根据 team、level 和招聘批次有所不同。OA 通过后还需要根据后续通知准备下一轮
> 	
> 📌 Coding 怎么准备
> 建议优先熟悉高频题型，包括 Array、String、Hash Map、Two Pointers、Binary Search、Tree、BFS / DFS 等。除了刷题数量，更重要的是理解解题思路，能清楚解释时间复杂度和空间复杂度
> 	
> 面试时不要急着直接写代码，可以先确认题目条件，讲清楚自己的思路，再开始实现。写完之后也要检查边界情况，主动用 test case 验证代码
> 	
> 📌 BQ / LP 也要提前准备
> Amazon 很看重 Leadership Principles，建议提前整理一批真实的项目故事，尽量覆盖不同的 LP，比如 Customer Obsession、Ownership、Dive Deep、Bias for Action、Deliver Results 等
> 	
> 可以按照 STAR 结构准备：背景是什么、承担了什么任务、采取了哪些行动、最后取得什么结果。尤其要把个人贡献和具体决策讲清楚，因为面试官可能会继续追问细节
> 	
> 项目经历也别只停留在团队最终做出了什么，要能说明自己具体负责了哪些部分、遇到问题时怎么解决，以及最后带来了什么结果
> #Amazon面试[话题]# #Amazon[话题]# #美本[话题]# #美国留学[话题]# #美国实习[话题]# #留学生实习[话题]# #留学生找工作[话题]# #面经[话题]#

### 50. 最鲜Amazon 三轮VO   面经分享

小红书 · 帖子 · oavo克星 · 2025年9月23日 17:48
原帖: https://www.xiaohongshu.com/explore/68d2dd79000000001301e04c?xsec_token=YBNBYYiEwXPCaGQTdK_3FtwseKUqKzU1Qko66n_vvGJBo%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831mpjj9c3lm005q1tqtmnahd925otr78?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=046b292aecc4a9a8e194f7b5ecbd9dd3&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831mpjj9c3lm0g5q1tqtmnahd9ccglc98?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a6fb8662f74b41a26e673900b71c3217&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831mpjj9c3lm105q1tqtmnahd9udbqis0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=3d2ef9c243b7417ec4b18022f03dc1b9&t=6ae94855 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831mpjj9c3lm1g5q1tqtmnahd9qkc1gd0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=f748ab72af39db8803510ff4d34e6559&t=6ae94855

> 最鲜Amazon 三轮VO   面经分享
> Round1
> BQ：
> 1.  您为什么选择申请亚马逊这个职位？
> 2.  当团队中出现意见分歧时，您通常会如何应对和处理？
> 3.  能否分享一个您认为最能体现您技能和经验的代表性项目？
> 准备Amazon的BQ时，一定要用 STAR 模型来组织你的回答。尤其在“结果”部分，尽量用具体数据说话，比如效率提升了多少、成本降低了多少、客户投诉减少了多少，这样才能清晰展现你的影响力。每个故事最好能体现一到两个亚马逊的领导力准则，这样面试官更容易认可你的表现。
> Coding：题目要求将 K 个有序链表合并为一个新的有序链表。
> Follow up:
> 1.  如果链表数量特别多，或者每个链表本身特别长，用堆的方法有啥优缺点？还能怎么优化？
> 2.  要是不让用堆结构，还有别的解法吗？
> 整场面试顺利通过！写代码时注意堆的初始化、空链表的处理，还有别忘维护节点的 next 指针，把这些细节把握好，回答起来会更顺畅
> 	
> Round2
> 这轮是bq+ Coding，面试官是烙印，口音不是太重，过程很顺利，BQ主要围绕以下两个问题展开：
> 1.  请分享一次你主动超越本职工作要求，以满足客户需求的经历
> 2.  请描述一个你为了完成项目任务，而需要快速学习并掌握某项新技术或技能的例子
> 	
> Coding的两道题还算比较简单
> 实现一个字符串压缩函数，将连续出现的字符用该字符加上出现次数表示。例如输入 aaabbccca，输出 a3b2c3a1。
> 接着第二道题：
> 列表为 [a,b,c,a,d、b，集合为 {a.b.d}，那么最短包含子列表为 [a,d,b]
> 	
> Round3
> 题目：在一个由0和1组成的二维网格中，寻找从左上角到右下角的最短路径长度。其中0表示可通行，1表示障碍物。使用BFS算法解决，通过visited数组记录已访问位置
> 	
> Google，亚麻，TikTok都很熟悉了，最近有的是
> TikTok，databricks,Microsoft，Meta等等的vo，没轮下来都比较顺利的，没把握的T窝
> #sde找工[话题]#   #留学生求职[话题]#   #美国留学生[话题]#   #面经[话题]#   #ng找工[话题]#   #留学生找工作[话题]#   #25ng[话题]#   #北美求职[话题]#   #留学生面试[话题]#   #Amazon[话题]#  #亚麻oa[话题]#   #VO[话题]#

### 51. 【AI Research实习4/5】Amazon！面经与时间线

小红书 · 帖子 · Ye Yuan 袁野 McGill & Mila · 2026年5月3日 01:42
原帖: https://www.xiaohongshu.com/explore/69f6a81d00000000350285a4?xsec_token=YBViX11JEFZ6WZX6bfu7hHZOfUIU87rpelPHM2sRvy7cw%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831vmhqvei3m7g5na4ceu4f759ic5eprg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=bff025a433ba04584a110d70006d0067&t=6ae94859

> 【AI Research实习4/5】Amazon！面经与时间线
> 今天来详细盘点一下我拿下Amazon Applied Scientist Intern的全过程。
> 	
> 📅时间线：
> 2025.10.04｜官网投递
> 2026.01.15｜收到Online Assessment邮件
> 2026.01.19｜OA顺利通过，开始安排面试
> 2026.02.02｜连面两轮（一面 + 二面）
> 2026.02.12｜【波折出现】Recruiter通知面试表现非常好，但原定的组不太匹配。会帮我继续匹配新组
> 2026.02.27｜成功匹配到了对我很感兴趣的新组
> 2026.03.02｜与新组的Hiring Manager进行了简短的Info Call。挂了电话 10分钟内，Recruiter直接邮件发了Verbal Offer
> 2026.03.04｜收到正式Offer Letter
> 	
> 💻关于OA：
> 要求在2小时内做完两道代码题。我考的题大致：
> 1️⃣贪心算法/排序： 题目背景是关于资源分配最大化的问题。思路很简单：计算差值，排个序，优先把额度分配给差值最小的目标即可。
> 2️⃣哈希表/双指针： 是一道经典的“两数之和”的变体。难点在于题目要求找出去重后且和为Target的组合对。只要熟练使用Set来记录访问过的数字和已经配对过的组合就能轻松拿下。(AS岗位的OA挂人率其实不高，大家正常发挥即可！)
> 	
> 🗣️一轮/二轮面试：
> 面试香蕉厂，Behavioral Questions绝对是重头戏！ 他们极度看重自家的Leadership Principles。
> BQ考察点： 重点问了“如何解决与他人的冲突”、“短期高压下如何完成工作”、以及非常经典的“有没有对上级push back的经历？如何沟通？”。一定要用STAR法则 提前准备好故事库！
> 技术问题： 主要考察过往科研经历的深度。一面面试官和我深入探讨了我之前做过的黑盒优化以及贝叶斯优化的硬核内容。二面侧重ML基础概念。比如解释Temperature Scaling的作用、探讨不同的Decoding策略等。这些问题相对基础，以至于面试官最后都笑了，说这些肯定太简单了哈哈。
> 	
> 💰薪资构成：
> 固定月薪 + 固定的Relocation Stipend。
> 	
> #北美求职[话题]# #亚马逊实习[话题]# #Amazon面经[话题]# #机器学习[话题]# #大厂实习[话题]# #大模型[话题]# #LeetCode[话题]#

### 52. 10.25 最新亚麻 coding&ai coding分享~

小红书 · 帖子 · oavo秒杀者 · 2026年10月25日 13:19
原帖: https://www.xiaohongshu.com/explore/6ade01d2000000002c01abf8?xsec_token=YBhlJpqINwhxad7mZz6_l8ZZSmgAScYYwlpCeCRwgAAjc%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326ofsb3slg705qe0r2hctb22n1ddob0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=6595b4e300250d04f22b1a0e5e034071&t=6ae94859 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0326ofsb4kl04g5qe0r2hctb2209qdg8o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=0bc9921eab3d4503c4a7d28a761f5507&t=6ae94859 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0326ofsb4kl0605qe0r2hctb225b5algg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=e4a7ab9722d05866445d5df279ab7f14&t=6ae94859 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0326ofsb4kl06g5qe0r2hctb22obnqlo8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=374e85f567fa15f13b0adff760a70f08&t=6ae94859 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k8326ofsb3slg6g5qe0r2hctb22haoj74g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=20acacf4c0710ce4cd6643e796ef4e8e&t=6ae94859

> 10.25 最新亚麻 coding&ai coding分享~
> 再分享一套amazon oa哈，从今年二月份到现在amazon开始用ai coding作为ng，sde2，以及intern的常规考题，近期做了非常多了，依旧还是一道algorithm，一道ai coding（ai不好用，不会输出解决方案，偶尔还会提供错误思路），以及N道选择题，选择题全部围绕亚马逊领导准则来选就行。所有环节全部独立记时，提交完一个part才可以开始下一个part。
> oavo都可以support~
> 下面介绍两道coding的思路
> Q1思路一：先多源八方向 BFS 求每个格子到旧配送中心的距离，再枚举每个 0 作为新中心并扫描全图。
> Q1 思路二：多源 BFS 后二分答案 d，将旧距离大于 d 的格子视为必须由新中心覆盖；求这些格子的可选区域交集，再判断交集中是否存在 0。
> Q2 思路：这题依旧是修复movies的题，首先我们需要先确认接口路由和视图函数是否正确对应，再确认电影、评分、观看状态等字段名称和类型。最后沿着代码中的数据流逐步排查条件判断、推荐筛选、排序和返回结果，发现判断条件写反等等5-6个少写或者故意写错的bug。
> #oa[话题]# #amazon[话题]#

### 53. Amazon面试26ng新鲜出炉

小红书 · 帖子 · 吃香蕉不吐葡萄皮的樱桃小丸子 · 2026年7月20日 14:04
原帖: https://www.xiaohongshu.com/explore/6a5e2adf000000000f032746?xsec_token=YBpsE1KBHhx1m3TTef1yAfqPeTP-fQ9j_Nmm_OBopp9VY%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0322rktt8o70005qgfoom0g801a0qc3f8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1bd11c297bc0ccda4f45e3fb655d6816&t=6ae9485a https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0322rktt8o700g5qgfoom0g801bs3r4j8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=adc5ef5629f05785d43e5b2df103877d&t=6ae9485a https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0322rktt8o70105qgfoom0g801b55u5d0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=0d7485e09ea5802d7e8168b97a3aeb1b&t=6ae9485a

> Amazon面试26ng新鲜出炉
> 分享一下我最近这次面试，总共四轮，强度不小，但面完感觉挺值的。#北美求职[话题]# #美国留学生求职[话题]# #sde找工[话题]##Amazon面试[话题]# #亚麻面经[话题]##面试辅导[话题]#

### 54. 亚麻aicoding OA，别来这傻瓜题了😴

小红书 · 帖子 · oa vo辅助 · 2026年8月3日 17:10
原帖: https://www.xiaohongshu.com/explore/6a70cb6b000000002403edcb?xsec_token=YBqE0jNIhjVnb13kjqE3TY0hoMJzIlTQc5iA-4vhM0q4w%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0323dqroamna0g5npv44q09781rounboo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a0a6b23271169abd57773459610b736b&t=6ae9487d

> 亚麻aicoding OA，别来这傻瓜题了😴
> 今天上午aicoding又是这个修复接口题，碰到好几次了
> 感觉题库都刷完了[笑哭R][笑哭R]十几场都是一次过全AC
> 稳稳进面
> 	
> 思路
> 第一题，按出价从高到低分配库存，出价相同的话就按先来后到的顺序，每个人最多拿一个，我们先按题目要求来排个序，接着双指针模拟就行了，标记一下过程中遍历到的所有的人，最后把所有没有没有遍历到的加到答案里就行
> 	
> 第二题，要你修 follow notification adminmovie 这三个的一些接口，从前往后来，先修 follow 的关注和取消关注，加上那几个校验然后还有 save 保存就好了，再修 notification 里面查询未读通知数量，最后是 adminmovie，发现没有生成通知，也是对应补上就行
> 	
> 各大厂OA VO都可以问
> OA稳稳一次过，VO都会提前Mock
> 没把握的可support
> #留学生求职[话题]# #亚麻笔试[话题]# #加拿大求职[话题]# #Amazon[话题]# #oa[话题]# #ng找工[话题]# #北美求职[话题]# #亚麻面试[话题]#

### 55. 亚麻OA，aicoding这么多场都是这么pass的

小红书 · 帖子 · OA超人 · 2026年6月28日 16:09
原帖: https://www.xiaohongshu.com/explore/6a41474b0000000006033980?xsec_token=YBkUVqk0BGUFeyvM1EvFIPFa__5yR5VReW14uKL_zlkx0%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0321ve672b7u5g5q1k66qnalf3sl0ifug?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=c5fe257d3f9f369f7c61a55c3c76dbe5&t=6ae9487c https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0321ve674kno6g5q1k66qnalf38vuvjso?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=01373fc2c20f48158f724736f0d01216&t=6ae9487c

> 亚麻OA，aicoding这么多场都是这么pass的
> 今日份最新亚麻OA，ng sde1
> 一道coding一道aicoding
> 做很多了非常熟练，半个小时就搞定了
> 可以#oa辅助[话题]# #vo辅助[话题]# ，搞不定的来
> 	
> 第一题，先按 bid 降序，相同按 timestamp 升序，再按题意来模拟就好了，如果库存不够的时候就只需要模拟第一轮就行，因为题目只问一个都没拿到的人是哪些，并且还需要排序后返回
> 	
> 第二题，要你修复 POST /api/issues，要能创建对应的 issue/sub-issue，并按要求返回对应状态，我们 runtest 再看哪里有问题是需要修的，发现有 controller 还有 service，还有生成 identifier 的，还有返回字段的 DTO 也要修，再补齐 400/401/404 的异常处理就好
> 	
> 北美各公司都做的很多
> Amazon  TikTok  Meta  Google  stripe  Uber
> #留学生求职[话题]# #北美求职[话题]# #美国留学生[话题]# #留学生找工作[话题]# #亚麻OA测试[话题]# #亚麻oa[话题]# #亚马逊面试[话题]#

### 56. 9.2亚麻Amazon sde 26ng aicoding OA

小红书 · 帖子 · 昨日下雨 · 2026年9月3日 15:13
原帖: https://www.xiaohongshu.com/explore/6a998e9a000000002603b778?xsec_token=YBGt1E4aLzYtgeD3CMUPSCwVtUxR3_cBCTH3WrX-NuuhM%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g008324lgnp1s0oag5q7tqh2toaahj09dadg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=278f431231cde6a21ea8677ef2ce783f&t=6ae9487c https://sns-i11.rednotecdn.com/1040g008324lgnp1s0obg5q7tqh2toaahjult0n0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=4db206a8ca97254e713a3625931f992c&t=6ae9487c

> 9.2亚麻Amazon sde 26ng aicoding OA
> 还是先上思路，可以辅助 OA和VO
> 	
> 第一题先按 bid 从高到低 分组处理，同一 bid 内按 timestamp 从早到晚 排。
> 如果库存够满足这一整组，就全部分完继续下一组；如果不够，就只看这一组：round-robin 第一轮会按时间顺序每人先拿 1 个，所以前 inventory 个客户至少拿到过商品，后面的以及更低 bid 的客户都拿不到。
> 然后把从未拿到商品的 customerId 排序返回。
> 	
> 第二题AIcoding用户关注演员时把关系真正存到 Follow，取消关注时删除并处理不存在的情况。电影从 upcoming 发布时，遍历 movie.stars，找到关注这些演员的用户并为他们创建通知。未读数量只统计当前用户的 is_read=False 通知，查看后再标记为已读。
> 	
> 北美OA VO辅助#留学生求职[话题]# #亚麻[话题]# #Amazon[话题]# #amazon[话题]# #亚马逊[话题]# #美国留学生[话题]# #留学生找工作[话题]# #北美求职[话题]#

### 57. 亚麻oa 两道简单粗暴题

小红书 · 帖子 · Offer Hunter · 2026年8月16日 15:48
原帖: https://www.xiaohongshu.com/explore/6a81dbdf000000003501410c?xsec_token=YBsnv4L-F2x0YTqvvJGT-4J-AYosvCwgS_BlGeY7aDu5M%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0323ug7ohkga6g5qh2m4r0g300np9ohb0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=cca2ec3bbc588f02c7275e32bec73265&t=6ae9487c https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0323ug7ong7u605qh2m4r0g300lrlrf7o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=22f2348ab3ed8ae7bf3499ecb8938c19&t=6ae9487c

> 亚麻oa 两道简单粗暴题
> OA分享两道题。
> 	
> 第一题：按出价从高到低，同价按时间先后轮询分。按出价分组处理，库存够整组全过，不够才看这组谁至少拿1件，最后返回啥也没拿到的客户。
> 	
> 第二题：评论接口，新增POST编辑PUT。新增校验内容绑用户，编辑先查存在再验权限，改完返回更新后的comment。
> Meta｜Amazon｜Google｜TikTok｜Uber｜Stripe｜Microsoft
> 这些公司OA都比较熟，搞不定的可以问问
> #北美求职[话题]# #optiver[话题]# #量化实习[话题]# #亚麻oa[话题]# #亚麻aicoding[话题]# #Amazon[话题]# #OA分享[话题]# #

### 58. 亚麻 26intern OA 新题

小红书 · 帖子 · VO辅助了吗 · 2025年11月17日 23:22
原帖: https://www.xiaohongshu.com/explore/691bae52000000001b02287d?xsec_token=YBI6_8xzxsK3kq8HDOOsd1FHvZIHBxZtm2Oqfgn59FUe4%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831p0n41iq2s005q6b6ciod3ejfhto0bo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=463b58caa828c68f0b044b8fb4386855&t=6ae9487c https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831p0n41iq2s0g5q6b6ciod3ejmt75n78?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=283b3bc3cdccc26b02997922c6863ac5&t=6ae9487c https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831p0n41iq2s105q6b6ciod3ej5hin4uo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=aaa1dac09a7c347140c3152266922c6b&t=6ae9487c https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k831p0n41iq2s1g5q6b6ciod3ejvp9o8q0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=beea8131ca53af8619418cfa81bb4682&t=6ae9487c

> 亚麻 26intern OA 新题
> 看到了很多笔记讨论的都是那几道重复的题，所以在这里分享两道新题。
> 	
> 还是老样子在hackerrank完成，开始要拍照，后面全程不用共享屏幕/开摄像头。有hidden test case，会卡时间复杂度。语言任选。有些情况下题目会说的模棱两可，需要看test case才能搞懂一些细节要求。纯靠gpt大概率拿不下全部test case。
> 	
> 1. Amazon Fresh Multi-Warehouse Stockout Prediction：每个 warehouse 拥有自己的 hourly demand forecast、initial stock，以及不同的 inter-warehouse transfer delay。题目要求判断：某仓的某商品是否能通过 timely cross-warehouse replenishment 避免 stock-out；若能输出 minimum transfer amount，若不能返回 earliest stock-out time。解题需要结合 depletion time estimation、reachable warehouse filtering、以及基于 surplus-based max-heap 的 optimal allocation
> 	
> 2. Amazon Music Streaming Ad Interval Merge with Priority：在Amazon Music 广告系统中，每个 ad request 包含时间区间与 priority，高优先级广告必须 override 低优先级广告的冲突区域。系统需要在 streaming 模式下持续接收新区间，并维护一条 conflict-free、priority-correct 的 final timeline。解题需要在 interval tree 或 TreeMap 中高效查询 overlapping intervals，并对旧区间进行 split、truncate 或 replace，从而保持整条 timeline 的 correctness。
> 	
> 「SDE 袋面 没人比我更靠谱」
> 	
> #北美intern[话题]# #亚麻oa[话题]# #amazon面经[话题]#

### 59. 亚麻OA coding 能挂吗

小红书 · 帖子 · Offer Hunter · 2026年9月9日 21:28
原帖: https://www.xiaohongshu.com/explore/6aa1cf890000000029018adc?xsec_token=YB5USyjNJoRG5lO6QZew33QaxANCxQKq_0Sf_Qi240owc%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0324tmhun8ju605qh2m4r0g3007t4pln8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1df1781d16babaea3696444a4d58234f&t=6ae9487d

> 亚麻OA coding 能挂吗
> 很多人以为亚麻OA就两道coding，其实分三部分
> 1️⃣ Coding 70-90min，两题
> 2️⃣ Work Simulation 25min，模拟干活
> 3️⃣ Work Style 10min，性格测试
> 	
> coding过了但挂后面两块的大有人在，别栽坑里。
> 	
> 今年高频题就这几类
> 	
> · 贪心+排序，主备配对、reward最大化这类，排完序直接匹配
> · 字符串前缀分割，前缀和+剪枝
> · 数组和hash基础题，看着简单但边界容易漏
> · AI Coding开始冒头了，部分岗要你在工程环境里用AI修bug补接口
> 	
> 搞不定的都可以辅助 亚麻tt stripe 高盛这些都做很多了 oa和vo都可以support直通
> 	
> #Amazon[话题]# #亚麻OA[话题]# #北美求职[话题]# #留学生找工作[话题]# #amazon面试[话题]# #26ng[话题]# #27summer[话题]#

### 60. 5.13亚麻26ng oa ai coding新面经

小红书 · 帖子 · USACodingOAVO · 2026年5月14日 17:57
原帖: https://www.xiaohongshu.com/explore/6a05a9210000000007011a7f?xsec_token=YBqbIQ90Wd0ab_vQpd6bdhoEJkGcOi6JiI9ZJk2xkw43g%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k832056n7b13qdg5q4tgdmmahogcr5ec50?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ff0dc5ca65ffb7873b29d8c5304fe5e6&t=6ae9487d https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k032056n7c8ii6g5q4tgdmmahogjdueu00?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=42492180df7631d910e37a28350832ca&t=6ae9487d

> 5.13亚麻26ng oa ai coding新面经
> 求个点赞评论转发收藏关注。
> 	
> 今天遇到几个ai coding题，经典的一个分享下，电影应用场景题:
> 	
> MovieDB是一款电影应用，支持浏览电影、评分、写影评、搜索电影。后端搜索功能存在 Bug，导致用户无法正常检索内容。
> 核心问题 Issue
> 基础搜索存在 3 个严重缺陷：
> 1.大小写敏感：区分大小写匹配（搜avengers和Avengers结果不同）
> 2.只支持精确匹配：必须输入完整电影标题才能搜到，不支持模糊 / 部分匹配
> 3.忽略搜索过滤器：下拉框选项，All全部、Title仅电影名、Celebs仅演员完全不生效，永远只搜索电影标题
> 	
> 辅助oa时解题总结：这三个3个Bug 一一对应修复：大小写不敏感、模糊匹配、搜索类型分支
> 用数据库原生模糊查询，效率最高，是亚麻标准解法。严格按前端下拉框的 3 种类型做逻辑分支，修复过滤器失效，代码简洁可扩展，预留高级搜索优化空间。
> 	
> 最近约26 ng 亚麻vo的也多起来了，oa有收到邮件的尽快完成，快速推进流程今年大概率组招，先到先得了。
> 	
> #亚麻oa[话题]# #amazonoa[话题]# #aicoding[话题]# #vo[话题]# #亚麻sde[话题]# #uiuc[话题]# #康奈尔[话题]# #湾区找工[话题]# #西雅图找工[话题]# #Amazon面试[话题]#

### 61. 9.5刚刚结束 亚麻27intern research OA

小红书 · 帖子 · oa vo辅助来Offer · 2026年9月5日 14:07
原帖: https://www.xiaohongshu.com/explore/6a9c22060000000012002a9a?xsec_token=YBf0YvS6KbsjUIEmZCKeIJrIUMmMroBgPUuyqrWaQzxgg%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0324o59mt70s105qh467j0gc03ilcs7n8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=a044efabe03aa3a5419d36783fc0735e&t=6ae94880 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k0324o59mt70s1g5qh467j0gc03bj37nd8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=358debfa07b567b92ee9ecc0cb697723&t=6ae94880

> 9.5刚刚结束 亚麻27intern research OA
> 就两个普通编程，随便搞搞就能A，亚麻ng aicoding也是经常做，全部整整齐齐AC
> 讲下两题思路
> 第一题：先用哈希表统计每个字符出现次数，再从左到右遍历字符串，第一个出现次数为 1 的字符位置就是答案。没有则返回 -1。
> 第二题：遍历数组，用 seen 记录出现过的数。对当前数 x，检查 target - x 是否在 seen 中；如果在，就将排序后的数对加入 pairs 集合去重，最后返回集合大小。
> #亚麻[话题]# #27intern[话题]# #research[话题]# #Amazonoa[话题]# #北美求职[话题]# #美国留学生求职[话题]# #amazon面试[话题]#

### 62. 热乎乎的亚麻OA来了，不客气

小红书 · 帖子 · Alan · 2025年9月3日 15:45
原帖: https://www.xiaohongshu.com/explore/68b86280000000001b030a3f?xsec_token=YBQiID7qX5zi_8PwaI8q9PexuqBRupW2RtMXYw8fADIZs%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g00831luh3khl5m505pbp7a3o5qc186cucp0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=372451bdc7c326be65183793fe4db9b0&t=6ae94880 https://sns-i11.rednotecdn.com/1040g00831luh3khl5m0g5pbp7a3o5qc1ntlhek0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=75f36ed8125cd5406de92f244d89b4a0&t=6ae94880 https://sns-i11.rednotecdn.com/1040g2sg31luh3khl5mdg5pbp7a3o5qc18jd9lq8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=7d8a088825fd3491eb7978b36e2dae74&t=6ae94880 https://sns-i11.rednotecdn.com/1040g00831luh3khl5m205pbp7a3o5qc14gdu980?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=218a4a0170fb2b71dde79c74ec580327&t=6ae94880 https://sns-i11.rednotecdn.com/1040g00831luh3khl5m305pbp7a3o5qc1k49f0rg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=5dd1191a2fa617c9c3a5e1cccf2f63c0&t=6ae94880 https://sns-i11.rednotecdn.com/1040g00831luh3khl5m405pbp7a3o5qc1v3m9gk0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=78f54fb0706bbc3f682a209fcf15866e&t=6ae94880 https://sns-i11.rednotecdn.com/1040g00831luh3khl5m2g5pbp7a3o5qc190lskv8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=36be63fd180facc7c1ec5bc01eca427c&t=6ae94880 https://sns-i11.rednotecdn.com/1040g00831luh3khl5m4g5pbp7a3o5qc1r3kdi38?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b445396858582f3f61e9aa366ee69387&t=6ae94880

> 热乎乎的亚麻OA来了，不客气
> 9月🇺🇸亚麻又在开始批量发oa了，Coding+Work Simulation +Workstyles Assessments (two parts)，相当于把以前不同轮次的OA整合在了一起！oa coding部分更新的高频题汇总了，还是70分钟2题。
> 好多友友对4个小时超长的work simulation比较懵，所以把work simulation的大部分题目截图整理了下，至少有80%题是高频出现过的。
> 	
> 顺便汇总了下近几个月的整套亚麻oa题目（coding+work simulation+leadership）多刷，掌握基本逻辑，遇到原题的可能性很大！
> 🙌🏻【OA】直接拿~~
> 	
> #amazon面试分享[话题]# #OA[话题]# #留学生实习[话题]# #ng[话题]# #美国找工作[话题]#

### 63. 救一下还没做亚麻OA的NG（附题目汇总

小红书 · 帖子 · ItsAnnie · 2026年1月14日 12:21
原帖: https://www.xiaohongshu.com/explore/69675d4a0000000022020293?xsec_token=YBCJe61LMcW_9JNaotpqsj9ybvqi1kAVpBKvaXFwG-U8c%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031rakau687g6g5qacrh4sl55nihevnm8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=feedac6735f32b11931aa41dedfe261f&t=6ae94881 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031rakauguno6g5qacrh4sl55njqvnah8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1772c014fd3b0086bc1eb012be53a47d&t=6ae94881 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031rakauguno3g5qacrh4sl55nt04ek20?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=34f42ffd52f073be481813aa55eb76b4&t=6ae94881 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031rakauguno205qacrh4sl55nrelqoko?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=69ec37eaabbeb9474a0aba1901f2e218&t=6ae94881 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031rakauguno405qacrh4sl55nli3omco?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=32c389798c3285378170dfaa61a79b52&t=6ae94881 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031rakauguno5g5qacrh4sl55n48pbreg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=ed1a20ed988f4f30b3a66528e7efd1b8&t=6ae94881 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031rakauguno605qacrh4sl55n6quq4mo?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=caed01a6b8fc52c5cdcf39b2ab9681a7&t=6ae94881

> 救一下还没做亚麻OA的NG（附题目汇总
> Amazon 26 sde OA（NG/intern）题目解答步骤和整理的题目合集放在pis上了，再来说几个大家经常踩过的坑，希望能帮你避雷：
> 	
> 1️⃣不重视Behavioral：觉得技术好就行，结果被面试官问得哑口无言。后果就是，即使你coding满分，面试官也会因为觉得你无法合作而把你拒掉。
> 	
> 2️⃣Coding时安静如鸡：自己一个人埋头苦干，面试官根本不知道你在想什么，还以为你卡住了。这在OA中体现为注释写的太少，让人无法理解你的代码逻辑。
> 	
> 3️⃣忽略Edge Cases：代码写完了，一跑就崩，因为没考虑到输入为空、为null、或者数组只有一个元素等边界条件。一定要预留出5-10分钟，专门用来写test cases。
> 	
> 4️⃣时间分配不均：在一道题上卡太久，导致第二道题没时间做。建议你先花2-3分钟，把两道题都读一遍，然后从你更有把握的那道题开始做。
> 	
> 📥汇总了下近3个月的整套亚麻oa题目（coding+work simulation+leadership）多刷，掌握基本逻辑，遇到原题的可能性很大！
> 	
> dm🙌🏻【OA】直接拿~
> #Amazon[话题]# #OA[话题]# #面经[话题]# #Amazon面试[话题]# #美国留学生[话题]# #留学生找工作[话题]# #sde[话题]# #sde实习[话题]#

### 64. 亚麻oa 编程部分是这样

小红书 · 帖子 · 墨染星辰 · 2026年10月21日 08:04
原帖: https://www.xiaohongshu.com/explore/6ad87202000000002a0112b8?xsec_token=YBUspXDBvJdHNL72fu8oxqph3nyXe5doLPcxMqnP6g_oE%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg326j24vh8kqa05qdvqnpsjhje2kubl80?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=e8af76ad069b5cf992be8f0096ef7c89&t=6ae94881

> 亚麻oa 编程部分是这样
> 10月做了几套亚麻oa 还可以加点度度太一般了 分享下思路
> 第一题
> 先排序：出价降序，同价按时间升序，同价分组处理。库存够整组就全中；不够就按轮询规则，前 min(库存, 组人数) 人各拿 1 个，其余出局。最后把没中标的人 ID 排序返回。
> 第二题
> 创建 Issue。校验 title、teamId 和 team 存在；parentIssue 有就关联，assignee 查不到就置 None。编号按 team 内 issue 数生成 TEAM_KEY-序号，to_dict() 返回。错误分四类：未登录、缺标题、team 不存在、父 issue 不存在。
> 亚麻 Oracle Tesla tiktok stripe optiver OA VO很熟悉没把握的甩过来咯
> #Amazon[话题]# #AmazonOA[话题]##亚麻oa[话题]##北美求职[话题]##sde找工[话题]# #26ng[话题]##美国留学生[话题]##留学生找工作[话题]#

### 65. Amazon面试微过，我算是见识到难度了

小红书 · 帖子 · Keira in AU · 2024年12月24日 10:20
原帖: https://www.xiaohongshu.com/explore/676a7112000000000800e3e5?xsec_token=YByfQlsw9JyOBdcBZ3U3gl9B0QN2r_6g7N2L2PFpOCk24%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g2sg31bpkhg80h0dg5ph23711ok6eia1t4f0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=70c67739013e8132be033d98b002a3ec&t=6ae948a2 https://sns-i11.rednotecdn.com/1040g2sg31bpkhg80h0d05ph23711ok6efag2oeg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=0f30db008aa56081c0e621eb76e6a081&t=6ae948a2 https://sns-i11.rednotecdn.com/1040g2sg31bpkhg80h0cg5ph23711ok6e580fdr8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=209bd327cd82b83af55b288a56132d99&t=6ae948a2 https://sns-i11.rednotecdn.com/1040g2sg31bpkhg80h0c05ph23711ok6en2affl8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b0ac95e11bf62321f6628ba8c0af85f7&t=6ae948a2 https://sns-i11.rednotecdn.com/1040g2sg31bpkhg80h0bg5ph23711ok6esf63tag?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=e7d81db613e573bda97330a6305061f1&t=6ae948a2 https://sns-i11.rednotecdn.com/1040g2sg31bpkhg80h0905ph23711ok6evknd4r8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b435b34ae028fac15fff584423d27a98&t=6ae948a2

> Amazon面试微过，我算是见识到难度了
> 给想要去Amazon的友友，稍微整理了一下vo经验：
> 👉第1轮： 国人小哥哥
> BQ 30分钟 + lc125 + lc409
> 题目是很简单，但是很注重交流，没讲请出为什麽要用dfs + memo或DP的优劣点之前不让我写code
> ·
> 👉第2轮：Bar raiser 隔壁data science组 SDM
> BQ 25分钟, 力扣1152
> ·
> 👉第3轮：印度本组manager
> BQ:25分钟
> SD 设计一个least recent play song list
> user会一直在点歌, 听歌,要实时的返回最近听过的20首歌
> 👉第4轮：韩国小哥哥
> BQ 25分钟
> input:
> 给一串 wordlist 比如 cats,csat, tsac, in, the, bat, tab
> 再给你一个sentence list : [cats, in, the], [bat in csat]
> 要求你返回anagram 的 product frequency
> ……
> 总而言之，准备亚麻Amazon蕞重要的还是BQ，🙋我这整理了一份针对各个原则Amazon会提出的面试题合集，里面有详细的回答思路模版，以及面试准备技巧！友友们可【BQ】
> #面经[话题]# #Amazon[话题]# #amazon面试[话题]# #澳洲求职[话题]# #澳洲留学生[话题]# #data[话题]# #面试[话题]# #澳洲找工[话题]##留学生找工作[话题]# #澳洲data[话题]#

### 66. 1.27 Amazon VO 挂经

小红书 · 帖子 · 火星来的黑煤球Lynn · 2026年1月30日 00:08
原帖: https://www.xiaohongshu.com/explore/697bf675000000002202ed36?xsec_token=YBkfFl9NCjimx6LZtmDZBaxYqMFghc-Nvpsi0OM7arl7I%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031runo74v32805n1imunhnva0fafmkj8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=e75fcc8f3dc79469b7b8491dda9b04fd&t=6ae948a3 https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031runo74v327g5n1imunhnva0eaa20n0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=fd4b4b17dfbd5a0df6c408cbefe1e016&t=6ae948a3

> 1.27 Amazon VO 挂经
> 纪念我的第一个大厂面经：
> TL:
> 1.4 投递
> 1.5 SDE I intern OA
> 1.8 OA 完成
> 1.13 VO survey
> 1.14 VO date confirm
> 1.27 VO
> 1.29 Reject
> 	
> VO 两轮，每轮1小时，都是aws security 组的，一个是SDE， 一个是SDE manager, 两个白人都在amazon 呆了10多年。
> 	
> VO每轮形式一样
> 2BQ + follow up
> 1coding
> 	
> BQ 大部分是常规亚麻LP， challenge project，failure project, project within tight ddl, 还有一些细节follow up 唯一没准备到的是问了我如何用gen AI 解决问题。 BQ这部分和面试官聊的还挺好。
> 	
> Coding 方面就是一个大凉凉。希望今年找amazon 实习的朋友注意一下，不要只刷leetcode， 关注一下OOD 和工程题。我被考了2道他们自己编的偏ood 的工程题，和leetcode 完全没关系， 他们会更看重基础算法和数据结构在项目中的应用（感觉有点像stripe 的题）
> 	
> 我面到的两道题大意看图2
> 	
> 第一道题就给了25分钟不到，第二道题给了30分钟。题干都比较长，阅读起来需要一些时间。我这两道题代码都没写几行，说完high level idea 就没时间了，所以面完之后就感觉不是很妙，哪怕我和面试官聊的都还挺好的（我能感觉到他们在努力给hint ，但是我真不熟悉这种题型，聊的好估计也是看我要挂给我提供点情绪价值[失望R]
> 	
> 准备面试的这段时间，我几乎每天都在跟学习搭子互相讲题练思路，也收到了非常多的帮助。面试前一周好几位在职sde帮我mock，每一位都在努力帮我发现问题，还有很多在亚麻工作过的学姐学长给我提供面经。西雅图前段时间天气那么好，我都没时间出去走，睁眼就是leetcode，洗澡时还在练bq，所以收到这个结果其实真的还蛮失落的。
> 	
> 不过还是要安慰自己，有面试比没有面试好，继续努力。面试官们可以拒绝我无数次，我要的就是那一次成功的offer。
> 	
> 北美留学生找工作好难，看到这个帖子的朋友，希望你们都能考到leetcode原题🙏
> 	
> #北美[话题]# #北美求职[话题]# #sde[话题]# #转码日记[话题]# #amazon面试[话题]#

### 67. 两轮亚麻vo经验（已挂）

小红书 · 帖子 · 尊嘟假嘟54 · 2026年4月19日 02:29
原帖: https://www.xiaohongshu.com/explore/69e43e0600000000210072f1?xsec_token=YBIu7-OXGr36zwzgYL5KtmM5Ase9UyiJGleJinDF8LIQc%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/1040g00831v4iq07jhu0048msaeh5qvt6ej9vo8o?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=44a3e171597c580c0269e3ce9a4a61fd&t=6ae948a4 https://sns-i11.rednotecdn.com/1040g00831v4iq07jhu0g48msaeh5qvt6r46dl8g?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=cb5e3d7695cd92939eb7a1568b35235f&t=6ae948a4 https://sns-i11.rednotecdn.com/1040g00831v4iq07jhu1048msaeh5qvt6s6cjje0?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=8009224ab4ef74759b682442df25dbe5&t=6ae948a4 https://sns-i11.rednotecdn.com/1040g00831v4iq07jhu1g48msaeh5qvt6tedenkg?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=b93c907f2e621928ee2efb203725a8ee&t=6ae948a4 https://sns-i11.rednotecdn.com/1040g00831v4iq07jhu2048msaeh5qvt6eo8hc68?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=1cf35ab453f3f9573e87e1cbbb4525ed&t=6ae948a4

> 两轮亚麻vo经验（已挂）
> 本人的两轮亚麻intern vo经验，希望给准备面试的朋友们一些些经验，也欢迎已经面过的朋友帮我看看我这过程，有希望通过面试吗[哭惹R][哭惹R]
> 	
> 更新：周一收到了拒信，不知道是为什么哎[叹气R]是没hc了还是我单纯没面过呢[哭惹R][哭惹R]
> 	
> #转码[话题]# #互联网大厂[话题]# #美国[话题]# #留学生[话题]# #找工作[话题]# #offer[话题]# #留学生求职[话题]# #实习[话题]# #焦虑[话题]# #紧张[话题]#

### 68. 亚麻sde intern offer timeline +面经

小红书 · 帖子 · KeeevinW · 2026年5月6日 08:49
原帖: https://www.xiaohongshu.com/explore/69fb0081000000001e00dadd?xsec_token=YBm771UhpR3gtiXlPp5bYhLkjm0MWy6_flW91DqdyExU0%3D&xsec_source=pc_search
图片: https://sns-i11.rednotecdn.com/notes_pre_post/1040g3k031vqnmfs3ig0g5o1aiq908rh254ri2p8?imageView2/2/w/5000/h/5000/format/webp/q/90&ap=1&sc=ORIGINAL&sign=043626992fc2059fe29e3a6631150be5&t=6ae948a4

> 亚麻sde intern offer timeline +面经
> 从4.1收到面邀之后看了很多面经，对面试准备有很大帮助，所以拿到offer之后来贡献tl（没想到我也能写下这篇）[黄金薯R]
> 	
> 去年十一月投递的，三月初收到oa
> 4.1 收到onsite面邀
> 4.20 seattle onsite面试
> 4.22 收到感谢邮件说通过面试但是原组没hc了，重新team match
> 4.28 match到一个组，约hm evaluation call
> 5.1 hm面
> 5.5 offer
> 	
> 三轮面试都是老印
> 	
> 第一轮老印人挺e的应该就是hm，面试前还跟我聊了几分钟，问了一些常规bq（不按顺序，想到啥写啥）tight ddl，解决bug，如何使用ai（followup 如何减少ai幻觉）。
> 	
> coding给的感觉是他们组自己设计的题目，根据最近的一千个订单判断新收到的这个订单是不是来自abuse user，感觉就是lc easy的难度（主要是做之前该问的东西问清楚
> 	
> 第二轮老印明显更i，是一个applied scientist，有一个远程影子面试官（shadow）。问了fail+ gain trust的经历（答得不好），提升现有系统的经历，学习新东西的经历，总体来说他问的有点乱，我答的也有点乱。
> 	
> coding给的也应该是不在lc上的题目（非ood），给一个乱序的time stamp和一个max gap，两个time stamp都在max gap内就算做一个interval，返回所有的interval。也很简单，但是shadow问我还能怎么优化没回答上来（但应该我写的已经是最优解了
> 	
> 第三轮hm面就是我后来的mgr，问了我为什么转学，现在在上哪些cs课，最喜欢哪门，然后问我现在在的一家startup的商业逻辑（就是纯聊天），以及经典genai的问题，然后我反问了三个问题，四十分钟就结束了。他说到后面越来越面无表情我还以为无了[捂脸R]可惜我面之前还看了好久准备的bq一个也没用上
> 	
> 现在就想到这么多，想起其他的再补充。希望对未来在准备面试的朋友有帮助
> 	
> 总的来说能从三位老印手中活下来也没遇到特别难的问题非常幸运（华人们还需努力啊！），有暑假在西雅图的朋友欢迎dd[派对R]
> 	
> #sde面试[话题]# #amazon[话题]# #亚马逊[话题]# #亚马逊实习[话题]#

### 69. Amazon SDE OA 2026, looking for recent experiences.

Reddit · 帖子 · Additional_Guess_981 · 2026年10月3日 17:19
原帖: https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/

> Amazon SDE OA 2026, looking for recent experiences.
> Hi everyone! I recently received an Amazon SDE Online Assessment invitation and I'm planning to take it soon.
> 
> It has the new format:
> 
> 100 min Coding Challenge (1 DSA + 1 AI-assisted repository task)
> 45 min Work Simulation
> 6 min Work Style Survey
> 
> 
> For anyone who has taken the Amazon SDE OA recently in 2026, I'd really appreciate some insight:
> 
> 
> 1. How difficult was the DSA question — Easy/Medium/Hard or somewhere in between?
> 2. Which DSA topics/patterns would you recommend prioritizing?
> 3. How was the AI-assisted repository task? Was it mainly debugging/understanding an existing codebase or implementing new functionality?
> 4. Which language/framework options did you get for the repository task?
> 5. What was the Work Simulation like, and is there anything useful to prepare beforehand?
> 
> Thanks!

### 70. Amazon SDE OA 2026 – Advice from candidates who cleared OA and got interviews/offers?

Reddit · 帖子 · AdJust206 · 2026年6月19日 21:23
原帖: https://www.reddit.com/r/leetcode/comments/1uae6fp/amazon_sde_oa_2026_advice_from_candidates_who/

> Amazon SDE OA 2026 – Advice from candidates who cleared OA and got interviews/offers?
> Hi everyone,
> 
> I received the Amazon SDE OA (new format) and will be taking it on June 21.
> 
> I previously took an Amazon OA where I cleared the coding section, but still didn't move forward. I'd love to hear from people who successfully cleared the OA and received interviews or offers.
> 
> A few questions:
> 
> * How difficult were the coding questions compared to LeetCode?
> * How important are the Work Simulation and Work Style Assessments?
> * What is the repository-based question actually like?
> * What do successful candidates do differently beyond just passing test cases?
> 
> Any tips or lessons learned would be greatly appreciated.
> 
> Thanks!

### 71. Amazon SDE 2026 OA — Passed all DSA tests but only 1 AI coding test. Anyone get an interview? [Job ID: 3177934]

Reddit · 帖子 · Middle-Bad-4442 · 2026年10月26日 13:41
原帖: https://www.reddit.com/r/amazonsdeprep/comments/1xfx4y4/amazon_sde_2026_oa_passed_all_dsa_tests_but_only/

> Amazon SDE 2026 OA — Passed all DSA tests but only 1 AI coding test. Anyone get an interview? [Job ID: 3177934]
> Hey everyone,
> 
> I completed my Amazon SDE 2026 Online Assessment on October 24.
> 
> My performance:  
> **DSA:** Passed all test cases.  
> **AI-assisted repository coding:** Only 1 test case passed.  
> **Work Simulation and Work Style:** Completed both.
> 
> It’s been 2 days, and I haven’t received any update yet.
> 
> I’m curious if anyone had similar results, especially with the new AI-assisted coding format.
> 
> 1. How many test cases did you pass in both coding sections?  
> 2. Did you receive an interview invitation or rejection?  
> 3. How many days after completing the OA did you receive an email?  
> 4. Has anyone moved forward despite passing very few AI repository test cases?
> 
> Would really appreciate hearing from people who took the OA recently, especially in September or October 2026.
> 
> Thanks!

### 72. Amazon OA Completed – Passed All Test Cases, How Long Until Interview Invite?

Reddit · 帖子 · Kitchen_Level7240 · 2026年10月29日 23:06
原帖: https://www.reddit.com/r/leetcode/comments/1xiz6uc/amazon_oa_completed_passed_all_test_cases_how/

> Amazon OA Completed – Passed All Test Cases, How Long Until Interview Invite?
> Hey everyone!  
> I completed my Amazon Online Assessment (OA) last Friday and passed **all test cases in both the regular coding round and the AI-assisted coding round**.  
> I haven’t heard back yet, and my application status on the Amazon Jobs dashboard hasn’t changed either.  
> Just curious, for those who recently completed the Amazon OA and received an interview invite:  
> How many days or weeks did it take to hear back?  
> Did your application status change before you received an email?  
> Has anyone passed all test cases but still been rejected or ghosted?  
> I know passing all test cases doesn’t necessarily guarantee an interview, but I’m curious about everyone’s recent experiences and timelines.  
> Thanks in advance!

### 73. Amazon SDE intern interview experience

Reddit · 帖子 · Klutzy-Comment-3307 · 2026年9月8日 10:37
原帖: https://www.reddit.com/r/amazonsdeprep/comments/1wakr2i/amazon_sde_intern_interview_experience/

> Amazon SDE intern interview experience
> Round 1: Online Assessment (03 Aug "26)
> 
> 1 dsa question: leetcode easy
> 
> 1 ai powered debugging 
> 
> Work based behavioural questions 
> 
> Round 2: Interviews
> 
> i)Tech Round (28 Aug "26):
> 
> Was asked for a basic introduction, 2 dsa questions lc easy-medium, discussed about internship and finally a bit of cs core that was related to my internship(was related to my intern experience)
> 
> ii) Hiring manager Round (08 Sep "26):
> 
> The interviewer initially said he'd just ask me 1 dsa 1 behavioral and 1 gen ai. But since I completed the dsa way before time I was asked 2 other (only approach no code). So there were basically 3 dsa lc-medium. 1 behavioral, 1 gen ai based.
> 
> That's all, all the best for your interviews folks.
> 
> PS: got the opportunity through hackon
> 
> Tips: 
> For dsa follow any standard dsa sheet thoroughly, nothing else needed.
> Prepare a few STAR stories based on LPs and tweak them according to the question
> For Gen-ai too prepare a list of stories on most commonly asked situational questions

### 74. Amazon SDE Intern Interview Experience — 2000+ DSA/CP Problems, Multiple AI/Full-Stack Projects, Still Completely Choked

Reddit · 帖子 · Spiritual-Double-889 · 2026年9月20日 07:17
原帖: https://www.reddit.com/r/amazonsdeprep/comments/1wla7v7/amazon_sde_intern_interview_experience_2000_dsacp/

> Amazon SDE Intern Interview Experience — 2000+ DSA/CP Problems, Multiple AI/Full-Stack Projects, Still Completely Choked
> I honestly didn't think I would ever write a post like this.
> 
> I have solved **2000+ DSA/competitive programming problems across different platforms**, participated in contests, and worked on several **AI/ML and full-stack projects**. I have spent a huge amount of time preparing for software engineering interviews.
> 
> And yet, in my Amazon SDE Intern interview, I reached a point where I couldn't even properly explain what I understood from the DSA questions.
> 
> I'm not writing this to blame Amazon, the interviewers, the internet/audio issue, or anyone else. The questions were fair, the interviewers were professional, and honestly, **the DSA questions were not even particularly difficult**.
> 
> The problem was me in that moment.
> 
> I want to share the experience because maybe someone else can learn from it, and because I genuinely want to understand how one technical issue can affect your entire performance to this extent.
> 
> # The interview setup
> 
> There were **two interviewers**:
> 
> * One SDE
> * One SDE II
> 
> At the beginning, they introduced themselves and their roles.
> 
> Then they asked me to introduce myself.
> 
> I gave my introduction and talked about my background, DSA, projects, AI/ML and software development experience.
> 
> Everything seemed normal initially.
> 
> # Then the first DSA question came
> 
> And this is where everything started going wrong.
> 
> There was an **audio issue from my side**. My audio was crackling / breaking.
> 
> We spent around **10 minutes** dealing with the technical issue.
> 
> That sounds like a small thing when you read it.
> 
> It wasn't small for me.
> 
> During those 10 minutes, I became extremely conscious of the situation.
> 
> I started thinking:
> 
> >"They can't hear me."
> 
> >"What if the interview is already going badly?"
> 
> >"I'm wasting their time."
> 
> >"What if they think I'm not prepared?"
> 
> And once the issue was fixed, I wasn't mentally reset.
> 
> The technical issue was over.
> 
> But my nervousness wasn't.
> 
> # The DSA questions
> 
> They then gave me **two DSA questions**.
> 
> And this is the part that hurts the most.
> 
> The questions were **easy enough that under normal circumstances I should have been able to handle them**.
> 
> One of the questions was related to an array and involved maximizing a sum with an operation involving a bonus value and `k`.
> 
> Instead of calmly doing what I normally do:
> 
> 1. Understand the problem
> 2. Restate it
> 3. Clarify constraints
> 4. Try examples
> 5. Find brute force
> 6. Optimize
> 7. Code
> 
> I basically froze.
> 
> I couldn't even properly articulate:
> 
> >**"This is what I understand the question to be asking."**
> 
> That's probably the most embarrassing part for me.
> 
> It's not that I had never seen the pattern.
> 
> It's not that the problem was beyond my preparation.
> 
> My brain simply wasn't functioning normally.
> 
> I was overthinking everything.
> 
> I was afraid of saying something wrong.
> 
> I was trying to solve the problem while simultaneously thinking about how I was performing.
> 
> So instead of solving the problem, I was fighting myself.
> 
> # I couldn't explain my thought process
> 
> Normally, my approach to DSA interviews is:
> 
> >First understand the problem completely.
> 
> >Confirm my understanding with the interviewer.
> 
> >Walk through the example.
> 
> >Explain brute force.
> 
> >Discuss complexity.
> 
> >Derive the optimal approach.
> 
> >Dry run the **intuition**, not just the code.
> 
> >Code while explaining.
> 
> >Test edge cases.
> 
> >Give time and space complexity.
> 
> I know this process.
> 
> I've practiced it.
> 
> But during the interview, I couldn't execute it.
> 
> I wasn't communicating clearly.
> 
> I was fumbling.
> 
> I was nervous.
> 
> My thinking became fragmented.
> 
> And because I couldn't communicate the first problem properly, the second problem became even worse mentally.
> 
> # Then came the behavioral round
> 
> This was another painful part.
> 
> I had actually prepared extensively for Amazon Leadership Principles.
> 
> I had multiple stories from my projects.
> 
> I had prepared the stories using **STAR**.
> 
> I knew I should be answering:
> 
> **Situation → Task → Action → Result**
> 
> And I knew Amazon interviewers can ask several follow-ups.
> 
> But during the actual interview?
> 
> I **didn't use STAR properly**.
> 
> I was fumbling.
> 
> I was jumping between points.
> 
> I was explaining things in an unstructured way.
> 
> I had the material in my head.
> 
> But I couldn't retrieve it cleanly under pressure.
> 
> That was another huge reality check.
> 
> # The weirdest part
> 
> I have spent so much time preparing.
> 
> I've solved **2000+ DSA/CP problems**.
> 
> I've worked on:
> 
> * AI/ML systems
> * NLP
> * recommendation systems
> * full-stack applications
> * backend systems
> * databases
> * deployment
> * system design concepts
> * competitive programming
> 
> I have spent hours learning algorithms that are significantly harder than the questions I received.
> 
> Yet in the interview, I couldn't even properly explain what I understood from the question.
> 
> That contradiction is extremely difficult to process.
> 
> # I am not blaming Amazon
> 
> I want to make this very clear.
> 
> I'm not blaming:
> 
> * the interviewers
> * the questions
> * Amazon
> * the technical issue
> * the format
> 
> The interviewers were doing their job.
> 
> The questions were reasonable.
> 
> The DSA questions were actually **too easy compared to the level of problems I have practiced**.
> 
> And that's what makes this experience hit even harder.
> 
> I don't believe I performed anywhere near my actual capability.
> 
> But the interview doesn't evaluate what you *could have done*.
> 
> It evaluates what you demonstrate in those 45–60 minutes.
> 
> And I failed to demonstrate it.
> 
> # What I learned
> 
> This interview made me realize something I hadn't fully understood before.
> 
> **Interview preparation is not the same thing as problem-solving preparation.**
> 
> I was prepared for:
> 
> >"Can I solve this problem?"
> 
> But I wasn't prepared enough for:
> 
> >"Can I solve this problem while nervous, while communicating, while being observed, and while recovering from something going wrong?"
> 
> Those are different skills.
> 
> I had trained the first one heavily.
> 
> I had not trained the second one enough.
> 
> # One technical issue affected everything
> 
> This is probably the biggest lesson for me.
> 
> The audio problem lasted around **10 minutes**.
> 
> But the impact lasted much longer.
> 
> The actual technical problem was fixed.
> 
> My brain wasn't.
> 
> I carried the anxiety from the technical problem into the DSA round.
> 
> Then the DSA performance affected my confidence.
> 
> Then that affected the behavioral round.
> 
> So one small incident became a chain reaction:
> 
>     Audio problem
>           ↓
>     10 minutes lost
>           ↓
>     Nervousness
>           ↓
>     Overthinking
>           ↓
>     Poor communication
>           ↓
>     DSA freeze
>           ↓
>     Confidence drops
>           ↓
>     Behavioral answers become worse
> 
> That's the part I'm trying to understand.
> 
> # What hurts the most
> 
> It's not even the rejection itself.
> 
> It's knowing that I wasn't rejected at my actual level.
> 
> I know what my normal preparation looks like.
> 
> I know how I usually solve DSA.
> 
> I know how much technical work I've done.
> 
> And I know that the person who appeared in that interview wasn't the person I had spent years preparing to become.
> 
> At the same time, I also recognize that **the interview doesn't owe me an opportunity to perform again**.
> 
> I have to be able to perform when things go wrong.
> 
> # My biggest mistakes
> 
> Looking back, I think I made several mistakes:
> 
> # 1. I didn't reset after the technical issue.
> 
> Once the audio problem was fixed, I should have mentally treated it as:
> 
> >"Okay. Technical issue done. Now start fresh."
> 
> Instead, I kept thinking about it.
> 
> # 2. I overfocused on the outcome.
> 
> Instead of thinking:
> 
> >"What is the next step?"
> 
> I was thinking:
> 
> >"Am I messing this up?"
> 
> That destroys working memory.
> 
> # 3. I didn't force myself into a process.
> 
> Even when nervous, I should have mechanically followed:
> 
>     Understand
>     → Restate
>     → Example
>     → Brute force
>     → Optimize
>     → Code
>     → Test
> 
> # 4. I knew STAR but didn't use it.
> 
> Knowing STAR is useless if you don't actually structure your answer with it under pressure.
> 
> # 5. I didn't practice enough under interview conditions.
> 
> Solving 2000+ problems is not the same as solving while someone is silently evaluating every sentence you say.
> 
> # What I would do differently now
> 
> If I get another interview, I want to train differently.
> 
> Not just:
> 
> >Solve more problems.
> 
> But:
> 
> >Solve while speaking.
> 
> >Explain while nervous.
> 
> >Practice restarting after mistakes.
> 
> >Practice handling technical interruptions.
> 
> >Practice saying "Let me restate the problem."
> 
> >Practice taking 10 seconds to think instead of panicking.
> 
> >Practice STAR until the structure becomes automatic.
> 
> Most importantly, I want to train myself to understand:
> 
> >**One bad moment doesn't mean the interview is over.**
> 
> After the audio issue, I mentally acted as if the interview had already gone wrong.
> 
> That was probably the biggest mistake.
> 
> # Final thought
> 
> I'm posting this because maybe someone reading this is also preparing for Amazon, Google, Microsoft, or any other company and thinks:
> 
> >"I've solved hundreds/thousands of problems, so I should automatically be good in interviews."
> 
> I don't think that's enough.
> 
> You can know the solution.
> 
> You can know the theory.
> 
> You can have good projects.
> 
> You can have solved thousands of problems.
> 
> And still freeze.
> 
> Interview performance is its own skill.
> 
> I'm still proud of the amount of work I've put in.
> 
> I'm just disappointed that when the moment came, I couldn't access that preparation.
> 
> And honestly, I don't think I'm "worth" the performance I gave that day.
> 
> **I know I can do much better than what I showed.**
> 
> Now I have to figure out how to make sure that the next time something goes wrong, I don't let one problem take down the entire interview.
> 
> Would really appreciate hearing from people who have experienced something similar — especially anyone who had a major technical issue or completely froze despite being well prepared. What helped you recover from it in later interviews?

### 75. Amazon interview exp || APAC || SDE intern - 6m || Round 2

Reddit · 帖子 · Lumpy-Town2029 · 2026年9月11日 11:02
原帖: https://www.reddit.com/r/leetcode/comments/1wdd1jf/amazon_interview_exp_apac_sde_intern_6m_round_2/

> Amazon interview exp || APAC || SDE intern - 6m || Round 2
> # 
> 
> round 1- [https://www.reddit.com/u/Lumpy-Town2029/s/ZnGCW1GPxz](https://www.reddit.com/u/Lumpy-Town2029/s/ZnGCW1GPxz)
> 
> so the time was 3-4pm
> 
> first of all, it was intro, then LP question of doing something and finding it was not working
> 
> then grilled me in the project aaaaaaaa,
> 
> then genAI, i told him about the genAI thing i used, and grilled me Aaaaaaaaaaaaaaaa
> 
> and main thing why will it work and not other things?
> 
> and why this will work now? and wouldnt in the past?
> 
> and then if i want to convince ppl to do this approach, how will u do it. it went for 5-10 minutes alone faaaaaaaaaaa
> 
> then it was already 3:35 something
> 
> then there was the code link which took 5 minutes to open
> 
> then comes coding question
> 
> [https://www.geeksforgeeks.org/dsa/meeting-rooms-find-minimum-meeting-rooms/](https://www.geeksforgeeks.org/dsa/meeting-rooms-find-minimum-meeting-rooms/)
> 
> i read and made a interval diagram first to understand and sort of take time to actually find soln
> 
> and then after few minutes to wasting time, i though heap
> 
> and did a code, explain it, run example
> 
> and then comes the question, will the value be unique, he said no, i optimised it
> 
> then he said what if time is in millions, so i said, ok we now need to compress time into vector
> 
> then follow up, i need meeting room id for each meeting and i did, got a bug, but the time was 7 minutes over 4 pm
> 
> like faaaaa
> 
> i saw the bug after and explain how i would need a map and iteration over map to resolve that bug, and that was just 5 minute explaination, and no code
> 
> he was satisfied ig with the approach, so because the time was running late, he said, he will look at it later
> 
> then he asked if i had ques, and i didnt, then meeting ended
> 
> things i did bad- i messed up the TC, omg, it was nested while loop and was running O(N) i wrote n\*n faaaaaaaaa, but if i think about meeting ig that will make the TC nice
> 
> now i wanna ask:
> 
> 1. is my TC was bad or not.
> 2. i went for brute force and when he said this problem of max time and bug in the roomID, then i optimise it. i knew the optimised version but i didnt used :} faaaaaaaaaaa, is it bad?
> 3. chances of selecting?

### 76. Amazon SDE Intern 2027 OA Experience — What are my chances for an interview?

Reddit · 帖子 · kadli_vinod · 2026年8月6日 03:28
原帖: https://www.reddit.com/r/leetcode/comments/1vgsv78/amazon_sde_intern_2027_oa_experience_what_are_my/

> Amazon SDE Intern 2027 OA Experience — What are my chances for an interview?
> Just completed the Amazon SDE Intern 2027 OA.
> 
> The assessment had a coding problem, a MERN stack debugging task, and the Amazon Work Style/Leadership Principles section. I managed to pass all test cases for both the coding and debugging parts, and I felt pretty confident about the work-style section as well.
> 
> For anyone who has gone through the process recently, does this usually mean there’s a good chance of getting an interview call? How long did it take you to hear back?

### 77. How long between the OA and interview for Amazon SDE Intern summer 2027?

Reddit · 帖子 · Deep-Dragonfly-3342 · 2026年10月28日 19:53
原帖: https://www.reddit.com/r/csMajors/comments/1xhymhx/how_long_between_the_oa_and_interview_for_amazon/

> How long between the OA and interview for Amazon SDE Intern summer 2027?
> How long do you usually have to wait after the OA before you get news of whether you passed or not? 
> 
> I did the OA about 2 weeks ago but still no response, so I am just waiting and wondering whether I passed.

### 78. I have an OA for Amazon SDE Intern. How do I ace it?

Reddit · 帖子 · Prathyush04 · 2026年8月2日 08:10
原帖: https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/

> I have an OA for Amazon SDE Intern. How do I ace it?
> So yeah, as the title suggests, I received Amazon OA for SDE I INTERN 2027. I need some tips regarding how can I perform better. 
> 
> Previously, I have given two OAs for Amazon, first one was my mistake, I couldn't code both the problems. However, in the second OA, I did my best, solved both the questions in 20 mins and completed all the work simulation and work style assessment tests. I believe I did good in those too. But It never moved forward. I don't know what mistakes I'm doing. 
> 
> So, this is an important opportunity for me and I need to give my best. 
> 
> This is the current test format:
> 
> 1. 2 coding questions, one without AI and one with AI assistance.
> 
> 2. Work Simulation
> 
> 3. Work Style survey
> 
> This is the format, I think I can solve the coding questions bu what about the AI part? How do I use it the best? And the 2nd and 3rd parts of the assessment. How do I perform better in these?
> 
> Please let me know if you have any knowledge or experience regarding this

### 79. Amazon SDE-1 Intern 2027 OA Repository Round - Best test run or final submission?

Reddit · 帖子 · Pure_Personality_346 · 2026年8月7日 11:42
原帖: https://www.reddit.com/r/leetcode/comments/1vhy9y6/amazon_sde1_intern_2027_oa_repository_round_best/

> Amazon SDE-1 Intern 2027 OA Repository Round - Best test run or final submission?
> I took the new Amazon OA with the AI-assisted repository round.
> 
> At one point I had **5/6 tests passing**. While trying to fix the last one, I broke something and my **final test run showed 0/6.**
> 
> Does Amazon evaluate the **best test run** during the session or **only the final submitted code**? Has anyone experienced this?

### 80. New Amazon SDE OA Format: Coding, AI Assistant, Work Simulation, and Work Style

Reddit · 帖子 · nian2326076 · 2026年8月9日 19:59
原帖: https://www.reddit.com/r/LeetcodeChallenge/comments/1vjzo2l/new_amazon_sde_oa_format_coding_ai_assistant_work/

> New Amazon SDE OA Format: Coding, AI Assistant, Work Simulation, and Work Style
> I recently applied for an Amazon SDE role and received the Online Assessment link.
> 
> The assessment had three sections. These were the timings listed for my assessment, although they may vary by role or hiring program.
> 
> # Assessment Pattern
> 
> # 1. Coding Challenge
> 
> **Total duration:** 100 minutes  
> **Number of questions:** 2
> 
> * Traditional coding problem: 40 minutes
> * AI-assisted repository problem: 60 minutes
> 
> # 2. Work Simulation
> 
> **Approximate duration:** 45 minutes
> 
> This section presented software-development decisions and situations similar to those faced by Amazon SDEs.
> 
> # 3. Work Style Survey
> 
> **Approximate duration:** 6 minutes
> 
> This section asked how I generally approach work, collaboration, decision-making, and engineering situations.
> 
> # [Coding Question](https://prachub.com/?utm_source=reddit&utm_campaign=andy) 1: Traditional DSA
> 
> **Duration:** 40 minutes  
> **Difficulty:** Medium to Hard  
> **Test cases:** 15
> 
> For this question, I could choose any supported programming language.
> 
> There was only one traditional DSA problem, so identifying the correct approach quickly was important. With only 40 minutes, there was limited time to recover from an incorrect initial direction.
> 
> I was able to solve the problem completely.
> 
> **Result:** `15/15` **test cases passed**
> 
> # [Coding Question 2](https://prachub.com/?utm_source=reddit&utm_campaign=andy): AI-Assisted Repository Task
> 
> **Duration:** 60 minutes  
> **Test cases:** 6
> 
> For the second question, I had to choose from a limited selection of backend languages and frameworks.
> 
> The task was completed inside an existing code repository. An AI coding assistant was available to help inspect the codebase, understand failures, and implement fixes.
> 
> Once the repository question began, the selected language and framework could not be changed.
> 
> I selected **Spring Boot**, but the environment had problems while installing or resolving dependencies. This consumed time and made navigating and testing the project more difficult.
> 
> This may have been specific to my session, but I would recommend completing the mock repository exercise before the real assessment and confirming that your selected framework loads correctly.
> 
> Choose the stack you can debug fastest, not simply the one you use most often.
> 
> I was able to pass four of the six tests.
> 
> **Result:** `4/6` **test cases passed**
> 
> # Performance Summary
> 
> |Section|Result|
> |:-|:-|
> |Traditional coding problem|15/15|
> |AI-assisted repository problem|4/6|
> |Work Simulation|Completed|
> |Work Style Survey|Completed|
> 
> The repository section felt very different from a LeetCode problem. It tested whether I could:
> 
> * Understand an unfamiliar codebase
> * Trace existing application behavior
> * Read failing tests
> * Make targeted fixes
> * Use an AI assistant effectively
> * Verify suggestions instead of accepting them blindly
> * Manage time while dealing with environment issues
> 
> # My Takeaway
> 
> The first coding result was strong, while the repository task was incomplete but mostly working.
> 
> I know Amazon evaluates more than the visible test count, particularly the Work Simulation and Work Style sections, so I am unsure how much weight each coding question receives.
> 
> Has anyone with a similar score, especially `15/15` on the DSA problem and `4/6` on the repository task, received an interview invitation?
> 
> How long did it take to hear back after completing the assessment?

### 81. Amazon OA 2026

Reddit · 帖子 · Consistent-Try-379 · 2026年10月27日 18:47
原帖: https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/

> Amazon OA 2026
> Hey everyone,
> 
> I just received my Amazon SDE Online Assessment invitation and have one week to prepare and complete it.
> 
> For anyone who's taken the OA recently, which DSA topics would you recommend prioritising?
> 
> Also, if anyone is willing to share the types of coding questions or patterns they encountered in the first section, that would be really helpful.
> 
> Any advice or recent experiences would be appreciated. Thanks!

### 82. Amazon SDE-1 Intern Interview Experience: Was He Testing My Stress Tolerance or Just Hating?

Reddit · 帖子 · AmIWeird567 · 2026年10月31日 07:12
原帖: https://www.reddit.com/r/Btechtards/comments/1xk3naj/amazon_sde1_intern_interview_experience_was_he/

> Amazon SDE-1 Intern Interview Experience: Was He Testing My Stress Tolerance or Just Hating?
> Applied through the AUTA program for an SDE-1 Intern role. Shortly after, I received an email asking me to confirm whether I would prefer an in-person or virtual interview. The catch? The form stated that virtual interview slots were subject to availability, so callbacks were not guaranteed. Not wanting to take a gamble, I chose the in-person option.
> 
> Here is the full breakdown of how the entire day unfolded.
> 
>   
> 
> 
> **Phase 1: Onboarding and Arrival**
> 
> I arrived at the Amazon venue a full hour before my scheduled check-in time to make sure everything went smoothly. The required dress code was Business Casual / Smart Casual.
> 
> Registration: Upon reaching the reception desk, all candidates were instructed to scan a QR code placed on the table. A notebook sheet on the desk provided details we needed to fill in (like the Hiring Manager in charge and their contact email).
> 
> Registration Details: It was a standard registration form requesting basic background details alongside a consent disclaimer for recruitment data handling.
> 
> Badging and Movement: Once registered, we were handed Visitor IDs and instructed to head up to the 1st floor where dozens of other interviewees were waiting. Candidates were called out in groups of 4 to 5, and an escort brought my batch up to the 4th floor where the 1:1 interview chambers were located.
> 
>   
> 
> 
>   
> 
> 
> **Phase 2: Round 1 (The 1:1 Interview)**
> 
> 1. The Water Dispenser Icebreaker
> 
> When it was my turn, I was escorted into the interview chamber. Right off the bat, the interviewer asked me if I wanted water:
> 
> Interviewer: "Do you need some water before we begin?" Me: "No thanks, I am good for now!" Interviewer: "Let us walk over to the counter and get some anyway."
> 
> He tagged along with me to a nearby counter featuring a sensor-based water dispenser. He apologized for not explaining how the sensor worked beforehand (though I managed to figure it out on my own). Looking back, the whole thing felt like a low-key stress test to observe how I reacted to unfamiliar equipment.
> 
> While walking back to the room, he immediately launched into background questions:
> 
> Interviewer: "What is your name? Where do you study, and what did you major in? Is this going to be your first internship interview?" Me: (Answering on the move while trying to settle into the room) "This felt a bit off because there was a weird pause when I mentioned I am from a tier 3 college."
> 
> I already felt a slightly off vibe from his demeanor, but I pushed it aside.
> 
> 1. Resume and AI Project Discussion
> 
> Once seated, he pulled up my resume and began questioning me on my projects.
> 
> Since my resume included AI projects, he asked me to walk him through the workflow:
> 
> Interviewer: "Explain the end-to-end workflow of this project." Me: (Explaining the setup, model flow, and components thoroughly) Interviewer: "Okay, but how would you take this into real-time implementation?" Me: "I would expand the model across multiple domains or integrate hardware sensing capabilities to handle real-time inputs." Interviewer: (Deadpan expression, body language turning skeptical) "That... yeah, I do not know about that."
> 
> 1. The DSA Problem (Reorganize String)
> 
> Towards the end of the session, he handed me a notepad and pen for the coding section.
> 
> Interviewer: "Here is an input string, for example: aaabbccddaa. Your task is to output a string of the exact same length such that no two adjacent characters are identical. And listen to me carefully: I do not want any brute force or sub-optimal approaches. I want the most optimized solution, and only the optimized solution—and you will have to code it up on paper right after."
> 
> His straight-faced, high-pressure delivery triggered immediate panic. Under stress, my brain went sideways:
> 
> Me: "We could construct a tree structure to split and rearrange the characters..." Interviewer: (Interrupts instantly) "No, this is not right. You have not thought this through at all. How many iterations would a tree approach take here?" Me: (Panicking) "Just one iteration?" Interviewer: "If it were a tree, you would be revisiting skipped elements. One iteration would not be sufficient, right? Why would you even say one?" Me: "Yes, you are right, sir."
> 
> I took a deep breath to reset and quickly realized the standard greedy pattern:
> 
> Me: "Sir, I came up with a much better approach for this using Deque (was about to say priority queue)." Interviewer: (Cuts me off mid-sentence) "Why would you switch away from trees now? Stick to it and try to solve it using the tree approach you started."
> 
> At this point, a coordinator knocked on the door:
> 
> Coordinator: "Can I bring the next candidate in shortly?" Interviewer: "Give me a minute." Interviewer: "Do you know what a Priority Queue is?" Me: "Yes, I do." Interviewer: "Draw the priority queue on the paper and show me how you store the elements."
> 
> I started sketching the heap structure and frequency counts:
> 
> Interviewer: (Interrupting again) "Look, I think this is going to take you way too much time to get through. You have to count occurrences and manage the priority queue... although this is not the absolute most optimal way, even if you came up with this initially, I would have been fine with it. Thank you for your time."
> 
> He immediately opened the door for me to exit. I walked out feeling completely confuzzled.
> 
> 
> 
>   
> 
> 
> **Phase 3: The Wait and The Verdict**
> 
> We were escorted down to the ground floor. I knew deep down that I probably did not clear Round 1 given how hostile the interviewer felt and how hard I froze during the DSA section.
> 
> Lunch: Around midday, candidates were handed Domino's Margherita pizzas for lunch.
> 
> The Long Wait: We were moved back to the 1st floor to wait. After over 2 hours of waiting, coordinators began sorting people—some candidates were called up for Round 2, while others were instructed to stay below.
> 
> The Final Call: Eventually, an HR coordinator in a red outfit gathered our group:
> 
> HR Coordinator: "Unfortunately, we will not be proceeding further with your applications today. You are eligible to reapply after the standard 6-month cooling period..."
> 
> Stress Interview Dynamics: The interviewer seemed actively intent on making me panic. Between immediate cut-offs, strict demands for only the optimal solution up front, and rejecting my pivot back to a Max-Heap, it felt like an endurance/stress test just as much as a technical assessment.
> 
> >Lesson Learned: If you freeze and blurt out an incorrect approach (like trees for string reorganization), try not to let the interviewer pin you into defending a broken idea. Take 15 seconds of pure silence to write down frequency counts instead of rushing to speak.
> 
> Total wreck of an experience, but a huge learning lesson on managing high-pressure  
> interview environments!

### 83. Amazon SDE intern fall interview experience (offer or not??)

Reddit · 帖子 · Smooth-Buddy-1391 · 2026年7月2日 01:27
原帖: https://www.reddit.com/r/amazonemployees/comments/1ul4az3/amazon_sde_intern_fall_interview_experience_offer/

> Amazon SDE intern fall interview experience (offer or not??)
> I just finished my Amazon SDE Fall Intern onsite interview today. It was two 60-minute interviews.
> 
> For the first interview, I met with the hiring manager. We talked about behavioral questions, GenAI, and then did a LeetCode easy/medium problem. I felt like he really liked me because we spent more than half the interview talking, and I think I did well on the behavioral portion.
> 
> For the technical part, I didn’t do as well. I got nervous and wasn’t able to fully code out a working solution, but my thought process was going in the right direction. He was also very helpful and gave me some guidance, but I still wasn’t able to completely finish it.
> 
> For the second interview, I met with two SDEs, with one of them shadowing. We all got along really well, and I felt like the behavioral portion was strong again. For the technical question, I got a harder LeetCode medium graph traversal problem, and I was able to fully implement the optimal solution.
> 
> Be brutally honest: what do you think my chances are of getting an offer?

### 84. Amazon SDE Intern 6M – 2027 Batch: How long did your offer take?

Reddit · 帖子 · lucifer01__ · 2026年9月30日 06:18
原帖: https://www.reddit.com/r/leetcode/comments/1wtxh1t/amazon_sde_intern_6m_2027_batch_how_long_did_your/

> Amazon SDE Intern 6M – 2027 Batch: How long did your offer take?
> Hey Guys,
> 
> For those who interviewed for sde intern amazon, 
> 
> 1)How long did it take for you to recieve the offer after your hm interview?
> 
> 2)Did you recieve any update or recruiter call before receiving the formal offer?
> 
> I had my second interview recently, 
> 
> It would be helpful to know the timelines!

### 85. I have an OA for Amazon SDE Intern. How do I ace it?

Reddit · 评论 · AccountantOk9584 · 2026年8月2日 08:27
原帖: https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p17wx8o/

> I have an OA for Amazon SDE Intern. How do I ace it?
> just did one  lol got raw dogged by max secure deliveries in k warehouses.

### 86. I have an OA for Amazon SDE Intern. How do I ace it?

Reddit · 回复 · CaseOk9459 · 2026年8月2日 10:53
原帖: https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p18e848/

> I have an OA for Amazon SDE Intern. How do I ace it?
> That question is cursed man even I got the same one those who got this non of them able to come with complete solution, while other questions were easily doable

### 87. I have an OA for Amazon SDE Intern. How do I ace it?

Reddit · 回复 · AccountantOk9584 · 2026年8月2日 21:02
原帖: https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p1bqz9t/

> I have an OA for Amazon SDE Intern. How do I ace it?
> man i am almost brand new studying leetcode and doing mediums, just barely scraping by. Got really excited when i got invited to OA and saw some other people said there were some mediums or some easies, even my test sample had a very doable excercise. Then real test is this bs lol ! greedy+binary search yeah, gotta study more i guess

### 88. I have an OA for Amazon SDE Intern. How do I ace it?

Reddit · 回复 · AccountantOk9584 · 2026年8月2日 08:38
原帖: https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p17y744/

> I have an OA for Amazon SDE Intern. How do I ace it?
> its just  one of those HR things where you gotta be coherent with your own answers and avoid contradictin urself
> 
> work simulation is getting "emails" and ranking the proposed approaches about communication and some implementations from not effectiv eto very effective. it isnt technical its more about  kinda making sure you are followinf the leadership principles

### 89. I have an OA for Amazon SDE Intern. How do I ace it?

Reddit · 评论 · Universal_Meme · 2026年8月2日 09:29
原帖: https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p184756/

> I have an OA for Amazon SDE Intern. How do I ace it?
> I gave the OA
> 
> Question 1: Given a string and segment size K. we have to form a string with segment size  K such that we have to repeat it minimum times to form a string that will have atleast the frequency of each character that were in the given string.
> 
> 6/15 test cases passed.
> 
> Question 2: Development questions. Whole IDE was there and there was a Movie DB website and had to fix the code. There were some list of things that needed to be fixed. You were given option of Spring boot/Node js/C++ etc before starting the test. I choose Nodejs. also had to implement rate limiter.
> 
> Then the rest assesment was about Amazon Leadership Principles.

### 90. I have an OA for Amazon SDE Intern. How do I ace it?

Reddit · 回复 · Universal_Meme · 2026年8月2日 14:00
原帖: https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p19832t/

> I have an OA for Amazon SDE Intern. How do I ace it?
> Yes it was but it will give you hints rather than solving the question for you.

### 91. Amazon SDE OA 2026, looking for recent experiences.

Reddit · 评论 · TheGlobalMonarch · 2026年10月3日 17:26
原帖: https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdnbf7a/

> Amazon SDE OA 2026, looking for recent experiences.
> Hi There,  
> The first question was similar to dutch flag and the second was a Django code base( I selected django at the start of the test), you’ll have 60 mins for this one to debug a few test cases. You can ask AI to point out the issues in the codebase to narrow down you search space.(really enjoyed this, it was new and fun) . Work simulation is 3 scenarios where you select if each option is less effective or more effective and the last section is behavioral ques
> 
> Edit: Got a follow up email asking me to schedule 4 rounds of interviews

### 92. Amazon SDE OA 2026, looking for recent experiences.

Reddit · 评论 · Far_Tune_3045 · 2026年10月3日 20:10
原帖: https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdocdzk/

> Amazon SDE OA 2026, looking for recent experiences.
> I received a DP question and a friend of mine received DP too. The AI assisted challenge was fun but it was kind of time consuming for me. Couldn’t complete it. So do not underprepare for it. I opted for Spring Boot setup.

### 93. Amazon SDE OA 2026, looking for recent experiences.

Reddit · 评论 · Embarrassed_East_507 · 2026年10月3日 20:27
原帖: https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdog5xl/

> Amazon SDE OA 2026, looking for recent experiences.
> I got a two pointer sliding window question 
> 
> Difficulty is around medium- high 
> 
> Topics wise tbh can't say you can get asked any topic 
> 
> AI assisted task is quite straightforward if you know the framework you are dealing with , just check the test cases and why it is failing. I don't think using AI is a requirement for passing, I might have asked it to make two changes (mostly debugging existing function)
> 
> I think django, spring boot and node (picked spring)
> 
> Try to be consistent in work style and follow LP , don't try to game it
> 
> For AI assisted task don't try to understand all the code , your goal is to pass all the test cases at the end, so focus on clearing them first.There might a lot of trivial things like missing backslash in url or missing a null pointer check

### 94. Amazon SDE OA 2026, looking for recent experiences.

Reddit · 评论 · Mythicchronos · 2026年10月7日 21:06
原帖: https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/peie87y/

> Amazon SDE OA 2026, looking for recent experiences.
> DSA was difficult but the kind of difficult you are usually used to with other oa's (DP). The real interesting part is the AI assisted OA, if I were to recommend anything, get familiar with API's in Django (you have a choice of spring boot and a few others, but django lets you stay in python). That was the part that tripped me up, getting acclimated with django on the fly with an AI assisted that was kneecapped beyond usefulness. you're mainly trying to debug api errors in a full stack codebase.
> 
> If you come in prepared understanding the API structure of a fullstack django website coming into it, it will be a breeze even without the AI. The work simulation, you get a bunch of fake emails from fake people, and you rate the usefulness of 5-6 potential replies to them on a scale of 1-5, for those i'd recommend you look up amazon's leadership principles and lead on those principles like it came from the Bible.
> 
> Perfect score on the DP question, 2/6 on the AI assisted OA (a few extra minutes probably would have cleared the entire thing, ran out of time), and pretty great answers on both soft skills sections. As always, I expect anything less than a perfect score to be a rejection so unfortunately I doubt I'll be hearing back, but if somehow the stars align to do, i'll update this post.

### 95. Amazon SDE OA 2026, looking for recent experiences.

Reddit · 评论 · Various-Mine-8642 · 2026年10月3日 19:01
原帖: https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdnx5ho/

> Amazon SDE OA 2026, looking for recent experiences.
> That format sounds worth prepping for as three separate tasks. For DSA I would refresh common medium patterns like DP, graphs and binary search rather than chase one exact question. For the repo task, practice reading an unfamiliar codebase, tracing tests and making a small safe fix. For the simulation, pick answers that prioritize the customer and long-term correctness, then be consistent. Also leave a little buffer for instructions and debugging instead of spending the full DSA time on one stuck path.

### 96. Amazon OA 2026

Reddit · 评论 · EnvironmentalNeck352 · 2026年10月27日 19:31
原帖: https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/19rqv4j0k6iap/

> Amazon OA 2026
> Q1.)leetcode 3413 and Q2.)a movie review system bug with 6 test cases

### 97. Amazon OA 2026

Reddit · 评论 · Radiant_Banana3786 · 2026年10月27日 22:27
原帖: https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/19rr2zy8qqr6t/

> Amazon OA 2026
> For me i got LC medium and 6 bugs in production code but you get ai assitent which is very limited.
> 
> Solved the lc but got on 4 out of 6 on fixing the bugs.
> 
> Amazon Emea, intern position.

### 98. Amazon OA 2026

Reddit · 回复 · eternalhero123 · 2026年10月30日 14:51
原帖: https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/19rvvbclcry8w/

> Amazon OA 2026
> I got a leetcode hard with 20 test cases and a 9 bugs in prod for a grad role uk solved lc 13/20 and 06 bugs because i had given up on the c ++ bullshit

### 99. Amazon SDE Intern 2027 OA Experience — What are my chances for an interview?

Reddit · 评论 · AccomplishedTwist296 · 2026年10月31日 02:26
原帖: https://www.reddit.com/r/leetcode/comments/1vgsv78/amazon_sde_intern_2027_oa_experience_what_are_my/19rwqbn52dajl/

> Amazon SDE Intern 2027 OA Experience — What are my chances for an interview?
> There is no guarantee that you'll get shortlisted even though you passed all testcases.

---

这些结果只反映本次采集到的公开讨论，不代表全部内容。
