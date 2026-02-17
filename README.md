# Dynmap-upgrade

這是一個為 Minecraft 伺服器開發的 Dynmap 擴充插件，旨在解決 Dynmap 在某些伺服器提供商環境下外部 IP 與端口隨機變動的問題。

## 功能
- 新增 `/dynmapip` (或 `/dip`) 指令。
- 自動偵測伺服器的外部公網 IP。
- 自動從 Dynmap 配置中獲取 Web Server 端口。
- 顯示可供玩家訪問的完整 Dynmap URL。

## 安裝
1. 將編譯好的 `Dynmap-upgrade-1.0.0.jar` 放入伺服器的 `plugins` 資料夾。
2. 確保伺服器已安裝並啟動 `dynmap` 插件。
3. 重啟伺服器或使用 `/reload`。

## 指令
- `/dynmapip`: 顯示 Dynmap 的外部訪問位址。

## 開發環境
- Java 8+
- Maven
- Spigot API 1.20.1
- Dynmap API v3.0
