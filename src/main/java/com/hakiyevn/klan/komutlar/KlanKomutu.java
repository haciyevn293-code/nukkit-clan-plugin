package com.hakiyevn.klan.komutlar;

import cn.nukkit.command.Command;
import cn.nukkit.command.CommandExecutor;
import cn.nukkit.command.CommandSender;
import cn.nukkit.Player;
import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.klan.manager.KlanYonetimi;
import com.hakiyevn.klan.model.Klan;
import com.hakiyevn.klan.model.KlanUyesi;

public class KlanKomutu implements CommandExecutor {
    
    private PluginBase plugin;
    private KlanYonetimi klanYonetimi;
    
    public KlanKomutu(PluginBase plugin, KlanYonetimi klanYonetimi) {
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
            yardimGoster(oyuncu);
            return true;
        }
        
        String altKomut = args[0].toLowerCase();
        
        switch (altKomut) {
            case "olustur":
                klanOlustur(oyuncu, args);
                break;
            case "katil":
                klanKatil(oyuncu, args);
                break;
            case "istekler":
                istekleriGoster(oyuncu);
                break;
            case "ayarlar":
                ayarlarGoster(oyuncu);
                break;
            case "ci":
                uyeCikar(oyuncu, args);
                break;
            case "uyeleri":
                uyeleriListele(oyuncu);
                break;
            default:
                oyuncu.sendMessage("§cBilinmeyen komut! /clan yardim yazın.");
        }
        
