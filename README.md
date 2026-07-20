# Picture-View (图片浏览)

一个功能丰富的 Android 图片浏览应用，涵盖了多种 Android UI 布局、图片加载、网络请求和列表展示等核心技术，适合 Android 初学者学习和参考。

## 功能模块

| 模块 | 页面 | 说明 |
|------|------|------|
| 首页 | HomeFragment | 本地图片轮播图，自动滚动 + 指示圆点 + 标题切换动画 |
| 图片 | PictureFragment | 网络图片轮播图，通过 URL 加载网络图片 |
| 功能 | ConfigFragment | 功能入口集合页面 |
| 我的 | MyFragment | 个人资料展示页面 |

### 功能页面详情

| 功能 | 对应 Activity | 实现要点 |
|------|--------------|---------|
| 线性布局 | [XianxinActivity](app/src/main/java/com/xgd/man/XianxinActivity.java) | LinearLayout 排列、layout_weight 权重分配 |
| 相对布局 | [XiangduiActivity](app/src/main/java/com/xgd/man/XiangduiActivity.java) | RelativeLayout 相对定位、layout_below/toEndOf |
| 轮播图 2.0 | [ViewPager2Activity](app/src/main/java/com/xgd/man/ViewPager2Activity.java) | ViewPager2 + RecyclerView.Adapter + 自动滚动 |
| 图片列表 | [ImageListActivity](app/src/main/java/com/xgd/man/ImageListActivity.java) | RecyclerView 单列列表 + Glide 加载网络图片 |
| 双列列表 | [DoublelistActivity](app/src/main/java/com/xgd/man/DoublelistActivity.java) | GridLayoutManager 双列网格布局 |
| 下拉壁纸 | [SwaplistActivity](app/src/main/java/com/xgd/man/SwaplistActivity.java) | SwipeRefreshLayout + 分页加载 + PhotoView 放大预览 |
| 本地轮播 | [MyActivity](app/src/main/java/com/xgd/man/MyActivity.java) | ViewPager + 本地 drawable 资源图片 |
| 网络轮播 | [WangluoActivity](app/src/main/java/com/xgd/man/WangluoActivity.java) | ViewPager + 网络图片 + 标题切换动画 |

## 技术栈

| 技术 | 版本 | 用途 |
|------|------|------|
| Java | - | 开发语言 |
| ViewPager | - | 传统轮播图实现 |
| ViewPager2 | 1.0.0 | 新版轮播图实现 |
| RecyclerView | - | 列表展示 |
| Glide | 4.16.0 | 图片异步加载与缓存 |
| OkHttp | 4.12.0 | HTTP 网络请求 |
| Gson | 2.10.1 | JSON 数据解析 |
| SwipeRefreshLayout | 1.1.0 | 下拉刷新 |
| PhotoView | 2.3.0 | 图片手势缩放预览 |
| Material Design | 1.14.0 | 底部导航栏 (BottomNavigationView) |
| ViewBinding / DataBinding | - | 视图绑定与数据绑定 |

## 项目结构

