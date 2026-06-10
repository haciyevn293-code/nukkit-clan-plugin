package com.hakiyevn.klan.komutlar;

import cn.nukkit.command.Command;
import cn.nukkit.command.CommandExecutor;
import cn.nukkit.command.CommandSender;
import cn.nukkit.Player;
import cn.nukkit.plugin.PluginBase;
import cn.nukkit.Server;
import com.hakiyevn.klan.manager.KlanYonetimi;
import com.hakiyevn.klan.model.Klan;
import com.hakiyevn.klan.model.KlanUyesi;

public class SohbetKomutu implements CommandExecutor {
    
    private PluginBase plugin;
    private KlanYonetimi klanYonetimi;
    
    public SohbetKomutu(PluginBase plugin, KlanYonetimi klanYonetimi) {
        this.plugin = plugin;
        this.klanYonetimi = klanYonetimi;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cBu komut sadece oyuncular için!");
            return true;
        }
        
        Player oyuncu = (Player) sender;
        
        if (args.length == 0) {
            oyuncu.sendMessage("§cKullanım: /cc <mesaj>");
            return true;
        }
        
        Klan klan = klanYonetimi.oyuncununKlani(oyuncu.getName());
        
        if (klan == null) {
            oyuncu.sendMessage("§cHiçbir klana üye değilsin!");
            return true;
        }
        
        // Mesajı birleştir
        StringBuilder mesajBuilder = new StringBuilder();
        for (String kelime : args) {
            mesajBuilder.append(kelime).append(" ");
        }
        String mesaj = mesajBuilder.toString().trim();
        
        // Üyenin rütbesini al
        KlanUyesi uye = klan.uyeBilgisiAl(oyuncu.getName());
        String rutbe = uye != null ? uye.getRutbe() : "Üye";
        
        // Format: [ONEK] RUTBE NICK: MESAJ
        String klanMesaji = String.format("§b[%s] §6%s §f%s§7: §a%s", 
            klan.getOnek(), rutbe, oyuncu.getName(), mesaj);
        
        // Klan üyelerine mesaj gönder
        for (KlanUyesi uye2 : klan.getUyeler()) {
            Player oyuncu2 = Server.getInstance().getPlayer(uye2.getOyuncuAdi());
            if (oyuncu2 != null && oyuncu2.isOnline()) {
                oyuncu2.sendMessage(klanMesaji);
            }
        }
        
        return true;
    }
}