        return true;
    }
    
    private void yardimGoster(Player oyuncu) {
        oyuncu.sendMessage("§e=== §6KLAN SİSTEMİ §e===");
        oyuncu.sendMessage("§a/clan olustur <ad> <onek> §7- Klan oluştur");
        oyuncu.sendMessage("§a/clan katil <ad> §7- Klan'a katıl");
        oyuncu.sendMessage("§a/clan istekler §7- Bekleme isteklerini gör");
        oyuncu.sendMessage("§a/clan ayarlar §7- Klan ayarlarını göster");
        oyuncu.sendMessage("§a/clan uyeleri §7- Klan üyelerini listele");
        oyuncu.sendMessage("§a/clan ci <oyuncu> §7- Üyeyi çıkar");
        oyuncu.sendMessage("§a/cc <mesaj> §7- Klan sohbeti");
    }
    
    // KLAN OLUŞTURMA
    private void klanOlustur(Player oyuncu, String[] args) {
        if (args.length < 3) {
            oyuncu.sendMessage("§cKullanım: /clan olustur <ad> <onek>");
            return;
        }
        
        String klanAdi = args[1];
        String onek = args[2];
        
        if (onek.length() > 4) {
            oyuncu.sendMessage("§cÖnek en fazla 4 karakter olabilir!");
            return;
        }
        
        Klan mevcutKlan = klanYonetimi.oyuncununKlani(oyuncu.getName());
        if (mevcutKlan != null) {
            oyuncu.sendMessage("§cZaten bir klana üyesin: " + mevcutKlan.getAd());
            return;
        }
        
        if (klanYonetimi.klanOlustur(klanAdi, onek, oyuncu.getName())) {
            oyuncu.sendMessage("§a✓ Klan başarıyla oluşturuldu!");
            oyuncu.sendMessage("§aKlan Adı: " + klanAdi);
            oyuncu.sendMessage("§aÖnek: [" + onek + "]");
        } else {
            oyuncu.sendMessage("§cBu isimde bir klan zaten var!");
        }
    }
    
    // KLAN'A KATILMA
    private void klanKatil(Player oyuncu, String[] args) {
        if (args.length < 2) {
            oyuncu.sendMessage("§cKullanım: /clan katil <klan_adi>");
            return;
        }
        
        String klanAdi = args[1];
        
        Klan mevcutKlan = klanYonetimi.oyuncununKlani(oyuncu.getName());
        if (mevcutKlan != null) {
            oyuncu.sendMessage("§cZaten bir klana üyesin!");
            return;
        }
        
        if (klanYonetimi.katılmaIstegiGonder(klanAdi, oyuncu.getName())) {
            oyuncu.sendMessage("§a✓ Klan katılma isteği gönderildi!");
            oyuncu.sendMessage("§7Lider isteğini onay/reddetmesini bekle...");
        } else {
            oyuncu.sendMessage("§cKlan bulunamadı veya zaten üyesin!");
        }
    }
    
    // İSTEKLERİ GÖSTER
    private void istekleriGoster(Player oyuncu) {
        Klan klan = klanYonetimi.oyuncununKlani(oyuncu.getName());
        
        if (klan == null) {
            oyuncu.sendMessage("§cHiçbir klana üye değilsin!");
            return;
        }
        
        if (!klan.getLiderAdi().equalsIgnoreCase(oyuncu.getName())) {
            oyuncu.sendMessage("§cYalnız liderler istekleri görebilir!");
            return;
        }
        
        java.util.List<String> istekler = klanYonetimi.istekleriGoster(klan.getAd());
        
        if (istekler.isEmpty()) {
            oyuncu.sendMessage("§7Herhangi bir katılma isteği yok!");
            return;
        }
        
        oyuncu.sendMessage("§e=== KATIILMA İSTEKLERİ ===");
        for (String istek : istekler) {
            oyuncu.sendMessage("§a• " + istek);
        }
        oyuncu.sendMessage("§7Kabul: /clan kabulet <oyuncu>");
        oyuncu.sendMessage("§7Reddet: /clan reddet <oyuncu>");
    }
    
    // AYARLAR GÖSTER
    private void ayarlarGoster(Player oyuncu) {
        Klan klan = klanYonetimi.oyuncununKlani(oyuncu.getName());
        
        if (klan == null) {
            oyuncu.sendMessage("§cHiçbir klana üye değilsin!");
            return;
        }
        
        oyuncu.sendMessage("§e=== " + klan.getAd() + " AYARLARI ===");
        oyuncu.sendMessage("§aÖnek: [" + klan.getOnek() + "]");
        oyuncu.sendMessage("§aLider: " + klan.getLiderAdi());
        oyuncu.sendMessage("§aÜye Sayısı: " + klan.getUyeSayisi());
        oyuncu.sendMessage("§aKuruluş Tarihi: " + new java.util.Date(klan.getOlusturmaTarihi()));
    }
    
    // ÜYEYİ ÇIKAR
    private void uyeCikar(Player oyuncu, String[] args) {
        if (args.length < 2) {
            oyuncu.sendMessage("§cKullanım: /clan ci <oyuncu_adi>");
            return;
        }
        
        Klan klan = klanYonetimi.oyuncununKlani(oyuncu.getName());
        
        if (klan == null) {
            oyuncu.sendMessage("§cHiçbir klana üye değilsin!");
            return;
        }
        
        if (!klan.getLiderAdi().equalsIgnoreCase(oyuncu.getName())) {
            oyuncu.sendMessage("§cYalnız liderler üye çıkarabilir!");
            return;
        }
        
        String cikarilanAdi = args[1];
        
        if (klanYonetimi.uyeCikar(klan.getAd(), cikarilanAdi, oyuncu.getName())) {
            oyuncu.sendMessage("§a✓ " + cikarilanAdi + " klanda çıkarıldı!");
        } else {
            oyuncu.sendMessage("§cÜye çıkarılamadı!");
        }
    }
    
    // ÜYELERİ LİSTELE
    private void uyeleriListele(Player oyuncu) {
        Klan klan = klanYonetimi.oyuncununKlani(oyuncu.getName());
        
        if (klan == null) {
            oyuncu.sendMessage("§cHiçbir klana üye değilsin!");
            return;
        }
        
        oyuncu.sendMessage("§e=== " + klan.getAd() + " ÜYELERİ ===");
        for (KlanUyesi uye : klan.getUyeler()) {
            oyuncu.sendMessage("§a• " + uye.getRutbe() + " - " + uye.getOyuncuAdi());
        }
    }
}