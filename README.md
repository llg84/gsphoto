# GS相片 · Splat Photo

把照片在空间里看成立体。GS相片是一个 PICO 全空间（Full Space）应用：在同一个 Stage 里浏览相册、查看 2D 照片，并在端侧用 SHARP 模型把单张照片推理成 3D 高斯点云（3DGS），点云可以直接放大到真实尺寸、绕你旋转和缩放。

- 平台：PICO OS 6（PICO Spatial SDK 6.3.4 / BOM 6.3.4）
- 语言：Kotlin + Jetpack Compose（SpatialUI）
- 包名：`io.github.gsphoto`，版本 1.0.1
- 仅支持 `arm64-v8a`

## 功能

**媒体库**
- 内置 10 组预置样例（`samples/assets` 的 s01~s10，每组一张原图 + 一份已生成好的 PLY 点云），首次启动复制到应用私有目录。
- 本地相册按文件夹筛选；设置页里可以添加/移除文件夹（应用内目录浏览，不跳外部文件选择器）。

**查看与生成**
- 窗口态：照片面板与 Portal 同心同尺寸，2D 照片和点云窗口对齐；点云由 PortalWorld 承载真实深度。
- 端侧生成：SHARP 管线（QNN HTP 后端，`libsharp_qnn.so`）加载 5 个预编译模型 `pe / ie / rest_a / rest_b / rest_c`，离线把照片转成 3DGS，不依赖网络。
- 放大态：无框真实尺寸点云 + VR180 黑底半球渐变背景（不透明球冠 + 透明渐变环），点云背后保持实心黑底不透视。
- 放大态内切换缩略图保持点云/放大状态；目标照片没有点云时回退到窗口平面模式。

**放大态交互**

| 输入 | 操作 | 行为 |
|---|---|---|
| 双手捏合 | 缩放 | 绕模型中心缩放（0.25× ~ 4×） |
| 双手捏合 | 旋转 | 只绕用户位置的竖直轴偏航旋转 |
| 双手捏合 | 平移 | 跟手平移，带小抖动与异常跳变滤波 |
| 摇杆（左右手均可） | 上下推 | 上推缩小/推远，下拉放大/拉近 |
| 摇杆（左右手均可） | 左右推 | 绕用户竖直轴旋转；斜推过多时不响应，按主轴取上下或左右 |
| 扳机长按 | 移动手柄 | 跟手平移（与手势手感对齐，3× 增益） |
| 扳机短按 | 点击 | 工具栏隐藏时显示；工具栏显示时点空白隐藏，点按钮不误隐藏 |
| A / X | 复位 | 回到默认摆放（真实尺寸 + 眼在相机位） |

- 放大态不再使用 3D 返回按钮，改用底部工具栏（返回、全屏/收起、点云开关、缩略图）；挂在头位锚点，默认显示在头前下方，点击空白或扳机短按切换显隐，放大态内切图位置固定。
- 工具栏显示时屏蔽模型移动操作，避免和面板抢事件；隐藏后自动恢复。

**设置**
- 相册文件夹管理、显示语言（跟随系统 / 中文 / English）。

## 工程结构

仓库根目录即 Gradle 工程根，单 module：

```
.
├── app/                        Android 应用模块
│   └── src/main/
│       ├── java/               源码（io.github.gsphoto.*、com.sharp.qnn.*）
│       ├── res/                资源
│       ├── assets/qnn_skel/    QNN HTP 设备端 skel 库
│       └── jniLibs/arm64-v8a/  预编译原生库：libsharp_qnn.so、QNN 运行时、libomp.so、libc++_shared.so
├── samples/assets/             预置样例：s01~s10 的 jpg + ply
├── models/bin/                 预编译 QNN 模型分卷（*.bin.NN.pack）
├── licenses/                   第三方许可与通知文件
├── THIRD_PARTY_NOTICES.md      第三方声明与素材署名
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/libs.versions.toml
```

## 构建

