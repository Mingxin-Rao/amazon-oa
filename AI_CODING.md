# AI Coding（第二题）高频场景整理

格式：60 分钟，一个已有的全栈代码库，通常 6 个测试用例。开考前选 Spring Boot / Django / Node，选定后不能换。平台内置 AI 助手，能力较弱，只给提示。

做法：不用通读代码库，先跑测试，按失败用例定位，沿 Controller → Service → Model/DB → DTO 一层层查。常见的是低级错误：URL 少斜杠、缺空指针检查、条件写反、字段名写错、漏了 save。

## MovieDB

| 场景 | 常见 Bug / 要补的逻辑 |
|---|---|
| 关注 + 通知（Follow / Notification / AdminMovie） | 关注没有 save 进 Follow 表；重复关注、取消不存在的关注没校验；电影从 upcoming 发布时没给关注其演员的用户生成通知；未读数没限定当前用户和 `is_read = false`；查看后没标为已读 |
| CustomList 增删电影 | Service 层没校验 user / movie / list 是否存在；没查重复和归属；修改后没 save；Controller 没按错误类型返回 400 / 404 |
| searchMovies 搜索 | 搜索区分大小写、只支持完整匹配、All / Title / Celebs 过滤器不生效；进阶版要求关键词跨字段匹配，叠加类型、评分、年份、导演、编剧筛选，按 rating 降序、同分按 popularity 降序 |
| get_recommendations 推荐 | 空状态应为 rated 和 watched 都为空；只取 rating ≥ 7.0；来源字段写错；没去重；没按 score 倒序取前 10 |

## Issue Tracker

| 场景 | 常见 Bug / 要补的逻辑 |
|---|---|
| 创建 Issue / Sub-Issue（`POST /api/issues`） | 没校验 title、team、parentIssue；assignee 查不到应置空；编号应按 team 生成 `TEAM_KEY-序号`；DTO 漏字段；model 漏 `is_subissue` / `parent_id`；create 返回 null；status 默认值错导致 board 查不到 |
| 评论创建 / 编辑 | 创建要校验内容、issue、当前用户，并记录一条活动；编辑要先查评论存在，再查当前用户是作者，更新后设 `isEdited = true`，转 DTO 返回 |

## 其他

| 场景 | 常见 Bug |
|---|---|
| sendMoney 转账 | 账户更新顺序反了；起止时间参数传反；limit 求和用错字段 |

## 状态码速查

| 码 | 什么时候用 |
|---|---|
| 400 Bad Request | 参数缺失或非法（空标题、空评论内容） |
| 401 Unauthorized | 未登录 |
| 403 Forbidden | 已登录但无权限（编辑别人的评论） |
| 404 Not Found | 资源不存在（team、parent issue、评论、电影） |
