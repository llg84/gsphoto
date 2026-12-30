# 第三方声明与许可

本仓库（GS相片 · Splat Photo）包含以下第三方模型、原生库和样例素材。相关版权归原权利人所有，并按下列许可提供。

> 本仓库自身原创代码尚未声明开源许可（仓库中暂无 `LICENSE` 文件）。

## 1. Apple SHARP 代码许可

**适用文件**

- `app/src/main/jniLibs/arm64-v8a/libsharp_qnn.so`

**来源与修改说明**

- 上游代码：Apple `apple/ml-sharp`（<https://github.com/apple/ml-sharp>）。
- `libsharp_qnn.so` 是 SHARP 推理核心的 C++/QNN HTP 移植与预编译产物，针对 PICO 设备做了适配；对应 C/C++ 源码不在本仓库中。
- 上游代码以 Apple 自定义软件许可提供，允许使用、复制、修改和再分发；本仓库保留其版权与免责声明。许可全文见 [`licenses/Apple-SHARP-Code-License.txt`](licenses/Apple-SHARP-Code-License.txt)。
- 该代码许可不覆盖 SHARP 模型权重；模型权重适用第 2 节的 AMLR。

## 2. Apple Machine Learning Research Model（AMLR）

**适用文件**

- `models/bin/pe.bin.00.pack` ～ `pe.bin.03.pack`
- `models/bin/ie.bin.00.pack` ～ `ie.bin.03.pack`
- `models/bin/rest_a.bin.00.pack`、`rest_b.bin.00.pack`、`rest_c.bin.00.pack`
- `samples/assets/s01.ply` ～ `s10.ply`（模型输出）

**来源与修改说明**

- 上游基础模型：Apple `apple/Sharp`（<https://github.com/apple/ml-sharp>）。
- QNN 移植模型：`kjcpc/ML-Sharp-QNN`（<https://huggingface.co/kjcpc/ML-Sharp-QNN>）。
- 本仓库中的 QNN 模型文件来自 `kjcpc/ML-Sharp-QNN`，仅做了 gzip 压缩和 64MB 分卷（`.pack`），未重新训练或微调权重。
- `samples/assets/*.ply` 由上述 SHARP 模型对 `s01.jpg` ～ `s10.jpg` 推理生成，属于模型输出；同时作为源照片的衍生作品，按源照片的 CC 许可提供（见第 3 节）。

**归属声明**

> Apple Machine Learning Research Model is licensed under the Apple Machine Learning Research Model License Agreement.

**协议全文**

