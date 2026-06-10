package com.hakiyevn.klan;

import cn.nukkit.plugin.PluginBase;
import cn.nukkit.command.CommandExecutor;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;
import cn.nukkit.Player;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.PlayerChatEvent;
import cn.nukkit.event.EventHandler;
import com.hakiyevn.klan.manager.KlanYonetimi;
import com.hakiyevn.klan.komutlar.KlanKomutu;
import com.hakiyevn.klan.komutlar.SohbetKomutu;

public class KlanPlugin extends PluginBase implements Listener, CommandExecutor {
    
    private KlanYonetimi klanYonetimi;
    
    @Override
    public void onEnable() {
        // Veritabanı klasörünü oluştur
        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }
        
        // Klan yönetim sistemini başlat
        this.klanYonetimi = new KlanYonetimi(this);
        
        // Event listener'ları kayıt et
        getServer().getPluginManager().registerEvents(this, this);
        
        // Komutları kayıt et
        getCommand("clan").setExecutor(new KlanKomutu(this, klanYonetimi));
        getCommand("cc").setExecutor(new SohbetKomutu(this, klanYonetimi));
        
        getLogger().info("§a[KlanPlugin] Klan Sistemi başarıyla yüklendi!");
    }
    
    @Override
    public void onDisable() {
        if (klanYonetimi != null) {
            klanYonetimi.kaydet();
        }
        getLogger().info("§c[KlanPlugin] Klan Sistemi kapatıldı!");
    }
    
    @EventHandler
    public void oyuncuSohbetEvent(PlayerChatEvent event) {
        // Klan sohbeti filtresi uygulanabilir
    }
    
    public KlanYonetimi getKlanYonetimi() {
        return klanYonetimi;
    }
}