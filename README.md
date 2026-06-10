# Nukkit Klan Plugin (Türkçe)

Nukkit sunucuları için kapsamlı ve profesyonel klan sistemi.

## Özellikler

### 🎯 Temel Özellikler
- **Klan Oluşturma** - Oyuncular kendi klanlarını oluşturabilir
- **Klan'a Katılma** - İstek sistemi ile klan üyeliği
- **Klan Sohbeti** - Özel klan mesajları (`/cc` komutu)
- **Yönetim Sistemi** - Liderler üyeleri çıkarabilir ve ayarları kontrol edebilir

### 👥 Üye Yönetimi
- Üye ekleme/çıkarma
- Rütbe sistemi (Lider, Kat-başı, Üye vb.)
- Katılma isteği onaylama/reddetme
- Üye listeleme

### 💬 Klan Sohbeti
Format: `[ONEK] RUTBE NICK: MESAJ`

Örnek:
```
[AXL] Lider Player1: Merhaba klan!
[AXL] Üye Player2: Selam!
```

## Komutlar

### Ana Komut Kısaltması
`/clan` veya `/k`

### Komutlar Listesi

| Komut | Kullanım | Açıklama |
|-------|----------|----------|
| `/clan olustur` | `/clan olustur <ad> <onek>` | Yeni klan oluştur |
| `/clan katil` | `/clan katil <klan_adi>` | Klan'a katılma isteği gönder |
| `/clan istekler` | `/clan istekler` | Bekleme isteklerini listele (Lider) |
| `/clan ayarlar` | `/clan ayarlar` | Klan bilgilerini göster |
| `/clan uyeleri` | `/clan uyeleri` | Klan üyelerini listele |
| `/clan ci` | `/clan ci <oyuncu_adi>` | Üyeyi çıkar (Lider) |
| `/cc` | `/cc <mesaj>` | Klan sohbeti |

## Kullanım Örnekleri

### Klan Oluşturma
```
/clan olustur MyClAN AXL
```
✓ Klan başarıyla oluşturuldu!
- Klan Adı: MyClAN
- Önek: [AXL]

### Klan'a Katılma
```
/clan katil MyClAN
```
✓ Klan katılma isteği gönderildi!

### İstekleri Yönetme (Lider)
```
/clan istekler
```
Katılma İstekleri:
- Player2
- Player3

### Klan Sohbeti
```
/cc Merhaba klanım!
```
[AXL] Lider Player1: Merhaba klanım!

## Rütbeler

- **Lider** - Klan sahibi, tam kontrol
- **Kat-başı** - Yönetici (ileride eklenebilir)
- **Üye** - Normal klan üyesi

## Dosya Yapısı

```
plugins/
└── KlanPlugin/
    └── klanlar.txt
```

`klanlar.txt` Format:
```
KlanAdi|Onek|LiderAdi|Uye1:Rutbe,Uye2:Rutbe,...
```

## İzinler (Permissions)

```yaml
klan.komut - Klan komutlarını kullan
klan.olustur - Klan oluştur
klan.idari - Klan yöneticisinin komutları
```

## Gereksinimler

- Nukkit Server
- Java 8+
- Maven (derleme için)

## Derleme

```bash
mvn clean package
```

JAR dosyası `target/` klasöründe oluşturulacaktır.

## Yükleme

1. JAR dosyasını `plugins/` klasörüne kopyala
2. Sunucuyu yeniden başlat
3. Plugin otomatik olarak yüklenecektir

## Planlanan Özellikler

- [ ] Klan savaşları sistemi
- [ ] Klan evleri/bölgeleri
- [ ] Klan seviyeleri ve ödülleri
- [ ] Veritabanı desteği (MySQL/SQLite)
- [ ] Klan logoları ve renklendirme
- [ ] Klan hazinesi sistemi
- [ ] Discord entegrasyonu

## Destek

Sorun veya öneriniz için GitHub issues'i kullanınız.

## Lisans

MIT License

---

**Geliştirici**: haciyevn293  
**Versiyon**: 1.0.0  
**Son Güncelleme**: 2026