```text
Disclaimer: IMPORTANT: This Apple Machine Learning Research Model is
specifically developed and released by Apple Inc. ("Apple") for the sole purpose
of scientific research of artificial intelligence and machine-learning
technology. “Apple Machine Learning Research Model” means the model, including
but not limited to algorithms, formulas, trained model weights, parameters,
configurations, checkpoints, and any related materials (including
documentation).

This Apple Machine Learning Research Model is provided to You by
Apple in consideration of your agreement to the following terms, and your use,
modification, creation of Model Derivatives, and or redistribution of the Apple
Machine Learning Research Model constitutes acceptance of this Agreement. If You
do not agree with these terms, please do not use, modify, create Model
Derivatives of, or distribute this Apple Machine Learning Research Model or
Model Derivatives.

* License Scope: In consideration of your agreement to abide by the following
  terms, and subject to these terms, Apple hereby grants you a personal,
  non-exclusive, worldwide, non-transferable, royalty-free, revocable, and
  limited license, to use, copy, modify, distribute, and create Model
  Derivatives (defined below) of the Apple Machine Learning Research Model
  exclusively for Research Purposes. You agree that any Model Derivatives You
  may create or that may be created for You will be limited to Research Purposes
  as well. “Research Purposes” means non-commercial scientific research and
  academic development activities, such as experimentation, analysis, testing
  conducted by You with the sole intent to advance scientific knowledge and
  research. “Research Purposes” does not include any commercial exploitation,
  product development or use in any commercial product or service.

* Distribution of Apple Machine Learning Research Model and Model Derivatives:
  If you choose to redistribute Apple Machine Learning Research Model or its
  Model Derivatives, you must provide a copy of this Agreement to such third
  party, and ensure that the following attribution notice be provided: “Apple
  Machine Learning Research Model is licensed under the Apple Machine Learning
  Research Model License Agreement.” Additionally, all Model Derivatives must
  clearly be identified as such, including disclosure of modifications and
  changes made to the Apple Machine Learning Research Model. The name,
  trademarks, service marks or logos of Apple may not be used to endorse or
  promote Model Derivatives or the relationship between You and Apple. “Model
  Derivatives” means any models or any other artifacts created by modifications,
  improvements, adaptations, alterations to the architecture, algorithm or
  training processes of the Apple Machine Learning Research Model, or by any
  retraining, fine-tuning of the Apple Machine Learning Research Model.

* No Other License: Except as expressly stated in this notice, no other rights
  or licenses, express or implied, are granted by Apple herein, including but
  not limited to any patent, trademark, and similar intellectual property rights
  worldwide that may be infringed by the Apple Machine Learning Research Model,
  the Model Derivatives or by other works in which the Apple Machine Learning
  Research Model may be incorporated.

* Compliance with Laws: Your use of Apple Machine Learning Research Model must
  be in compliance with all applicable laws and regulations.

* Term and Termination: The term of this Agreement will begin upon your
  acceptance of this Agreement or use of the Apple Machine Learning Research
  Model and will continue until terminated in accordance with the following
  terms. Apple may terminate this Agreement at any time if You are in breach of
  any term or condition of this Agreement. Upon termination of this Agreement,
  You must cease to use all Apple Machine Learning Research Models and Model
  Derivatives and permanently delete any copy thereof. Sections 3, 6 and 7 will
  survive termination.

* Disclaimer and Limitation of Liability: This Apple Machine Learning Research
  Model and any outputs generated by the Apple Machine Learning Research Model
  are provided on an “AS IS” basis. APPLE MAKES NO WARRANTIES, EXPRESS OR
  IMPLIED, INCLUDING WITHOUT LIMITATION THE IMPLIED WARRANTIES OF
  NON-INFRINGEMENT, MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE,
  REGARDING THE APPLE MACHINE LEARNING RESEARCH MODEL OR OUTPUTS GENERATED BY
  THE APPLE MACHINE LEARNING RESEARCH MODEL. You are solely responsible for
  determining the appropriateness of using or redistributing the Apple Machine
  Learning Research Model and any outputs of the Apple Machine Learning Research
  Model and assume any risks associated with Your use of the Apple Machine
  Learning Research Model and any output and results. IN NO EVENT SHALL APPLE BE
  LIABLE FOR ANY SPECIAL, INDIRECT, INCIDENTAL OR CONSEQUENTIAL DAMAGES ARISING
  IN ANY WAY OUT OF THE USE, REPRODUCTION, MODIFICATION AND/OR DISTRIBUTION OF
  THE APPLE MACHINE LEARNING RESEARCH MODEL AND ANY OUTPUTS OF THE APPLE MACHINE
  LEARNING RESEARCH MODEL, HOWEVER CAUSED AND WHETHER UNDER THEORY OF CONTRACT,
  TORT (INCLUDING NEGLIGENCE), STRICT LIABILITY OR OTHERWISE, EVEN IF APPLE HAS
  BEEN ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.

* Governing Law: This Agreement will be governed by and construed under the laws
  of the State of California without regard to its choice of law principles. The
  Convention on Contracts for the International Sale of Goods shall not apply to
  the Agreement except that the arbitration clause and any arbitration hereunder
  shall be governed by the Federal Arbitration Act, Chapters 1 and 2.

Copyright (C) 2025 Apple Inc. All Rights Reserved.
```

## 3. 样例照片与衍生点云（Wikimedia Commons）

`samples/assets/s01.jpg` ～ `s10.jpg` 为 Wikimedia Commons 的 Featured / Quality 图片，均取 3840px 版本，下载后仅重命名为 `sNN.jpg`，未裁剪、调色或做其他修改。`s01.ply` ～ `s10.ply` 由 SHARP 模型对对应照片推理生成，属于原图的改编/衍生作品，按与原图相同或兼容的许可提供。

