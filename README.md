# GizliGucler (Paper 1.21.11 / Java 21)

Her oyuncuya rastgele, benzersiz bir element gücü veren mini oyun eklentisi.
Her güç: **1 pasif + 3 normal yetenek + 1 ultimate**.

## Derleme
Java 21 ve Maven kurulu olmalı (internet gerekir, Paper API indirilir):

    mvn clean package

Çıktı: `target/GizliGucler.jar` -> sunucunun `plugins/` klasörüne at, sunucuyu yeniden başlat.
Bilgisayarında Maven yoksa projeyi GitHub'a yükle; `.github/workflows/build.yml` jar'ı otomatik derler
(Actions -> Build -> Artifacts -> GizliGucler.jar).

## Komutlar
- `/gizliguc baslat`  : Maçı başlatır, çevrimiçi herkese (en fazla 12) rastgele benzersiz güç verir
- `/gizliguc bitir`   : Maçı bitirir. **Yalnızca tılsımlar** toplanır, normal eşyalara dokunulmaz
- `/gizliguc durum`   : Maç durumu
- `/bilgi` veya `/gizliguc bilgi` : Tılsım kataloğu (sadece bilgi)
- Yetki: `gizliguc.admin` (varsayılan: OP)

## Kurallar
- Tılsım **9. hotbar slotunda sabittir**: atılamaz, sandığa/başka envantere konamaz, kaydırılamaz,
  başka oyuncuya aktarılamaz (envanter tıklaması, sürükleme, sayı tuşu, F tuşu, yaratıcı mod, zırh askısı, eşya çerçevesi).
- Sahte tılsım çalışmaz: kimlik PersistentDataContainer'da (güç + sahip UUID).
- Ölünce güç değişmez, tılsım yere düşmez, yeniden doğunca geri gelir.
- Oyuncu çıkıp girse de gücü ve tılsımı korunur (atamalar `plugins/GizliGucler/data.yml`).
  Maç bittikten sonra girenlerin envanterindeki eski tılsım otomatik temizlenir.
- Ultimate enerjisi: saniyede +2, düşmana vurdukça +8; her ultimate **100 enerji** harcar.
- Hasar birimi: can puanı (2 = 1 kalp). Menzil: blok. Süreler/beklemeler: saniye.

## Yetenek tablosu
(Bu tablo `Power.java` dosyasından üretilmiştir; oyundaki değerler ile menüdeki değerler aynıdır.)

### Ateş — tılsım: `FIRE_CHARGE`
Pasif: **Yangın Bağışıklığı** — Ateşten ve lavdan hasar almazsın.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Ateş Topu | Normal | 6 | - | 30 blok | 4 sn | 8 sn |
| Alev Dalgası | Normal | 5 | - | 9 blok | 5 sn | 14 sn |
| Alev Tuzağı | Normal | 1 | - | 20 blok | 6 sn | 18 sn |
| Cehennem | Ultimate | 1,5 | - | 8 blok | 5 sn | 100 enerji |

### Buz — tılsım: `PACKED_ICE`
Pasif: **Buz Teni** — Hız I kazanırsın, donma hasarı almazsın.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Buz Oku | Normal | 5 | - | 25 blok | 4 sn | 8 sn |
| Buz Duvarı | Normal | - | - | 3 blok | 8 sn | 16 sn |
| Buz Zırhı | Normal | - | - | kendi üzerinde | 8 sn | 20 sn |
| Dondurucu Alan | Ultimate | 4 | - | 7 blok | 6 sn | 100 enerji |

### Yıldırım — tılsım: `LIGHTNING_ROD`
Pasif: **Statik Enerji** — Acele I kazanırsın, yıldırım hasarı almazsın.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Yıldırım | Normal | 7 | - | 30 blok | anlık | 10 sn |
| Elektrik Atılımı | Normal | 5 | - | 8 blok | 2 sn | 12 sn |
| Zincir Şimşek | Normal | 5 | - | 20 blok | anlık | 14 sn |
| Fırtına | Ultimate | 4 | - | 14 blok | 6 sn | 100 enerji |

### Gölge — tılsım: `ECHO_SHARD`
Pasif: **Gece Gözü** — Karanlıkta rahatça görürsün.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Gölge Sıçraması | Normal | - | - | 10 blok | anlık | 8 sn |
| Görünmezlik | Normal | - | - | kendi üzerinde | 8 sn | 20 sn |
| Gölge Hançeri | Normal | 6 | - | 15 blok | 4 sn | 14 sn |
| Karanlık Alan | Ultimate | - | - | 8 blok | 8 sn | 100 enerji |