```
Picture-View/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/xgd/man/
│   │   │   │   ├── MainActivity.java              # 主界面 - ViewPager2 + BottomNavigation
│   │   │   │   ├── ViewPagerAdapter.java           # 主界面 Fragment 状态适配器
│   │   │   │   │
│   │   │   │   ├── HomeFragment.java               # 首页 - 本地轮播图 (ViewPager)
│   │   │   │   ├── PictureFragment.java            # 图片 - 网络轮播图 (ViewPager)
│   │   │   │   ├── ConfigFragment.java             # 功能 - 功能入口集合
│   │   │   │   ├── MyFragment.java                 # 我的 - 个人资料
│   │   │   │   │
│   │   │   │   ├── MyAdapter.java                  # 本地轮播图适配器
│   │   │   │   ├── WangluoAdapter.java             # 网络轮播图适配器
│   │   │   │   ├── ViewPager2Adapter.java          # ViewPager2 轮播图适配器
│   │   │   │   ├── ImageListAdapter.java           # 图片列表适配器
│   │   │   │   ├── DoublelistAdapter.java          # 双列列表适配器
│   │   │   │   ├── SwaplistAdapter.java            # 壁纸列表适配器
│   │   │   │   │
│   │   │   │   ├── MyActivity.java                 # 本地轮播图 Activity
│   │   │   │   ├── WangluoActivity.java            # 网络轮播图 Activity
│   │   │   │   ├── ViewPager2Activity.java         # ViewPager2 轮播图 Activity
│   │   │   │   ├── ImageListActivity.java          # 图片列表 Activity
│   │   │   │   ├── DoublelistActivity.java         # 双列列表 Activity
│   │   │   │   ├── SwaplistActivity.java           # 下拉壁纸 Activity
│   │   │   │   ├── XianxinActivity.java            # 线性布局示例 Activity
│   │   │   │   └── XiangduiActivity.java           # 相对布局示例 Activity
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── layout/              # 布局文件 (15个)
│   │   │   │   ├── drawable/            # 图片资源 + 形状定义
│   │   │   │   ├── menu/                # 底部导航菜单
│   │   │   │   ├── mipmap*/             # 应用图标
│   │   │   │   └── values/              # 字符串、颜色、主题
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │   │
│   │   ├── test/                        # 单元测试
│   │   └── androidTest/                 # 仪器化测试
│   │
│   └── build.gradle                     # 模块构建配置
│
├── build.gradle                         # 项目级构建配置
├── settings.gradle                      # 项目设置
├── gradle.properties                    # Gradle 属性
├── gradle/
│   ├── libs.versions.toml               # 版本目录
│   └── wrapper/                         # Gradle Wrapper
└── README.md                            # 项目说明
```

## 核心实现亮点

### 1. 轮播图自动滚动
- 使用 `Handler.postDelayed(Runnable)` 实现定时自动翻页
- 触摸时暂停滚动，松开后恢复（`OnTouchListener` 监听 `ACTION_DOWN`/`ACTION_UP`）
- 标题文字淡入淡出动画（`ObjectAnimator` 控制 alpha 透明度）

### 2. 图片加载
- 本地图片：直接通过 `R.drawable.xxx` 资源 ID 加载
- 网络图片：使用 **Glide** 图片加载库，自动缓存和异步加载
- 壁纸预览：使用 **PhotoView** 实现手势缩放、双指放大

### 3. 网络请求
- 使用 **OkHttp** 发送 HTTP 请求
- 使用 **Gson** 解析 JSON 数据
- 在子线程中执行网络请求，通过 `runOnUiThread()` 更新 UI

### 4. 下拉刷新与分页
- **SwipeRefreshLayout** 实现下拉刷新，切换不同分类
- RecyclerView 滚动监听实现上拉加载更多（分页加载）
- 自动检测可用分类 ID（cid），优雅处理网络异常

### 5. 多种布局方式
- **LinearLayout** - 线性排列，权重分配
- **RelativeLayout** - 相对定位，层叠布局
- **GridLayoutManager** - 双列网格列表
- **DataBinding** - 视图与数据绑定

## 构建要求

| 环境 | 要求 |
|------|------|
| Android Studio | 最新稳定版 |
| Gradle | 9.4.1+ |
| compileSdk | 36 |
| minSdk | 33 |
| targetSdk | 36 |
| Java | 11 |

## 快速开始

```bash
# 1. 克隆仓库
git clone https://github.com/marryme1314/Picture-View.git

# 2. 使用 Android Studio 打开项目（File → Open → 选择项目目录）

# 3. 等待 Gradle 同步完成

# 4. 连接设备或启动模拟器，点击 Run 运行
```

## 截图

> 目前暂无截图，欢迎贡献。

## 依赖清单

```gradle
// app/build.gradle 中的主要依赖
dependencies {
    // AndroidX
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.viewpager2:viewpager2:1.0.0'
    implementation 'androidx.swiperefreshlayout:swiperefreshlayout:1.1.0'
    implementation 'androidx.activity:activity-ktx:1.13.0'

    // Material Design
    implementation 'com.google.android.material:material:1.14.0'

    // Navigation
    implementation 'androidx.navigation:navigation-fragment:2.9.8'
    implementation 'androidx.navigation:navigation-ui:2.9.8'

    // Image Loading
    implementation 'com.github.bumptech.glide:glide:4.16.0'

    // Network
    implementation 'com.squareup.okhttp3:okhttp:4.12.0'
    implementation 'com.google.code.gson:gson:2.10.1'

    // Photo Viewer
    implementation 'com.github.chrisbanes:PhotoView:2.3.0'
}
```

## License

本项目仅用于学习和交流。
