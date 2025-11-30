# 抖音简版「经验频道」Demo（Android Kotlin）

本项目实现了一个高仿抖音“经验频道”（经验流）的 Android Demo，包括瀑布流布局、点赞交互、下拉刷新、上拉加载更多、布局动态切换等功能。

---

##  项目功能概述

### 1. 双列瀑布流布局
使用 `StaggeredGridLayoutManager` 实现类似小红书/抖音的瀑布流效果，支持不同高度图片，多列自然排布。

###  2. 经验卡片 UI
每个卡片包含：
- 封面图片（网络加载）
- 标题内容
- 用户头像 + 用户名
- 点赞按钮 + 点赞数量

UI 简洁类似“抖音经验”卡片风格。

###  3. 点赞交互
- 点击星形按钮可点赞/取消点赞
- 点赞数量实时变化
- 使用数据驱动 UI，滚动时不会丢失状态

### 4. 下拉刷新
- 使用 `SwipeRefreshLayout` 实现下拉刷新
- 新生成 Mock 数据并刷新界面

### 5. 上拉加载更多（分页）
- 滑动到底部自动加载下一页数据
- 模拟网络延迟与真实分页体验
- 使用 `MockDataSource.loadPage(page)` 生成新数据

### 6. 动态切换布局（加分项）
通过右上角菜单支持：
- 双列瀑布流模式
- 单列大图模式

切换后自动滚动到顶部，体验完全不卡顿。

### 7. Mock 数据源
- 使用随机图片服务（picsum + pravatar）模拟真实内容流
- 每条数据都动态生成，体验更真实

---

## 技术栈

| 技术                       | 用途               |
| -------------------------- | ------------------ |
| Kotlin                     | 开发语言           |
| RecyclerView               | 内容列表展示       |
| StaggeredGridLayoutManager | 瀑布流布局         |
| SwipeRefreshLayout         | 下拉刷新           |
| Material Toolbar           | 标题栏 + 菜单按钮  |
| Glide                      | 网络图片加载与缓存 |
| CardView                   | 卡片 UI 容器       |

---

## 项目结构

app/
 ├─ java/com.example.tiktokexperience/
 │    ├─ MainActivity.kt          // 主页面：加载、刷新、分页、切换布局
 │    ├─ ExperienceAdapter.kt     // RecyclerView Adapter：绑定数据 & 点赞逻辑
 │    ├─ MockDataSource.kt        // 模拟网络接口（数据分页）
 │    ├─ ExperienceItem.kt        // 数据模型
 │
 └─ res/
 ├─ layout/
 │    ├─ activity_main.xml   // Toolbar + SwipeRefreshLayout + RecyclerView
 │    └─ item_experience.xml // 单个卡片布局
 │
 ├─ menu/
 │    └─ main_menu.xml       // 布局切换按钮菜单