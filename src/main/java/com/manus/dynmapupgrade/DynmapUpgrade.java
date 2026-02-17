package com.manus.dynmapupgrade;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.dynmap.DynmapCommonAPI;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.concurrent.CompletableFuture;

public class DynmapUpgrade extends JavaPlugin implements CommandExecutor {

    private DynmapCommonAPI dynmapAPI;

    @Override
    public void onEnable() {
        Plugin plugin = Bukkit.getPluginManager().getPlugin("dynmap");
        if (plugin instanceof DynmapCommonAPI) {
            this.dynmapAPI = (DynmapCommonAPI) plugin;
            getLogger().info("成功連結到 Dynmap API！");
        } else {
            getLogger().warning("找不到 Dynmap 插件，功能可能受限。");
        }

        getCommand("dynmapip").setExecutor(this);
        getLogger().info("DynmapUpgrade 插件已啟動。");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("dynmapip")) {
            sender.sendMessage(ChatColor.YELLOW + "正在偵測 Dynmap 外部 IP 與端口...");

            // 非同步獲取 IP 以免阻塞主線程
            CompletableFuture.supplyAsync(this::getExternalIP).thenAccept(ip -> {
                int port = getDynmapPort();
                if (ip != null) {
                    sender.sendMessage(ChatColor.GREEN + "偵測成功！Dynmap 位址為: " + ChatColor.AQUA + "http://" + ip + ":" + port);
                } else {
                    sender.sendMessage(ChatColor.RED + "無法自動偵測外部 IP，請檢查伺服器網路設定。");
                }
            });
            return true;
        }
        return false;
    }

    private String getExternalIP() {
        try {
            URL url = new URL("http://checkip.amazonaws.com");
            try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {
                return br.readLine().trim();
            }
        } catch (Exception e) {
            try {
                URL url = new URL("https://ipv4.icanhazip.com");
                try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {
                    return br.readLine().trim();
                }
            } catch (Exception ex) {
                return null;
            }
        }
    }

    private int getDynmapPort() {
        // 嘗試從 Dynmap 的配置中獲取
        Plugin dynmapPlugin = Bukkit.getPluginManager().getPlugin("dynmap");
        if (dynmapPlugin != null) {
            // Dynmap 的配置通常在它的 config.yml 中
            return dynmapPlugin.getConfig().getInt("webserver-port", 8123);
        }
        return 8123;
    }
}
