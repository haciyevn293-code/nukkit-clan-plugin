package com.hakiyevn.klan.model;

import java.util.*;

public class Klan {
    
    private String ad;
    private String onek;
    private String liderAdi;
    private List<KlanUyesi> uyeler;
    private long olusturmaTarihi;
    
    public Klan(String ad, String onek, String liderAdi) {
        this.ad = ad;
        this.onek = onek;
        this.liderAdi = liderAdi;
        this.uyeler = new ArrayList<>();
        this.olusturmaTarihi = System.currentTimeMillis();
        
        // Lider'i klan'a ekle
        uyeler.add(new KlanUyesi(liderAdi, "Lider"));
    }
    
    public String getAd() {
        return ad;
    }
    
    public String getOnek() {
        return onek;
    }
    
    public String getLiderAdi() {
        return liderAdi;
    }
    
    public List<KlanUyesi> getUyeler() {
        return new ArrayList<>(uyeler);
    }
    
    public int getUyeSayisi() {
        return uyeler.size();
    }
    
    public long getOlusturmaTarihi() {
        return olusturmaTarihi;
    }
    
    // ÜYE EKLE
    public void uyeEkle(KlanUyesi uye) {
        if (!uyeVar(uye.getOyuncuAdi())) {
            uyeler.add(uye);
        }
    }
    
    // ÜYE ÇIKAR
    public boolean uyeCikar(String oyuncuAdi) {
        // Lider çıkarılamaz
        if (oyuncuAdi.equalsIgnoreCase(liderAdi)) {
            return false;
        }
        
        return uyeler.removeIf(u -> u.getOyuncuAdi().equalsIgnoreCase(oyuncuAdi));
    }
    
    // ÜYE VAR MI?
    public boolean uyeVar(String oyuncuAdi) {
        return uyeler.stream()
                .anyMatch(u -> u.getOyuncuAdi().equalsIgnoreCase(oyuncuAdi));
    }
    
    // ÜYE RÜTBESINI DEĞİŞTİR
    public boolean rutubeDeğiştir(String oyuncuAdi, String yeniRutbe) {
        for (KlanUyesi uye : uyeler) {
            if (uye.getOyuncuAdi().equalsIgnoreCase(oyuncuAdi)) {
                uye.setRutbe(yeniRutbe);
                return true;
            }
        }
        return false;
    }
    
    // ÜYE BİLGİLERİ AL
    public KlanUyesi uyeBilgisiAl(String oyuncuAdi) {
        return uyeler.stream()
                .filter(u -> u.getOyuncuAdi().equalsIgnoreCase(oyuncuAdi))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public String toString() {
        return "Klan{" +
                "ad='" + ad + '\'' +
                ", onek='" + onek + '\'' +
                ", lider='" + liderAdi + '\'' +
                ", uyeler=" + uyeler.size() +
                '}';
    }
}