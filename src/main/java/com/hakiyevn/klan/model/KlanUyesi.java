package com.hakiyevn.klan.model;

public class KlanUyesi {
    
    private String oyuncuAdi;
    private String rutbe;
    private long katilmaTarihi;
    
    public KlanUyesi(String oyuncuAdi, String rutbe) {
        this.oyuncuAdi = oyuncuAdi;
        this.rutbe = rutbe;
        this.katilmaTarihi = System.currentTimeMillis();
    }
    
    public String getOyuncuAdi() {
        return oyuncuAdi;
    }
    
    public String getRutbe() {
        return rutbe;
    }
    
    public void setRutbe(String rutbe) {
        this.rutbe = rutbe;
    }
    
    public long getKatilmaTarihi() {
        return katilmaTarihi;
    }
    
    @Override
    public String toString() {
        return oyuncuAdi + " (" + rutbe + ")";
    }
}