要求：
- JDK 17、Gradle 8.13（wrapper 已带）
- Android SDK `compileSdk = 35`、`targetSdk = 35`、`minSdk = 35`、Build Tools 35.0.1
- 依赖仓库：`google()`、`mavenCentral()`、PICO Spatial SDK 所在的 Volcengine Maven（`https://artifact.bytedance.com/repository/Volcengine`）

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
```

- Debug APK：`app/build/outputs/apk/debug/app-debug.apk`
- Release APK：`app/build/outputs/apk/release/app-release-unsigned.apk`（未配置签名，发布时由平台签名）
- 安装：`adb install -r app/build/outputs/apk/debug/app-debug.apk`

## 模型与样例

**模型分卷**
`models/bin` 里的模型是 gzip 压缩后按 64MB 切分的分卷，命名 `<code>.bin.NN.pack`：

| 模型 | 原始大小 | 分卷数 | 压缩后 |
|---|---|---|---|
| `pe.bin` | 301MB | 4 | 194.6MB |
| `ie.bin` | 301MB | 4 | 194.6MB |
| `rest_a.bin` | 36MB | 1 | 28.6MB |
| `rest_b.bin` | 34MB | 1 | 15.3MB |
| `rest_c.bin` | 31MB | 1 | 14.8MB |

- 同一模型的分卷按文件名排序拼接后是**单个 gzip 流**（不是每卷独立 gzip）。
- 分卷通过 `sourceSets` 挂进 APK assets 根目录；`ModelStore.extractBundledModels()` 首次启动时按序拼接并流式解压到 `files/sharp_models/bin/`，先写 `.partial` 再 rename，实测 PICO 真机上 5 个模型合计约 4~5 秒。
- 未分卷的旧布局（assets 里直接放 `pe.bin` 等）仍然兼容。

**样例**
`samples/assets` 保留 10 组样例原图与 PLY（约 342MB），随 APK 打包，首次启动复制到应用私有目录；点云为已生成好的 SHARP 结果，不需要先跑推理。样例照片来自 Wikimedia Commons，作者、来源与许可见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。

## 原生库

- 预编译 `libsharp_qnn.so`（含 SHARP core、PLY 优化、QNN HTP 集成）、QNN 运行时（`libQnn*.so`）与 OpenMP 运行时 `libomp.so`、`libc++_shared.so` 一起放在 `app/src/main/jniLibs/arm64-v8a/`，Gradle 不再触发 CMake/NDK 构建。
- `app/src/main/cpp` 是本地原生源码参考（需要高通 QNN SDK 与外部 GaussSimplify 源码才能重新编译），已被 `.gitignore` 排除，不在本仓库中，也不参与构建。

## 交互实现要点

- 点云、黑底、命中盒都在 Stage 的 ECS 实体树里：`stageRoot → anchorRig（头水平位置+朝向）→ expandedViewRig / backdrop`；用户变换（缩放、偏航、平移）统一写进 `modelBasis` 的 `TransformComponent`，默认 identity 即“真实尺寸 + 眼在相机位”。
- 手势命中盒 `expandedHitProxy` 挂在 `expandedViewRig` 下，随模型旋转和平移更新但不随缩放变大，近面保持在用户前方 ≥1m，旋转任意角度后仍能捏合。
- 手势 `dragAmount` 是 SpatialView 局部（stage 世界系）像素增量，需要先经 `anchorRig` 四元数共轭转到锚点局部再累加；手柄扳机位移是世界坐标，两者按同一套坐标换算对齐。
- 黑底由不透明黑球冠（0~56°，OPAQUE，写深度）+ 透明渐变环（50°~90°，56~84° 渐隐）两层组成，随模型偏航同步旋转。

## 已知限制

- 仅支持 PICO 设备（QNN HTP）与 `arm64-v8a`，不支持模拟器推理。
- APK 约 875MB（模型压缩后约 449MB + 样例约 342MB + QNN 运行时与资源）。
- 手势平移按视图像素换算，手柄扳机平移按真实位移 3× 增益对齐手感，两者不是物理 1:1 映射。

## 许可与第三方声明

本仓库包含第三方模型、QNN 运行时、Android NDK 运行时和 Wikimedia Commons 样例素材。完整许可、归属声明、照片署名与修改说明见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)，许可副本位于 `licenses/`。

- SHARP 模型权重受 Apple Machine Learning Research Model License Agreement（AMLR）约束，仅限研究用途；`libsharp_qnn.so` 为 SHARP 代码的 QNN 移植，遵循 Apple SHARP 代码许可。
- QNN 运行时受 Qualcomm AI Stack License 约束，仅以目标码形式随应用分发。
- 样例照片与 PLY 点云按各自 CC 许可提供。
- 本仓库自身原创代码尚未声明开源许可。