### Toprak — tılsım: `AMETHYST_SHARD`
Pasif: **Taş Deri** — Hasar direnci I kazanırsın.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Taş Darbesi | Normal | 6 | - | 15 blok | anlık | 9 sn |
| Taş Kalkanı | Normal | - | - | kendi üzerinde | 10 sn | 18 sn |
| Deprem | Normal | 4 | - | 6 blok | 3 sn | 16 sn |
| Kaya Zırhı | Ultimate | 5 | - | 5 blok | 12 sn | 100 enerji |

### Rüzgâr — tılsım: `FEATHER`
Pasif: **Hafif Adım** — Yüksek zıplarsın, düşme hasarı almazsın.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Hava Darbesi | Normal | 3 | - | 10 blok | anlık | 8 sn |
| Yüksek Sıçrayış | Normal | - | - | kendi üzerinde | 6 sn | 10 sn |
| Rüzgâr Bıçağı | Normal | 4 | - | 20 blok | anlık | 11 sn |
| Kasırga | Ultimate | 2 | - | 7 blok | 6 sn | 100 enerji |

### Su — tılsım: `HEART_OF_THE_SEA`
Pasif: **Derin Nefes** — Suda nefes alır ve hızlı yüzersin.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Su Darbesi | Normal | 5 | - | 20 blok | anlık | 8 sn |
| Su Kalkanı | Normal | - | - | kendi üzerinde | 8 sn | 18 sn |
| Girdap | Normal | 3 | - | 18 blok | 3 sn | 13 sn |
| Tsunami | Ultimate | 4 | - | 14 blok | 1,4 sn | 100 enerji |

### Işık — tılsım: `GLOWSTONE_DUST`
Pasif: **Parlak Kalp** — Maksimum canın 2 kalp artar.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Işık Işını | Normal | 6 | - | 25 blok | 6 sn | 8 sn |
| Kör Edici Parlama | Normal | - | - | 9 blok | 4 sn | 18 sn |
| Arınma | Normal | - | 6 | kendi üzerinde | 3 sn | 20 sn |
| Güneş Patlaması | Ultimate | 8 | 6 | 9 blok | 2 sn | 100 enerji |

### Doğa — tılsım: `OAK_SAPLING`
Pasif: **Yaşam Gücü** — Canın sürekli yavaşça yenilenir.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Sarmaşık Tuzağı | Normal | 2 | - | 15 blok | 3 sn | 12 sn |
| Şifa Çiçeği | Normal | - | 8 | kendi üzerinde | 5 sn | 20 sn |
| Diken Atışı | Normal | 4 | - | 8 blok | 3 sn | 11 sn |
| Orman Öfkesi | Ultimate | 4 | - | 8 blok | 3 sn | 100 enerji |

### Zaman — tılsım: `CLOCK`
Pasif: **Hızlı Akış** — Hız I kazanırsın.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Yavaşlatma | Normal | - | - | 8 blok | 5 sn | 14 sn |
| Zaman Sıçraması | Normal | - | 6 | kendi üzerinde | 5 sn | 22 sn |
| Hız Dalgası | Normal | - | - | kendi üzerinde | 6 sn | 18 sn |
| Zaman Durdurma | Ultimate | - | - | 12 blok | 4 sn | 100 enerji |

### İllüzyon — tılsım: `ENDER_EYE`
Pasif: **Hafif Gölge** — Yavaş düşersin.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Yanılsama | Normal | - | - | 20 blok | 5 sn | 12 sn |
| Kafa Karışıklığı | Normal | - | - | 10 blok | 8 sn | 18 sn |
| Hayal Bombası | Normal | 3 | - | 20 blok | 4 sn | 15 sn |
| Sahte Dünya | Ultimate | - | - | 12 blok | 8 sn | 100 enerji |

### Ejderha — tılsım: `DRAGON_BREATH`
Pasif: **Ejderha Kanı** — Güç I kazanırsın.

| Yetenek | Tür | Hasar | İyileşme | Menzil/Alan | Süre | Bekleme / Enerji |
|---|---|---|---|---|---|---|
| Ejderha Nefesi | Normal | 2 | - | 9 blok | 3 sn | 14 sn |
| Kanat Çırpışı | Normal | 3 | - | 6 blok | 5 sn | 14 sn |
| Ejderha Pençesi | Normal | 7 | - | 4 blok | 4 sn | 10 sn |
| Ejderha Öfkesi | Ultimate | 2,5 | - | 7 blok | 6 sn | 100 enerji |

## Test
- `java -m jdk.compiler/com.sun.tools.javac.Main -d /tmp/lt src/main/java/com/gizliguc/{TimedHistory,Cooldowns,PowerAssigner}.java src/test/java/com/gizliguc/LogicCheck.java && java -cp /tmp/lt com.gizliguc.LogicCheck`
  (güç dağıtımı, 12/13 oyuncu sınırı, 5 sn geri sarma, bekleme süreleri).