| 文件 | 作者 | 来源页面 | 许可 | 修改说明 |
|---|---|---|---|---|
| `s01.jpg` | BerryJ | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:01-%E0%B8%9E%E0%B8%A3%E0%B8%B0%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%99%E0%B8%B1%E0%B9%88%E0%B8%87%E0%B8%84%E0%B8%B9%E0%B8%AB%E0%B8%B2%E0%B8%84%E0%B8%A4%E0%B8%AB%E0%B8%B2%E0%B8%AA%E0%B8%99%E0%B9%8C.jpg>) | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/) | 仅重命名；`s01.ply` 为 SHARP 生成的衍生作品 |
| `s02.jpg` | Fbrandao.1963 | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:2018_01_(Blue)_-_Chaouen.jpg>) | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/) | 仅重命名；`s02.ply` 为 SHARP 生成的衍生作品 |
| `s03.jpg` | SuperCar-RoadTrip.fr from Bordeaux, France | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Arabs_Baths_of_Alhama_de_Granada_in_Andalusia,_Spain.jpg>) | [CC BY 2.0](https://creativecommons.org/licenses/by/2.0/) | 仅重命名；`s03.ply` 为 SHARP 生成的衍生作品 |
| `s04.jpg` | Cayambe | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Brazil_Bel%C3%A9m_Las_Docas_02.jpg>) | [CC BY-SA 3.0](https://creativecommons.org/licenses/by-sa/3.0/) | 仅重命名；`s04.ply` 为 SHARP 生成的衍生作品 |
| `s05.jpg` | King of Hearts | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Brooklyn_Botanic_Garden_New_York_May_2015_003.jpg>) | [CC BY-SA 3.0](https://creativecommons.org/licenses/by-sa/3.0/) | 仅重命名；`s05.ply` 为 SHARP 生成的衍生作品 |
| `s06.jpg` | Diego Delso | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Centro_hist%C3%B3rico,_Baku,_Azerbaiy%C3%A1n,_2016-09-26,_DD_221-223_HDR.jpg>) | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/) | 仅重命名；`s06.ply` 为 SHARP 生成的衍生作品 |
| `s07.jpg` | Jebulon | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Courtyard_Zappeion_Athens,_Greece.jpg>) | [CC0 1.0](https://creativecommons.org/publicdomain/zero/1.0/) | 仅重命名；`s07.ply` 为 SHARP 生成的衍生作品 |
| `s08.jpg` | Pudelek | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Hiking_trail_to_Biskupsk%C3%A1_kupa,_Czechia.jpg>) | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/) | 仅重命名；`s08.ply` 为 SHARP 生成的衍生作品 |
| `s09.jpg` | Pudelek | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Hrad_Pern%C5%A1tejn_(Pernstein)_-_br%C3%A1na_(5._n%C3%A1dvo%C5%99%C3%AD).JPG>) | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/) | 仅重命名；`s09.ply` 为 SHARP 生成的衍生作品 |
| `s10.jpg` | Yasumichi Morita (designer), Basile Morin (photographer) | [Wikimedia Commons](<https://commons.wikimedia.org/wiki/File:Kimono_Forest_at_night,_Arashiyama_Station,_Arashiyama,_Kyoto,_Japan.jpg>) | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/) | 仅重命名；`s10.ply` 为 SHARP 生成的衍生作品 |

说明：

- CC BY-SA 4.0 / 3.0 要求署名、注明许可链接、标明是否修改，并以相同许可共享衍生作品；本仓库已按此提供。
- CC BY 2.0 要求署名并注明许可链接；本仓库已按此提供。
- CC0 1.0 无署名强制要求，此处仍列出作者与来源。
- 上述照片的版权归原作者所有；本仓库对照片本身不主张任何额外权利。

## 4. Qualcomm QNN / QAIRT

**适用文件**

- `app/src/main/jniLibs/arm64-v8a/libQnn*.so`
- `app/src/main/assets/qnn_skel/**/*.so`

**来源**

Qualcomm AI Engine Direct（QNN）/ Qualcomm AI Runtime（QAIRT）2.45.0.260326。

**许可与声明**

- 许可协议：Qualcomm AI Stack License，副本见 [`licenses/QNN/LICENSE.pdf`](licenses/QNN/LICENSE.pdf)。
- 第三方通知：见 [`licenses/QNN/QNN_NOTICE.txt`](licenses/QNN/QNN_NOTICE.txt)。
- 该许可仅允许以目标码形式、作为你的软件应用的一部分分发和再许可 QNN 软件，不授予将 QNN 软件作为独立产品分发或再许可的权利。QNN 库仅用于构建本应用 APK；如需在其他项目中使用，请自行向 Qualcomm 获取并遵守其许可条款。

## 5. Android NDK 运行时

**适用文件**

- `app/src/main/jniLibs/arm64-v8a/libomp.so`
- `app/src/main/jniLibs/arm64-v8a/libc++_shared.so`

**许可**

Android Open Source Project / LLVM，Apache License 2.0 with LLVM Exception。

- Apache License 2.0 全文：[`licenses/Apache-2.0.txt`](licenses/Apache-2.0.txt)
- LLVM Exception：[`licenses/LLVM-Exception.txt`](licenses/LLVM-Exception.txt)

## 6. 其它构建依赖

PICO Spatial SDK（6.3.4）、AndroidX、Kotlin、Jetpack Compose 等通过 Maven 依赖引入，不随本仓库源码分发；其许可信息见对应 Maven artifact 的 POM / LICENSE。PICO Spatial SDK 从公开仓库 <https://artifact.bytedance.com/repository/Volcengine> 拉取。

## 7. 更新记录

- 2026-12-30：补充 Apple AMLR 协议全文与归属、10 张样例照片署名与许可、PLY 衍生作品说明、Qualcomm QNN 许可与通知、Android NDK 许可。
