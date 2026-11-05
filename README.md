# SuperVPN

基于开源项目 [v2rayNG](https://github.com/2dust/v2rayNG) 的 Android 客户端定制版本（GPL-3.0）。

> 本项目遵循 GNU General Public License v3.0，许可证全文见 [LICENSE](LICENSE)。

## 定制内容

| 项 | 上游默认 | 本项目 |
|---|---|---|
| 应用名 | v2rayNG | **SuperVPN** |
| 包名 | com.v2ray.ang.fdroid | **com.supervpn.app** |
| 版本 | 2.3.13 (753) | **1.0.0 (754)** |
| 图标 | 白色 V 字 | **四套盾牌图标，随主题切换** |
| 主题 | 单色 | **紫 / 青绿 / 琥珀 / 薄荷** |
| 关于页 | 源码、反馈、频道、翻译者 | **仅保留第三方开源许可** |
| 抽屉 | 含推广与检查更新 | **已移除** |

其余功能（VLESS / VMess / Trojan / REALITY、路由分流、按应用代理等）与上游一致。

## 构建

环境：JDK 21、Android SDK（compileSdk 37）、NDK 30.0.16248370。

```bash
# 1. 拉取代码（含子模块）
git clone --recursive <本仓库地址>
cd SuperVPN

# 2. 若子模块为空
git submodule update --init --recursive

# 3. 编译
cd V2rayNG
./gradlew assembleFdroidRelease
```

产物：`V2rayNG/app/build/outputs/apk/fdroid/release/`

> 子模块 `AndroidLibXrayLite` 与 `hev-socks5-tunnel` 指向各自上游仓库，构建前必须初始化。

## 相关仓库

部署与运维脚本、交接文档在另一个仓库（私有/内部）：`SuperVPN-ops`。

## 许可证

GNU General Public License v3.0，见 [LICENSE](LICENSE)。

本仓库包含对 v2rayNG 的修改。分发编译产物时，请同时提供本仓库地址与许可证，以满足 GPL-3.0 的源码可获得要求。
