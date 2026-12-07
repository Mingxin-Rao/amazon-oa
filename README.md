# Amazon SDE OA Fast Track

Amazon 美国 SDE 暑期实习 OA 冲刺题库（Java）。

## 文件

| 文件 | 内容 |
|---|---|
| [PLAN.md](PLAN.md) | 题单与进度（按出现频次排序） |
| [PROBLEMS.md](PROBLEMS.md) | 18 道 DSA 题的英文题干、数据范围和样例 |
| `Q1_Solution.java` … `Q18_Solution.java` | 每题的方法签名 + 测试驱动（含边界、防溢出、n = 1e5 计时）；Q1 附参考解法 |
| [AI_CODING.md](AI_CODING.md) | AI Coding（第二题）高频场景与状态码速查 |

运行任一题：

```bash
javac -d out Q2_Solution.java && java -cp out Q2_Solution
```

## ⚠️ 来源与版权

题目全部来自下列 **小红书和 Reddit 网友公开分享的面经**，题干由本 repo 根据帖子里的简短回忆重新整理和改写。
**内容版权归各原作者所有**，本 repo 不转载帖子原文；想看原始描述请点链接去原帖。感谢每一位分享面经的作者。

PLAN.md 中“来源帖”一列的编号对应下表的 #。

| # | 原帖 | 平台 | 作者 | 日期 |
|---|---|---|---|---|
| 1 | [陪练亚麻 27summer OA aicoding已进面](https://www.xiaohongshu.com/explore/6a623bb60000000011005620?xsec_token=YBvfMthPDMzjLMBu5kCcggpbDsVCO7EZyTrwqqGguJjeU%3D&xsec_source=pc_search) | 小红书 帖子 | 十年算法 | 2026年7月23日 |
| 2 | [芝士碎🧀的帖子](https://www.xiaohongshu.com/explore/6ad15c69000000001b020246?xsec_token=YBclU9esRb1OSaFy2iPdZZ_FC7mpj2OsgvhO3k6TfVF0k%3D&xsec_source=pc_search) | 小红书 帖子 | 芝士碎🧀 | 2026年10月15日 |
| 3 | [七月份亚麻Amazon sde 26ng OA](https://www.xiaohongshu.com/explore/6a4689420000000021008279?xsec_token=YB7xex_jfvXBeUT3Otmsus_GBxGiQT1BawSrtcvFc9n_g%3D&xsec_source=pc_search) | 小红书 帖子 | 昨日下雨 | 2026年7月2日 |
| 4 | [Amazon 26 SDE summer intern OA分享](https://www.xiaohongshu.com/explore/69162442000000001b031a7d?xsec_token=YBducU4AA8dBR6c1Xzj4APS7bW2ux-sK4VYxCa1Thl1B8%3D&xsec_source=pc_search) | 小红书 帖子 | KHC | 2025年11月13日 |
| 5 | [Amazon SDE Intern 2026 Summer TL](https://www.xiaohongshu.com/explore/698eca40000000001a036143?xsec_token=YBlLHGQndPpqIEILDiqG029XFT6VFj1G1Nqf_DB3Ee1nk%3D&xsec_source=pc_search) | 小红书 帖子 | momo | 2026年2月13日 |
| 6 | [Amazon  27intern OA ，简直不要太简单](https://www.xiaohongshu.com/explore/6a5fb5da000000000101c83e?xsec_token=YBbsjAmsAZBFDNAqA96WIWqrOXk3f6gSU-wZ8vIV6lGhs%3D&xsec_source=pc_search) | 小红书 帖子 | oavo克星 | 2026年7月21日 |
| 7 | [Amazon sde intern 四次保温挂](https://www.xiaohongshu.com/explore/69c4ab3f00000000200387c1?xsec_token=YBItyCsP0QrQ1pI1FZKXHXGXW12y6PGhv0lqYtLEMskhc%3D&xsec_source=pc_search) | 小红书 帖子 | Yvon | 2026年3月26日 |
| 8 | [Amazon SDE 26 Summer Intern面经](https://www.xiaohongshu.com/explore/69821e290000000022023e5f?xsec_token=YBsQmf25eAqyYVhQEBApjuZsVrfkKOFAMu6yoMsAluzK0%3D&xsec_source=pc_search) | 小红书 帖子 | 不存在bug | 2026年2月3日 |
| 9 | [Amazon SDE实习Timeline](https://www.xiaohongshu.com/explore/69a65908000000002603c231?xsec_token=YBcrrkw_CCTwTKlx8g9iBceuDGyX1afeVpI060_w4z3FI%3D&xsec_source=pc_search) | 小红书 帖子 | momo | 2026年3月3日 |
| 10 | [🇺🇸Amazon亚麻 27 SDE Intern OA](https://www.xiaohongshu.com/explore/6ad1e3dc000000001c02c694?xsec_token=YBclU9esRb1OSaFy2iPdZZ_AXsZNa1xDQ4jsG8a9UJJWM%3D&xsec_source=pc_search) | 小红书 帖子 | Zhenya | 2026年10月18日 |
| 11 | [Amazon SDE Summer Intern 2025 OA](https://www.xiaohongshu.com/explore/678370e8000000001800d236?xsec_token=YBOU--WRJ6zg6y9Sgev-wAQUJ-9AAmrR0cdhcN_leT2zA%3D&xsec_source=pc_search) | 小红书 帖子 | Dnfis | 2025年1月12日 |
| 12 | [27intern亚麻OA新题，太空飞船](https://www.xiaohongshu.com/explore/6ae61c7e000000001802c24a?xsec_token=YBSHiv8LKrJUCW61JOpOpJBrgN6xsK_8ezi6gLaaK2E0U%3D&xsec_source=pc_search) | 小红书 帖子 | oavo克星 | 2026年10月31日 |
| 13 | [8.29 亚麻OA刚写完 AI Coding难度又上去了](https://www.xiaohongshu.com/explore/6a91c5750000000026035609?xsec_token=YBSghXbgoEeBtz_Q8G_JNpo-6vjfqDHhbJ6_9SxEG0sr0%3D&xsec_source=pc_search) | 小红书 帖子 | codeQuestion | 2026年8月28日 |
| 14 | [Amazon SDE 26 Summer Intern OA过经](https://www.xiaohongshu.com/explore/6981bcaa000000000a0339d5?xsec_token=YBmTTJcogGcSyhR0pPR_8VaRDC8SYGs2onaAB21XpwkQI%3D&xsec_source=pc_search) | 小红书 帖子 | Celestine | 2026年2月3日 |
| 15 | [亚麻SDE intern 26 tl](https://www.xiaohongshu.com/explore/69a87d56000000001b014b48?xsec_token=YBHKXjw79zqm6agaAQ0GMfBqVz1Xv8gmsrchBsA62h61c%3D&xsec_source=pc_search) | 小红书 帖子 | momo | 2026年3月4日 |
| 16 | [25 summer amazon sde intern终上岸🥺](https://www.xiaohongshu.com/explore/67c0febe000000002803dfb1?xsec_token=YBPZKP0KaLN4NHMdr0oHmL9ZXmZ9LMVIo0KkrkrHAbtnY%3D&xsec_source=pc_search) | 小红书 帖子 | i - i * | 2025年2月28日 |
| 17 | [tiktok&亚麻 25summer 暑期实习面经分享](https://www.xiaohongshu.com/explore/67440c7b0000000002028caf?xsec_token=YBu8Pj1WkNDDxEcjhCnmR2VrwtCApc-M824fGnnKoAgK4%3D&xsec_source=pc_search) | 小红书 帖子 | Mao | 2024年11月25日 |
| 18 | [分享面经攒人品- AWS](https://www.xiaohongshu.com/explore/6a4ebea2000000000e031400?xsec_token=YBjzHVo2Ora9QdS-ZE3qzpFddM3zayclWmbauK53T6B0U%3D&xsec_source=pc_search) | 小红书 帖子 | momo接offer | 2026年7月8日 |
| 19 | [亚麻Amazon OA 27intern](https://www.xiaohongshu.com/explore/6ad95472000000002403a712?xsec_token=YBJlH54rYCQ2qxUjl9ej_DjZvvEDt3McZ-WOKYk38LjMs%3D&xsec_source=pc_search) | 小红书 帖子 | 如意offer | 2026年10月22日 |
| 20 | [亚马逊SDE1 27intern oa还是两道coding](https://www.xiaohongshu.com/explore/6ada366b000000002c03b52a?xsec_token=YB3m33TSuoRHkIKKgiIkY44vIsSn93z_gaHVUeGlp9FAM%3D&xsec_source=pc_search) | 小红书 帖子 | 精粹澳白 | 2026年10月22日 |
| 21 | [亚麻27实习OA，新鲜分享OA面经](https://www.xiaohongshu.com/explore/6ae0ed01000000002000b780?xsec_token=YB1dfM31JO1ARvkXUpoPeiqJOI_FZ-PK5kYLxuSr8rUlo%3D&xsec_source=pc_search) | 小红书 帖子 | 全栈废物 | 2026年10月27日 |
| 22 | [Amazon SDE aicodingOA面经分享](https://www.xiaohongshu.com/explore/6a8b0f65000000001700bb30?xsec_token=YBJ_7HLYtjeS73qXwjzXdkP3mXkDgBF-TX8zshPRwymNM%3D&xsec_source=pc_search) | 小红书 帖子 | 留学生OA VO 辅助 | 2026年8月23日 |
| 23 | [27summer 亚麻  OA 熟透了12min秒过](https://www.xiaohongshu.com/explore/6a720a520000000022015f6f?xsec_token=YBL_iPIqVy9LyMvA8RTRRVzy6KPTUrMhPnC0MABgjZE5c%3D&xsec_source=pc_search) | 小红书 帖子 | 算法小栈 | 2026年8月4日 |
| 24 | [27 summerintern亚麻70min oa来咯！](https://www.xiaohongshu.com/explore/6ac3bf3f000000001303e058?xsec_token=YBvgZ9mDze_KdY1k0jHYmOdvkH3OgDrqrWn1eH8BV3R4U%3D&xsec_source=pc_search) | 小红书 帖子 | niuniucoder | 2026年10月5日 |
| 25 | [27Amazon ai coding OA稳进面](https://www.xiaohongshu.com/explore/6a7759f20000000005028b7e?xsec_token=YBJbdhl5_RCjr-lxW5AN2kNa9kNFFKK2RchlBtlf7IVKE%3D&xsec_source=pc_search) | 小红书 帖子 | Offer天选之子 | 2026年8月8日 |
| 26 | [10.20  Amazon OA 两道，27intern 首发](https://www.xiaohongshu.com/explore/6ad8d6230000000031026373?xsec_token=YBuidkVEPjNhcvGrL_pBtb3QJBspdQ2FrzWriZFU_uo7k%3D&xsec_source=pc_search) | 小红书 帖子 | 。。 | 2026年10月21日 |
| 27 | [Amazon 27summer OA aicoding 全A了](https://www.xiaohongshu.com/explore/6a9a1485000000002502d89f?xsec_token=YBDx8E_BtftwRvtTYeMVfTg2L550SvEWDRCc-MrkMwssQ%3D&xsec_source=pc_search) | 小红书 帖子 | 如意offer | 2026年9月4日 |
| 28 | [亚麻27internoa全ac](https://www.xiaohongshu.com/explore/6adfc9bd000000000502d05c?xsec_token=YBM1XqRzqIuyWjpm5BppAYvUGpCF8q9Ut29jZPVfhOE0o%3D&xsec_source=pc_search) | 小红书 帖子 | niuniucoder | 2026年10月26日 |
| 29 | [十一月Amazon oa轻松pass](https://www.xiaohongshu.com/explore/6ae76795000000002501c534?xsec_token=YBv_lTQdVu38yoMYhEMoyyryw8Ogdzs-fV7eBlYiwup7g%3D&xsec_source=pc_search) | 小红书 帖子 | 精粹澳白 | 2026年11月1日 |
| 30 | [Amazon 27 intern OA 全AC](https://www.xiaohongshu.com/explore/6ae1b8ee000000002a031b94?xsec_token=YB-4rEbzkj0lpAqM0s00aWZhTY8yvUcH1cdwS7k4Aj5nA%3D&xsec_source=pc_search) | 小红书 帖子 | 内推小报童 | 2026年10月28日 |
| 31 | [11月份的第一场Amazon OA顺利通关](https://www.xiaohongshu.com/explore/6ae75dfd000000001e0153eb?xsec_token=YBv_lTQdVu38yoMYhEMoyyrxfmkE2BeJ6yzthyWWRVRv4%3D&xsec_source=pc_search) | 小红书 帖子 | oa vo通关王 | 2026年11月1日 |
| 32 | [9.8亚麻Amazon sde intern还是两道编程题](https://www.xiaohongshu.com/explore/6aa039970000000026017ffe?xsec_token=YBatLWGvKT5rS40IVUEjRUQJHvsWvUhBHWbS9qrf1yOR0%3D&xsec_source=pc_search) | 小红书 帖子 | 暴力解全部（接oa vo） | 2026年9月8日 |
| 33 | [7.27Amazon aicoding思路吃透](https://www.xiaohongshu.com/explore/6a677d15000000001102c4d5?xsec_token=YBMEpG0PxMVJeVcCm6M4Wf6IoOPjC93nRJcr9Lkh6nuXo%3D&xsec_source=pc_search) | 小红书 帖子 | Calvin | 2026年7月27日 |
| 34 | [OA/VO都不完美的亚麻intern面经](https://www.xiaohongshu.com/explore/67a426a9000000002a000a92?xsec_token=YBObarYKDpAzRmZKY5Q7KAsZw4EJVqtOwTp5S-3tH58mg%3D&xsec_source=pc_search) | 小红书 帖子 | 蒋老师带带我🦖 | 2025年2月6日 |
| 35 | [[面筋攒人品]面完Amazon感觉身边都是好人](https://www.xiaohongshu.com/explore/6ae06fbf000000002b01bab1?xsec_token=YBkRwD0RJ_-yGLOEWATAc3RhBxQJYRFSvIdwkBbsibH48%3D&xsec_source=pc_search) | 小红书 帖子 | Jerry学长敲代码中 | 2026年10月27日 |
| 36 | [10.15 Amazon亚麻sde intern 两轮顺利面经](https://www.xiaohongshu.com/explore/6ad0dd68000000001801afc4?xsec_token=YBK78jbRzrOXSEIV436CfjwgdbGu6tea4aZxs6Vs4ouV4%3D&xsec_source=pc_search) | 小红书 帖子 | 慕云树下 | 2026年10月15日 |
| 37 | [Amazon 27intern OA  轻轻松松AC](https://www.xiaohongshu.com/explore/6a6cb21300000000260370e4?xsec_token=YBQggM1bZes90IoyFeDPdp0axEKcOzDFz6Xu1cWrc2G3Y%3D&xsec_source=pc_search) | 小红书 帖子 | OA VO 实战 | 2026年7月31日 |
| 38 | [亚麻27summer OA 两题10min 一次秒](https://www.xiaohongshu.com/explore/6a70c04b00000000320317a2?xsec_token=YBsg_NN5xXCqLgjrof7Vw5QLdOn8yr-EEoVFce8EeolWs%3D&xsec_source=pc_search) | 小红书 帖子 | oa vo辅助来Offer | 2026年8月3日 |
| 39 | [Amazon summer intern waitlist](https://www.xiaohongshu.com/explore/69de92d0000000001b02265a?xsec_token=YBCFwwSmfqMY7M43N3TEDHGJJjfY_vyBNxceKM5J-FXoQ%3D&xsec_source=pc_search) | 小红书 帖子 | Puggo | 2026年4月14日 |
| 40 | [亚麻vo过经](https://www.xiaohongshu.com/explore/69de032e00000000230114ee?xsec_token=YBCFwwSmfqMY7M43N3TEDHGD-3VJpsJXfMCw1_HNYk-Kg%3D&xsec_source=pc_search) | 小红书 帖子 | 一颗草莓 | 2026年4月14日 |
| 41 | [亚麻intern vo（已offer）](https://www.xiaohongshu.com/explore/69dd955b0000000023020b50?xsec_token=YBCy1TT4DjiHsJuiJ6VnShcFQBWYgecwGoG6K1tST3nnc%3D&xsec_source=pc_search) | 小红书 帖子 | 南北绿豆（ng找工版） | 2026年4月14日 |
| 42 | [亚麻AS Intern - 25天上岸经验分享](https://www.xiaohongshu.com/explore/6811b0eb000000000b015ad7?xsec_token=YBAsO_xdfcQIw4MGBRBids3q7sQrc3P-cVxbQhZZCEHec%3D&xsec_source=pc_search) | 小红书 帖子 | 才不是至尊宝 | 2025年4月30日 |
| 43 | [Amazon intern vo准备心得](https://www.xiaohongshu.com/explore/67d8c3cc000000001d027bf9?xsec_token=YBfEYhWlz6piCY-eaVq6kqU6GA6Jj4Xy3MeVFPwo0FtFA%3D&xsec_source=pc_search) | 小红书 帖子 | 东耕西牧 | 2025年3月18日 |
| 44 | [亚麻Intern VO前，我只刷了这38道leetcode](https://www.xiaohongshu.com/explore/67d3d34c000000001d02e390?xsec_token=YB418uaxPI5MnDvrNWVQwi4w7WSVwYf__9ZE3WpWn4B4w%3D&xsec_source=pc_search) | 小红书 帖子 | 欣欣欣 | 2025年3月14日 |
| 45 | [亚麻Amazon intern 面经（Offer版）](https://www.xiaohongshu.com/explore/67cd06db000000000e004eb2?xsec_token=YBp7jHYh6GAmDXXNtEUQV0IY23NNB-DZ2SHQ15QRP4bdA%3D&xsec_source=pc_search) | 小红书 帖子 | Sulight | 2025年3月9日 |
| 46 | [Amazon intern vo tl + 面经](https://www.xiaohongshu.com/explore/67d89484000000001e003c6a?xsec_token=YBfEYhWlz6piCY-eaVq6kqUxyoBwcSUDNUlBLs6c8v9Dk%3D&xsec_source=pc_search) | 小红书 帖子 | 东耕西牧 | 2025年3月17日 |
| 47 | [Amazon intern面经分享](https://www.xiaohongshu.com/explore/67e34706000000000302a1ae?xsec_token=YBK8cQA0HxPkvg1dsjKdM8T-aXwGJ9qdRBtpvJR66KSS8%3D&xsec_source=pc_search) | 小红书 帖子 | Capy贝贝 | 2025年3月26日 |
| 48 | [Amazon SDE Intern已过，复盘+题目总结](https://www.xiaohongshu.com/explore/68dab4b400000000130150d2?xsec_token=YBhHiGeJh5vtNsbGT5-cRdJ3Z_FvPTMhPC_jcBU8A4Too%3D&xsec_source=pc_search) | 小红书 帖子 | 我们不生产代码 | 2025年9月29日 |
| 49 | [贡献一个Amazon SDE微过面经](https://www.xiaohongshu.com/explore/6ae1a10e0000000026000a3c?xsec_token=YB8k4RbxmS7nxfHUcaGPc8nKaWmvu5Vizxe4vcTd3DGog%3D&xsec_source=pc_search) | 小红书 帖子 | Alpha Cathy羊 | 2026年10月28日 |
| 50 | [最鲜Amazon 三轮VO   面经分享](https://www.xiaohongshu.com/explore/68d2dd79000000001301e04c?xsec_token=YBNBYYiEwXPCaGQTdK_3FtwseKUqKzU1Qko66n_vvGJBo%3D&xsec_source=pc_search) | 小红书 帖子 | oavo克星 | 2025年9月23日 |
| 51 | [【AI Research实习4/5】Amazon！面经与时间线](https://www.xiaohongshu.com/explore/69f6a81d00000000350285a4?xsec_token=YBViX11JEFZ6WZX6bfu7hHZOfUIU87rpelPHM2sRvy7cw%3D&xsec_source=pc_search) | 小红书 帖子 | Ye Yuan 袁野 McGill & Mila | 2026年5月3日 |
| 52 | [10.25 最新亚麻 coding&ai coding分享~](https://www.xiaohongshu.com/explore/6ade01d2000000002c01abf8?xsec_token=YBhlJpqINwhxad7mZz6_l8ZZSmgAScYYwlpCeCRwgAAjc%3D&xsec_source=pc_search) | 小红书 帖子 | oavo秒杀者 | 2026年10月25日 |
| 53 | [Amazon面试26ng新鲜出炉](https://www.xiaohongshu.com/explore/6a5e2adf000000000f032746?xsec_token=YBpsE1KBHhx1m3TTef1yAfqPeTP-fQ9j_Nmm_OBopp9VY%3D&xsec_source=pc_search) | 小红书 帖子 | 吃香蕉不吐葡萄皮的樱桃小丸子 | 2026年7月20日 |
| 54 | [亚麻aicoding OA，别来这傻瓜题了😴](https://www.xiaohongshu.com/explore/6a70cb6b000000002403edcb?xsec_token=YBqE0jNIhjVnb13kjqE3TY0hoMJzIlTQc5iA-4vhM0q4w%3D&xsec_source=pc_search) | 小红书 帖子 | oa vo辅助 | 2026年8月3日 |
| 55 | [亚麻OA，aicoding这么多场都是这么pass的](https://www.xiaohongshu.com/explore/6a41474b0000000006033980?xsec_token=YBkUVqk0BGUFeyvM1EvFIPFa__5yR5VReW14uKL_zlkx0%3D&xsec_source=pc_search) | 小红书 帖子 | OA超人 | 2026年6月28日 |
| 56 | [9.2亚麻Amazon sde 26ng aicoding OA](https://www.xiaohongshu.com/explore/6a998e9a000000002603b778?xsec_token=YBGt1E4aLzYtgeD3CMUPSCwVtUxR3_cBCTH3WrX-NuuhM%3D&xsec_source=pc_search) | 小红书 帖子 | 昨日下雨 | 2026年9月3日 |
| 57 | [亚麻oa 两道简单粗暴题](https://www.xiaohongshu.com/explore/6a81dbdf000000003501410c?xsec_token=YBsnv4L-F2x0YTqvvJGT-4J-AYosvCwgS_BlGeY7aDu5M%3D&xsec_source=pc_search) | 小红书 帖子 | Offer Hunter | 2026年8月16日 |
| 58 | [亚麻 26intern OA 新题](https://www.xiaohongshu.com/explore/691bae52000000001b02287d?xsec_token=YBI6_8xzxsK3kq8HDOOsd1FHvZIHBxZtm2Oqfgn59FUe4%3D&xsec_source=pc_search) | 小红书 帖子 | VO辅助了吗 | 2025年11月17日 |
| 59 | [亚麻OA coding 能挂吗](https://www.xiaohongshu.com/explore/6aa1cf890000000029018adc?xsec_token=YB5USyjNJoRG5lO6QZew33QaxANCxQKq_0Sf_Qi240owc%3D&xsec_source=pc_search) | 小红书 帖子 | Offer Hunter | 2026年9月9日 |
| 60 | [5.13亚麻26ng oa ai coding新面经](https://www.xiaohongshu.com/explore/6a05a9210000000007011a7f?xsec_token=YBqbIQ90Wd0ab_vQpd6bdhoEJkGcOi6JiI9ZJk2xkw43g%3D&xsec_source=pc_search) | 小红书 帖子 | USACodingOAVO | 2026年5月14日 |
| 61 | [9.5刚刚结束 亚麻27intern research OA](https://www.xiaohongshu.com/explore/6a9c22060000000012002a9a?xsec_token=YBf0YvS6KbsjUIEmZCKeIJrIUMmMroBgPUuyqrWaQzxgg%3D&xsec_source=pc_search) | 小红书 帖子 | oa vo辅助来Offer | 2026年9月5日 |
| 62 | [热乎乎的亚麻OA来了，不客气](https://www.xiaohongshu.com/explore/68b86280000000001b030a3f?xsec_token=YBQiID7qX5zi_8PwaI8q9PexuqBRupW2RtMXYw8fADIZs%3D&xsec_source=pc_search) | 小红书 帖子 | Alan | 2025年9月3日 |
| 63 | [救一下还没做亚麻OA的NG（附题目汇总](https://www.xiaohongshu.com/explore/69675d4a0000000022020293?xsec_token=YBCJe61LMcW_9JNaotpqsj9ybvqi1kAVpBKvaXFwG-U8c%3D&xsec_source=pc_search) | 小红书 帖子 | ItsAnnie | 2026年1月14日 |
| 64 | [亚麻oa 编程部分是这样](https://www.xiaohongshu.com/explore/6ad87202000000002a0112b8?xsec_token=YBUspXDBvJdHNL72fu8oxqph3nyXe5doLPcxMqnP6g_oE%3D&xsec_source=pc_search) | 小红书 帖子 | 墨染星辰 | 2026年10月21日 |
| 65 | [Amazon面试微过，我算是见识到难度了](https://www.xiaohongshu.com/explore/676a7112000000000800e3e5?xsec_token=YByfQlsw9JyOBdcBZ3U3gl9B0QN2r_6g7N2L2PFpOCk24%3D&xsec_source=pc_search) | 小红书 帖子 | Keira in AU | 2024年12月24日 |
| 66 | [1.27 Amazon VO 挂经](https://www.xiaohongshu.com/explore/697bf675000000002202ed36?xsec_token=YBkfFl9NCjimx6LZtmDZBaxYqMFghc-Nvpsi0OM7arl7I%3D&xsec_source=pc_search) | 小红书 帖子 | 火星来的黑煤球Lynn | 2026年1月30日 |
| 67 | [两轮亚麻vo经验（已挂）](https://www.xiaohongshu.com/explore/69e43e0600000000210072f1?xsec_token=YBIu7-OXGr36zwzgYL5KtmM5Ase9UyiJGleJinDF8LIQc%3D&xsec_source=pc_search) | 小红书 帖子 | 尊嘟假嘟54 | 2026年4月19日 |
| 68 | [亚麻sde intern offer timeline +面经](https://www.xiaohongshu.com/explore/69fb0081000000001e00dadd?xsec_token=YBm771UhpR3gtiXlPp5bYhLkjm0MWy6_flW91DqdyExU0%3D&xsec_source=pc_search) | 小红书 帖子 | KeeevinW | 2026年5月6日 |
| 69 | [Amazon SDE OA 2026, looking for recent experiences.](https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/) | Reddit 帖子 | Additional_Guess_981 | 2026年10月3日 |
| 70 | [Amazon SDE OA 2026 – Advice from candidates who cleared OA and got interviews/offers?](https://www.reddit.com/r/leetcode/comments/1uae6fp/amazon_sde_oa_2026_advice_from_candidates_who/) | Reddit 帖子 | AdJust206 | 2026年6月19日 |
| 71 | [Amazon SDE 2026 OA — Passed all DSA tests but only 1 AI coding test. Anyone get an interview? [Job ID: 3177934]](https://www.reddit.com/r/amazonsdeprep/comments/1xfx4y4/amazon_sde_2026_oa_passed_all_dsa_tests_but_only/) | Reddit 帖子 | Middle-Bad-4442 | 2026年10月26日 |
| 72 | [Amazon OA Completed – Passed All Test Cases, How Long Until Interview Invite?](https://www.reddit.com/r/leetcode/comments/1xiz6uc/amazon_oa_completed_passed_all_test_cases_how/) | Reddit 帖子 | Kitchen_Level7240 | 2026年10月29日 |
| 73 | [Amazon SDE intern interview experience](https://www.reddit.com/r/amazonsdeprep/comments/1wakr2i/amazon_sde_intern_interview_experience/) | Reddit 帖子 | Klutzy-Comment-3307 | 2026年9月8日 |
| 74 | [Amazon SDE Intern Interview Experience — 2000+ DSA/CP Problems, Multiple AI/Full-Stack Projects, Still Completely Choked](https://www.reddit.com/r/amazonsdeprep/comments/1wla7v7/amazon_sde_intern_interview_experience_2000_dsacp/) | Reddit 帖子 | Spiritual-Double-889 | 2026年9月20日 |
| 75 | [Amazon interview exp \|\| APAC \|\| SDE intern - 6m \|\| Round 2](https://www.reddit.com/r/leetcode/comments/1wdd1jf/amazon_interview_exp_apac_sde_intern_6m_round_2/) | Reddit 帖子 | Lumpy-Town2029 | 2026年9月11日 |
| 76 | [Amazon SDE Intern 2027 OA Experience — What are my chances for an interview?](https://www.reddit.com/r/leetcode/comments/1vgsv78/amazon_sde_intern_2027_oa_experience_what_are_my/) | Reddit 帖子 | kadli_vinod | 2026年8月6日 |
| 77 | [How long between the OA and interview for Amazon SDE Intern summer 2027?](https://www.reddit.com/r/csMajors/comments/1xhymhx/how_long_between_the_oa_and_interview_for_amazon/) | Reddit 帖子 | Deep-Dragonfly-3342 | 2026年10月28日 |
| 78 | [I have an OA for Amazon SDE Intern. How do I ace it?](https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/) | Reddit 帖子 | Prathyush04 | 2026年8月2日 |
| 79 | [Amazon SDE-1 Intern 2027 OA Repository Round - Best test run or final submission?](https://www.reddit.com/r/leetcode/comments/1vhy9y6/amazon_sde1_intern_2027_oa_repository_round_best/) | Reddit 帖子 | Pure_Personality_346 | 2026年8月7日 |
| 80 | [New Amazon SDE OA Format: Coding, AI Assistant, Work Simulation, and Work Style](https://www.reddit.com/r/LeetcodeChallenge/comments/1vjzo2l/new_amazon_sde_oa_format_coding_ai_assistant_work/) | Reddit 帖子 | nian2326076 | 2026年8月9日 |
| 81 | [Amazon OA 2026](https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/) | Reddit 帖子 | Consistent-Try-379 | 2026年10月27日 |
| 82 | [Amazon SDE-1 Intern Interview Experience: Was He Testing My Stress Tolerance or Just Hating?](https://www.reddit.com/r/Btechtards/comments/1xk3naj/amazon_sde1_intern_interview_experience_was_he/) | Reddit 帖子 | AmIWeird567 | 2026年10月31日 |
| 83 | [Amazon SDE intern fall interview experience (offer or not??)](https://www.reddit.com/r/amazonemployees/comments/1ul4az3/amazon_sde_intern_fall_interview_experience_offer/) | Reddit 帖子 | Smooth-Buddy-1391 | 2026年7月2日 |
| 84 | [Amazon SDE Intern 6M – 2027 Batch: How long did your offer take?](https://www.reddit.com/r/leetcode/comments/1wtxh1t/amazon_sde_intern_6m_2027_batch_how_long_did_your/) | Reddit 帖子 | lucifer01__ | 2026年9月30日 |
| 85 | [I have an OA for Amazon SDE Intern. How do I ace it?](https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p17wx8o/) | Reddit 评论 | AccountantOk9584 | 2026年8月2日 |
| 86 | [I have an OA for Amazon SDE Intern. How do I ace it?](https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p18e848/) | Reddit 回复 | CaseOk9459 | 2026年8月2日 |
| 87 | [I have an OA for Amazon SDE Intern. How do I ace it?](https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p1bqz9t/) | Reddit 回复 | AccountantOk9584 | 2026年8月2日 |
| 88 | [I have an OA for Amazon SDE Intern. How do I ace it?](https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p17y744/) | Reddit 回复 | AccountantOk9584 | 2026年8月2日 |
| 89 | [I have an OA for Amazon SDE Intern. How do I ace it?](https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p184756/) | Reddit 评论 | Universal_Meme | 2026年8月2日 |
| 90 | [I have an OA for Amazon SDE Intern. How do I ace it?](https://www.reddit.com/r/leetcode/comments/1vdc8yg/i_have_an_oa_for_amazon_sde_intern_how_do_i_ace_it/p19832t/) | Reddit 回复 | Universal_Meme | 2026年8月2日 |
| 91 | [Amazon SDE OA 2026, looking for recent experiences.](https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdnbf7a/) | Reddit 评论 | TheGlobalMonarch | 2026年10月3日 |
| 92 | [Amazon SDE OA 2026, looking for recent experiences.](https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdocdzk/) | Reddit 评论 | Far_Tune_3045 | 2026年10月3日 |
| 93 | [Amazon SDE OA 2026, looking for recent experiences.](https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdog5xl/) | Reddit 评论 | Embarrassed_East_507 | 2026年10月3日 |
| 94 | [Amazon SDE OA 2026, looking for recent experiences.](https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/peie87y/) | Reddit 评论 | Mythicchronos | 2026年10月7日 |
| 95 | [Amazon SDE OA 2026, looking for recent experiences.](https://www.reddit.com/r/leetcode/comments/1wwsmeu/amazon_sde_oa_2026_looking_for_recent_experiences/pdnx5ho/) | Reddit 评论 | Various-Mine-8642 | 2026年10月3日 |
| 96 | [Amazon OA 2026](https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/19rqv4j0k6iap/) | Reddit 评论 | EnvironmentalNeck352 | 2026年10月27日 |
| 97 | [Amazon OA 2026](https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/19rr2zy8qqr6t/) | Reddit 评论 | Radiant_Banana3786 | 2026年10月27日 |
| 98 | [Amazon OA 2026](https://www.reddit.com/r/leetcode/comments/1xh130w/amazon_oa_2026/19rvvbclcry8w/) | Reddit 回复 | eternalhero123 | 2026年10月30日 |
| 99 | [Amazon SDE Intern 2027 OA Experience — What are my chances for an interview?](https://www.reddit.com/r/leetcode/comments/1vgsv78/amazon_sde_intern_2027_oa_experience_what_are_my/19rwqbn52dajl/) | Reddit 评论 | AccomplishedTwist296 | 2026年10月31日 |
