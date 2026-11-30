# No XP Cost

Mod Fabric untuk Minecraft **26.3** yang menghilangkan biaya XP (experience level)
saat memakai **anvil** dan **enchanting table**. Perbaiki, gabungkan, ganti nama item
di anvil, atau pilih enchant di meja enchant — level XP kamu tidak akan berkurang
sama sekali. Lapis lazuli di enchanting table tetap terpakai seperti biasa.

Dibuat oleh **Alpoyy**.

## Cara kerjanya

Mod ini pakai **Mixin** (lewat Fabric Loader), bukan ubah file Minecraft asli:

- `AnvilScreenHandlerMixin` → mencegat `AnvilMenu#onTake`, membatalkan pemanggilan
  `giveExperienceLevels()` yang biasanya mengurangi XP saat kamu mengambil hasil
  dari anvil.
- `EnchantmentScreenHandlerMixin` → mencegat `Player#onEnchantmentPerformed`,
  menolak biaya XP saat kamu memilih salah satu opsi enchant.

Mixin-nya di-scope hanya ke dua hal itu, jadi XP yang kamu dapat dari hal lain
(membunuh mob, menambang, melebur, dll) tidak ikut terpengaruh.

Sistem XP tetap normal: XP dari mob drop, penambangan, melebur, dan XP orb
berjalan seperti biasa.

## Build

Butuh **Java 25** (dibutuhkan Minecraft 26.3) dan koneksi internet (Gradle
Wrapper akan download Minecraft, Fabric Loader, dan Fabric API saat build
pertama). Minecraft 26.3 tidak lagi menggunakan obfusasi, jadi tidak perlu
Yarn mappings.

```bash
# Linux / macOS
./gradlew build

# Windows
gradlew.bat build
```

Hasil `.jar` ada di `build/libs/noxpcost-2.0.0-mc26.3.jar` — tinggal taruh di
folder `mods` instance Fabric kamu (butuh **Fabric Loader 0.20.1** +
**Fabric API 0.165.2+26.3** terpasang juga).

## Versi yang dipakai

| Komponen       | Versi              |
|----------------|--------------------|
| Minecraft      | 26.3               |
| Fabric Loader  | 0.20.1             |
| Fabric API     | 0.165.2+26.3       |
| Java           | 25                 |
| Gradle (wrapper)| 9.7.0             |
| Fabric Loom    | 1.18.4             |
| Mod version    | 2.0.0-mc26.3       |

Versi dicek dari sumber resmi (fabricmc.net dan Maven FabricMC) sebelum build.

## Struktur project

```
noxpcost/
├─ build.gradle
├─ settings.gradle
├─ gradle.properties
├─ gradlew / gradlew.bat
├─ gradle/wrapper/
├─ LICENSE
└─ src/main/
   ├─ java/dev/zet/noxpcost/
   │  ├─ NoXpCostMod.java                  (entrypoint mod)
   │  └─ mixin/
   │     ├─ AnvilScreenHandlerMixin.java
   │     └─ EnchantmentScreenHandlerMixin.java
   └─ resources/
      ├─ fabric.mod.json
      ├─ noxpcost.mixins.json
      └─ assets/noxpcost/icon.png
```

## Cloud Build & Release (GitHub Actions)

Source ini menyertakan `.github/workflows/release.yml`. Push ke branch `main`,
atau buat tag versi (contoh `v2.0.0-mc26.3`), maka GitHub Actions akan:

1. Build dengan Gradle Wrapper dan Java 25
2. Validasi production JAR, `fabric.mod.json`, dan kelas Mixin
3. Unggah artifact `No-XP-Cost-MC-26.3`
4. Saat tag versi dipush, buat GitHub Release dan pasang production JAR

Buka **Actions → Release No XP Cost → Run workflow** untuk memicu build secara
manual. Jika berhasil, unduh artifact berisi `noxpcost-2.0.0-mc26.3.jar`.

## Credits

Dibuat oleh **Alpoyy**. Lisensi CC0-1.0.
