package com.hakiyevn.klan.manager;

import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.klan.model.Klan;
import com.hakiyevn.klan.model.KlanUyesi;
import com.hakiyevn.klan.depo.KlanDepo;

import java.util.*;

public class KlanYonetimi {
    
    private PluginBase plugin;
    private KlanDepo depo;
    private Map<String, Klan> klanlar;
    private Map<String, Queue<String>> katılmaIstekleri;
    
    public KlanYonetimi(PluginBase plugin) {
        this.plugin = plugin;
        this.depo = new KlanDepo(plugin);
        this.klanlar = new HashMap<>();
        this.katılmaIstekleri = new HashMap<>();
        yukleDosyalardan();
    }
    
    // KLAN OLUŞTURMA
    public boolean klanOlustur(String klanAdi, String onek, String liderAdi) {
        if (klanlar.containsKey(klanAdi.toLowerCase())) {
            return false; // Klan zaten var
        }
        
        Klan yeniKlan = new Klan(klanAdi, onek, liderAdi);
        klanlar.put(klanAdi.toLowerCase(), yeniKlan);
        katılmaIstekleri.put(klanAdi.toLowerCase(), new LinkedList<>());
        depo.klanKaydet(yeniKlan);
        return true;
    }
    
    // KLAN'A KATILMA İSTEĞİ
    public boolean katılmaIstegiGonder(String klanAdi, String oyuncuAdi) {
        String klanKey = klanAdi.toLowerCase();
        
        if (!klanlar.containsKey(klanKey)) {
            return false; // Klan bulunamadı
        }
        
        Klan klan = klanlar.get(klanKey);
        
        // Zaten üye mi?
        if (klan.uyeVar(oyuncuAdi)) {
            return false;
        }
        
        Queue<String> istekler = katılmaIstekleri.get(klanKey);
        if (!istekler.contains(oyuncuAdi)) {
            istekler.add(oyuncuAdi);
        }
        return true;
    }
    
    // İSTEĞİ KABUL ETME
    public boolean istekKabulEt(String klanAdi, String oyuncuAdi) {
        String klanKey = klanAdi.toLowerCase();
        
        if (!klanlar.containsKey(klanKey)) {
            return false;
        }
        
        Klan klan = klanlar.get(klanKey);
        Queue<String> istekler = katılmaIstekleri.get(klanKey);
        
        if (istekler.remove(oyuncuAdi)) {
            KlanUyesi uye = new KlanUyesi(oyuncuAdi, "Üye");
            klan.uyeEkle(uye);
            depo.klanKaydet(klan);
            return true;
        }
        return false;
    }
    
    // İSTEĞİ REDDETME
    public boolean istekReddet(String klanAdi, String oyuncuAdi) {
        String klanKey = klanAdi.toLowerCase();
        Queue<String> istekler = katılmaIstekleri.get(klanKey);
        return istekler != null && istekler.remove(oyuncuAdi);
    }
    
    // KLAN ÜYESI ÇIKARMA
    public boolean uyeCikar(String klanAdi, String oyuncuAdi, String liderAdi) {
        String klanKey = klanAdi.toLowerCase();
        
        if (!klanlar.containsKey(klanKey)) {
            return false;
        }
        
        Klan klan = klanlar.get(klanKey);
        
        // Lider kontrolü
        if (!klan.getLiderAdi().equalsIgnoreCase(liderAdi)) {
            return false;
        }
        
        if (klan.uyeCikar(oyuncuAdi)) {
            depo.klanKaydet(klan);
            return true;
        }
        return false;
    }
    
    // KLAN BULMA
    public Klan klanBul(String klanAdi) {
        return klanlar.get(klanAdi.toLowerCase());
    }
    
    // OYUNCUNUN KLANI BULMA
    public Klan oyuncununKlani(String oyuncuAdi) {
        for (Klan klan : klanlar.values()) {
            if (klan.uyeVar(oyuncuAdi)) {
                return klan;
            }
        }
        return null;
    }
    
    // BEKLENEN İSTEKLERİ GÖSTER
    public List<String> istekleriGoster(String klanAdi) {
        String klanKey = klanAdi.toLowerCase();
        Queue<String> istekler = katılmaIstekleri.get(klanKey);
        return istekler != null ? new ArrayList<>(istekler) : new ArrayList<>();
    }
    
    // TÜM KLANLARI GETİR
    public Collection<Klan> tumKlanlar() {
        return klanlar.values();
    }
    
    // DOSYALARDAN YÜKLE
    private void yukleDosyalardan() {
        klanlar.putAll(depo.tumKlanlariYukle());
    }
    
    // KAYDET
    public void kaydet() {
        for (Klan klan : klanlar.values()) {
            depo.klanKaydet(klan);
        }
    }
}