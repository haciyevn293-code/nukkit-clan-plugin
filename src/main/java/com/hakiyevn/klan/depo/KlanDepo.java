package com.hakiyevn.klan.depo;

import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.klan.model.Klan;
import com.hakiyevn.klan.model.KlanUyesi;

import java.io.*;
import java.util.*;

public class KlanDepo {
    
    private PluginBase plugin;
    private File klanlarDosyasi;
    
    public KlanDepo(PluginBase plugin) {
        this.plugin = plugin;
        this.klanlarDosyasi = new File(plugin.getDataFolder(), "klanlar.txt");
        
        if (!klanlarDosyasi.exists()) {
            try {
                klanlarDosyasi.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().error("Dosya oluşturulamadı: " + e.getMessage());
            }
        }
    }
    
    // KLAN KAYDET
    public void klanKaydet(Klan klan) {
        try {
            List<String> tumKlanlar = dosyaOku();
            
            // Eski kaydı kaldır
            tumKlanlar.removeIf(satir -> satir.startsWith(klan.getAd() + "|"));
            
            // Yeni kaydı ekle
            StringBuilder kayit = new StringBuilder();
            kayit.append(klan.getAd()).append("|");
            kayit.append(klan.getOnek()).append("|");
            kayit.append(klan.getLiderAdi()).append("|");
            
            // Üyeleri ekle
            List<KlanUyesi> uyeler = klan.getUyeler();
            for (int i = 0; i < uyeler.size(); i++) {
                KlanUyesi uye = uyeler.get(i);
                kayit.append(uye.getOyuncuAdi()).append(":").append(uye.getRutbe());
                if (i < uyeler.size() - 1) {
                    kayit.append(",");
                }
            }
            
            tumKlanlar.add(kayit.toString());
            dosyayaYaz(tumKlanlar);
            
        } catch (Exception e) {
            plugin.getLogger().error("Klan kaydedilemedi: " + e.getMessage());
        }
    }
    
    // TÜM KLANLARI YÜKLE
    public Map<String, Klan> tumKlanlariYukle() {
        Map<String, Klan> klanlar = new HashMap<>();
        
        try {
            List<String> satirlar = dosyaOku();
            
            for (String satir : satirlar) {
                if (satir.trim().isEmpty()) continue;
                
                String[] bolumler = satir.split("\\|");
                if (bolumler.length < 3) continue;
                
                String klanAdi = bolumler[0];
                String onek = bolumler[1];
                String liderAdi = bolumler[2];
                
                Klan klan = new Klan(klanAdi, onek, liderAdi);
                
                // Üyeleri yükle
                if (bolumler.length > 3) {
                    String[] uyelerStr = bolumler[3].split(",");
                    for (String uyeStr : uyelerStr) {
                        String[] uyeBolumler = uyeStr.split(":");
                        if (uyeBolumler.length == 2) {
                            String oyuncuAdi = uyeBolumler[0];
                            String rutbe = uyeBolumler[1];
                            
                            // Lider zaten eklendi
                            if (!oyuncuAdi.equalsIgnoreCase(liderAdi)) {
                                klan.uyeEkle(new KlanUyesi(oyuncuAdi, rutbe));
                            }
                        }
                    }
                }
                
                klanlar.put(klanAdi.toLowerCase(), klan);
            }
            
        } catch (Exception e) {
            plugin.getLogger().error("Klanlar yüklenemedi: " + e.getMessage());
        }
        
        return klanlar;
    }
    
    // DOSYA OKU
    private List<String> dosyaOku() throws IOException {
        List<String> satirlar = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(klanlarDosyasi))) {
            String satir;
            while ((satir = reader.readLine()) != null) {
                satirlar.add(satir);
            }
        }
        
        return satirlar;
    }
    
    // DOSYAYA YAZ
    private void dosyayaYaz(List<String> satirlar) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(klanlarDosyasi))) {
            for (String satir : satirlar) {
                writer.write(satir);
                writer.newLine();
            }
        }
    }
}