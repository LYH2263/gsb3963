# 通信录管理系统 (Contact Management System)

本项目是一个现代化的全栈通信录管理系统，基于 Spring 6, MyBatis-Plus, Vue 3 和 Element Plus 构建，支持 100% 容器化部署。

## 🛠 技术栈
- **Frontend**: Vue 3 (Composition API) + Element Plus + Axios + Vite
- **Backend**: Spring Boot 3 + Spring Framework 6 + MyBatis-Plus + BCrypt
- **Database**: MySQL 8.0
- **Container**: Docker + Docker Compose

## 🚀 启动指南 (How to Run)
1. 确保 Docker Desktop 已启动。
2. 在项目根目录执行：
   ```bash
   docker compose up --build
   ```
3. 等待容器启动完成（包括数据库初始化健康检查）。

## 🔗 服务地址 (Services)
- **Frontend**: http://localhost:33963
- **Backend API**: http://localhost:13963/api
- **Database**: localhost:33306 (user: root / pass: root)

## 🧪 测试账号
- **Admin**: admin / password
- 也支持点击“立即注册”创建新账号。

---

## 🧪 核心功能验证 (Verification)
1. **注册登录**: 访问前端页面，输入 `admin/password` 登录，或注册新账号。
2. **列表展示**: 登录后自动加载示例联系人（由 `init.sql` 自动填充）。
3. **精准查询**: 在搜索框输入“张三”或“13800138000”，点击查询。
4. **模糊查询**: 在搜索框输入地址关键字（如“北京”），点击查询。
5. **增删改查**:
   - 点击“新增联系人”填写表单并提交。
   - 点击表格末尾的“编辑”修改信息。
   - 点击“删除”并确认（使用 UI 对话框）。
6. **表单校验**: 尝试提交空表单或不一致的密码，验证 Element Plus 的校验提示。
7. **UI 体验**: 享受磨砂玻璃质感、渐变背景和丝滑的交互动画。
