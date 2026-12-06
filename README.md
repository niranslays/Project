# project — Relic Expedition

SE115 dersi kapsamında JDK 21 standart kütüphanesi kullanılarak geliştirilen konsol tabanlı 2D harita ve enerji yönetimi oyunudur.

## Proje Yapısı (`src/`)
- `Main.java`: Konsol etkileşimi, menüler, komut girdileri ve kullanıcıya geri bildirim/sonuç gösterimi.
- `Expedition.java`: Rastgele `char[][]` harita üretimi, oyuncu konumu, enerji, kalıntılar, hamle sayacı ve oyun durumunun yönetimi.
- `ResultStore.java`: Oyun sonuçlarının (`data/results.txt`) UTF-8 formatında okunması, eklenmesi ve en yüksek kazanma skorunun bulunması.

## Derleme ve Çalıştırma (JDK 21)

Kaynak dosyaları derlemek için (proje kök dizininden):
```bash
javac --release 21 -d out src/*.java
