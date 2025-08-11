## TaskController
题目 1：简单任务管理 API
1. GET /tasks → 返回任务列表（模拟数据即可）
2. POST /tasks → 新增任务（标题、描述、状态）
3. 数据存内存即可
4. 返回 JSON，包含错误处理


## ItemController
题目 2：分页查询 API
1. GET /items?page=1&limit=10 → 返回对应页的数据
2. 数据可用本地数组模拟 50 条
3. 返回格式包含 page, limit, total, items


题目 5：JSON 数据过滤 API
1. GET /search?keyword=xxx → 从本地 JSON 数据中过滤 title 包含关键字的记录
2. 关键字大小写不敏感

## StatsController
题目 6：统计 API
1. 本地模拟一组订单数据（id, price, status）
2. GET /stats → 返回总订单数、总收入、按状态统计数量


## FileUploadController
题目 4：文件上传 API
1. POST /upload → 接收文件并保存到本地 uploads/ 文件夹
2. 返回文件访问 URL（假设本地静态文件可访问）
3. 支持最大文件 5MB 限制

## AuthController
题目 3：JWT 登录认证
1. POST /login → 输入用户名和密码，返回 JWT
2. GET /profile → 需要携带 JWT 才能访问，返回用户信息
3. 用户数据可写死在代码里（如 admin/123456）

