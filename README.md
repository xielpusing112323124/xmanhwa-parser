<div align="center">

# ⚡ XManhwa Parsers Engine

[![JitPack](https://jitpack.io/v/xielpusing112323124/xmanhwa-parser.svg)](https://jitpack.io/#xielpusing112323124/xmanhwa-parser)
[![Kotlin Version](https://img.shields.io/badge/Kotlin-2.2.0-7F52FF.svg?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Platform-Android-3DDC84.svg?logo=android&logoColor=white)](https://developer.android.com)
[![Status](https://img.shields.io/badge/Build-Passing-brightgreen.svg)]()
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

**Pustaka Parser Komik, Manhwa, Manhua, dan Manga generasi berikutnya yang cepat, tangguh, dan dioptimalkan khusus untuk ekosistem XManhwa Android Client.**

[Fitur Utama](#-fitur-utama) • [Integrasi Gradle](#-integrasi-gradle) • [Daftar Sumber Unggulan](#-daftar-sumber-unggulan) • [Cara Berkontribusi](#-cara-menambah-parser-baru) • [Arsitektur](#-arsitektur)

---

</div>

## 🌟 Fitur Utama

- 🚀 **Bypass Anti-Bot & Cloudflare Modern**: Terintegrasi langsung dengan proteksi CookieJar, User-Agent dinamis, dan fallback WebView.
- 🔄 **Domain Mirror Auto-Resolver**: Menghindari pemblokiran Internet Positif dengan multi-domain fallback secara dinamis.
- ⚡ **Ultra Fast Scraping**: Ditenagai oleh Jsoup dan coroutines asynchronous untuk pemuatan daftar chapter & halaman gambar super kilat.
- 🛡️ **Zero Tracking & Privacy Focused**: Tidak menyimpan data pengguna dan murni bertindak sebagai reader pipeline.
- 📦 **JitPack Ready**: Langsung bisa dikonsumsi ke dalam Gradle Android tanpa setup kompleks.

---

## 📦 Integrasi Gradle

Tambahkan repository JitPack di `settings.gradle` atau `root build.gradle`:

```groovy
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

Kemudian tambahkan dependensi library di `app/build.gradle`:

```groovy
dependencies {
    implementation 'com.github.xielpusing112323124:xmanhwa-parser:v1.0.0'
}
```

Atau menggunakan Version Catalog (`libs.versions.toml`):

```toml
[versions]
parsers = "b3da86748c" # atau rilis versi terbaru

[libraries]
xmanhwa-parsers = { module = "com.github.xielpusing112323124:xmanhwa-parser", version.ref = "parsers" }
```

---

## 📚 Daftar Sumber Realtime (1245 Sumber Aktif)

> *Total parser terindeks: **1245 sumber** (🇮🇩 Indonesia: **147 sumber**, 🌐 Global: **1098 sumber**). Tabel diperbarui otomatis.*

| Sumber | Bahasa | Domain Utama | Status | File Parser |
|---|:---:|:---:|:---:|:---:|
| **KomikzoId** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikzoId.kt` |
| **NeuManga** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `NeuManga.kt` |
| **SekteKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `SekteKomik.kt` |
| **Comicazen** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Comicazen.kt` |
| **Medusascans** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Medusascans.kt` |
| **Bacami** | 🇮🇩 Indonesia | `v1.bacami.site` | ✅ Aktif | `Bacami.kt` |
| **CGBUM** | 🇮🇩 Indonesia | `cgbum.com` | ✅ Aktif | `CGBUM.kt` |
| **CosmicScans.id** | 🇮🇩 Indonesia | `04.cosmicscans.to` | ✅ Aktif | `CosmicScan.kt` |
| **DoujinDesu** | 🇮🇩 Indonesia | `doujin.desu.xxx` | ✅ Aktif | `DoujinDesuParser.kt` |
| **HentaiCrot** | 🇮🇩 Indonesia | `hentaicrot.com` | ✅ Aktif | `HentaiCrot.kt` |
| **Holotoon** | 🇮🇩 Indonesia | `v1.holotoon.site` | ✅ Aktif | `Holotoon.kt` |
| **Hwago** | 🇮🇩 Indonesia | `02.hwago.xyz` | ✅ Aktif | `Hwago.kt` |
| **Ikiru** | 🇮🇩 Indonesia | `09.ikiru.wtf` | ✅ Aktif | `Ikiru.kt` |
| **Kaikomik** | 🇮🇩 Indonesia | `kaikomik.my.id` | ✅ Aktif | `KaiKomik.kt` |
| **KomikDoujin** | 🇮🇩 Indonesia | `komikdoujin.com` | ✅ Aktif | `KomikDoujin.kt` |
| **KomikAPK** | 🇮🇩 Indonesia | `komikapk.app` | ✅ Aktif | `Komikapk.kt` |
| **KomikNesia** | 🇮🇩 Indonesia | `02.komiknesia.asia` | ✅ Aktif | `Komiknesia.kt` |
| **Kumapage** | 🇮🇩 Indonesia | `www.kumapage.com` | ✅ Aktif | `Kumapage.kt` |
| **LumosKomik** | 🇮🇩 Indonesia | `03.lumosgg.com` | ✅ Aktif | `LumosKomik.kt` |
| **Makota** | 🇮🇩 Indonesia | `v1.makota.asia` | ✅ Aktif | `Makota.kt` |
| **Mangakuri** | 🇮🇩 Indonesia | `mangakuri.online` | ✅ Aktif | `Mangakuri.kt` |
| **ManhwaKu** | 🇮🇩 Indonesia | `manhwaku.biz.id` | ✅ Aktif | `Manhwaku.kt` |
| **NarasiNinja** | 🇮🇩 Indonesia | `narasininja.net` | ✅ Aktif | `NarasiNinja.kt` |
| **Natsu** | 🇮🇩 Indonesia | `natsu.tv` | ✅ Aktif | `Natsu.kt` |
| **PixHentai** | 🇮🇩 Indonesia | `pixhentai.com` | ✅ Aktif | `PixHentai.kt` |
| **Roseveil** | 🇮🇩 Indonesia | `roseveil.org` | ✅ Aktif | `Roseveil.kt` |
| **Ryukomik** | 🇮🇩 Indonesia | `ryukomik.my.id` | ✅ Aktif | `Ryukomik.kt` |
| **Ryzukomik** | 🇮🇩 Indonesia | `baca.ryzukomik.space` | ✅ Aktif | `Ryzukomik.kt` |
| **Shinigami** | 🇮🇩 Indonesia | `s1.shinigami.mx` | ✅ Aktif | `Shinigami.kt` |
| **Softkomik** | 🇮🇩 Indonesia | `softkomik.app` | ✅ Aktif | `Softkomik.kt` |
| **TheManga** | 🇮🇩 Indonesia | `themanga.site` | ✅ Aktif | `TheMangaParser.kt` |
| **Thrive** | 🇮🇩 Indonesia | `thrive.moe` | ✅ Aktif | `Thrive.kt` |
| **Voratoon** | 🇮🇩 Indonesia | `voratoon.co` | ✅ Aktif | `Voratoon.kt` |
| **YuriBase** | 🇮🇩 Indonesia | `yuribase.top` | ✅ Aktif | `Yuribase.kt` |
| **Komiku.cc** | 🇮🇩 Indonesia | `komiku.cc` | ✅ Aktif | `komikucc.kt` |
| **AinzScans** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `AinzScans.kt` |
| **SoulScans** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `SoulScans.kt` |
| **BirdToon** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `BirdToon.kt` |
| **Indo18h** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Indo18h.kt` |
| **Kaguya** | 🇮🇩 Indonesia | `01.kaguya.pro` | ✅ Aktif | `Kaguya.kt` |
| **KlikManga** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KlikManga.kt` |
| **ManhwaHub** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwaHub.kt` |
| **MgKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MgKomik.kt` |
| **Omicaso** | 🇮🇩 Indonesia | `omicaso.org` | ✅ Aktif | `Omicaso.kt` |
| **PojokManga** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `PojokManga.kt` |
| **WorldManhwas** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `WorldManhwas.kt` |
| **XManhwa** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `XManhwa.kt` |
| **YuriLab** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `YuriLab.kt` |
| **AlceaScan** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `AlceaScan.kt` |
| **AlterkaiScans** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `AlterkaiScans.kt` |
| **Apkomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Apkomik.kt` |
| **BacaKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `BacaKomik.kt` |
| **Comic21** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Comic21.kt` |
| **Dojing** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Dojing.kt` |
| **DoujinDesu.click** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `DoujinDesuRip.kt` |
| **DoujinKu** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `DoujinKu.kt` |
| **DuniaKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Duniakomik.kt` |
| **Futari** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Futari.kt` |
| **IzanamiScans** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `IzanamiScans.kt` |
| **Kanzenin** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Kanzenin.kt` |
| **KataKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KataKomik.kt` |
| **KofiScans** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KofiScans.kt` |
| **KomBatch** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomBatch.kt` |
| **KomikAv** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikAvParser.kt` |
| **KomikDewasa.Online** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikDewasa.kt` |
| **KomikRemaja.art** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikDewasaParser.kt` |
| **KomikGo** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikGo.kt` |
| **KomikLokal** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikLokalParser.kt` |
| **KomikLovers** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikLovers.kt` |
| **KomikMama** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikMama.kt` |
| **KomikPix** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikPix.kt` |
| **KomikPoi** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikPoi.kt` |
| **KomikSan** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikSan.kt` |
| **KomikSay** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikSay.kt` |
| **KomikTap** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikTapParser.kt` |
| **komikdewasa.mom** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Komikdewasamom.kt` |
| **Komikindo.live** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Komikindolive.kt` |
| **KomikLokal.mom** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomiklokalCfd.kt` |
| **Komiksin** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Komiksin.kt` |
| **KomikStation** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Komikstation.kt` |
| **Komiku** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Komiku.kt` |
| **Komiku.asia** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Komikuasia.kt` |
| **KumoPoi** | 🇮🇩 Indonesia | `beta.kumopoi.com` | ✅ Aktif | `KumoPoi.kt` |
| **Kyumik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Kyumik.kt` |
| **LianScans** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Lianscans.kt` |
| **Luvyaa** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Luvyaa.kt` |
| **MangaShiro** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MangaShiro.kt` |
| **MangaSusuku** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MangaSusuku.kt` |
| **MangaTale** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MangaTaleParser.kt` |
| **MangaToon** | 🇮🇩 Indonesia | `komik6.mangatoon.cc` | ✅ Aktif | `MangaToon.kt` |
| **MangaDop** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Mangadop.kt` |
| **MangaKita** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MangakKita.kt` |
| **MangaKyo** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Mangakyo.kt` |
| **MangaPoi** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Mangapoi.kt` |
| **MangaYaro** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Mangayaro.kt` |
| **KomikCinta** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwaIndoIcu.kt` |
| **ManhwaIndo** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwaIndoParser.kt` |
| **ManhwaLand.vip** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwaLand.kt` |
| **ManhwaLAND.ink** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwaLandInk.kt` |
| **ManhwaList.org** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwaListOrg.kt` |
| **ManhwaPlus** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwaPlus.kt` |
| **ManhwaDesu** | 🇮🇩 Indonesia | `manhwadesu.shop` | ✅ Aktif | `ManhwadesuParser.kt` |
| **ManhwaList** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ManhwalistParser.kt` |
| **Tenshi** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MasterKomik.kt` |
| **MiHentai** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MiHentai.kt` |
| **MonzeeKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MonzeeKomik.kt` |
| **Ngomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Ngomik.kt` |
| **Noromax** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Noromax.kt` |
| **Otsugami** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Otsugami.kt` |
| **Sasangeyou** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Sasangeyou.kt` |
| **SekaiKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `SekaikomikParser.kt` |
| **SekteDoujin** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Sektedoujin.kt` |
| **SheaKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Sheakomik.kt` |
| **Shirakami** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Shirakami.kt` |
| **SiiKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `SiiKomik.kt` |
| **SirenKomik** | 🇮🇩 Indonesia | `sirenkomik.xyz` | ✅ Aktif | `SirenKomik.kt` |
| **Tukang Komik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Tukangkomik.kt` |
| **WarungKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `WarungKomik.kt` |
| **WebKomikDewasa** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `WebKomikDewasa.kt` |
| **WestManga** | 🇮🇩 Indonesia | `v1.westmanga.my` | ✅ Aktif | `WestmangaParser.kt` |
| **YumeKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `YumeKomik.kt` |
| **KomikId** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikId.kt` |
| **MangaId** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Mangaid.kt` |
| **Kiryuu** | 🇮🇩 Indonesia | `v7.kiryuu.to` | ✅ Aktif | `Kiryuu.kt` |
| **Arlas** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Arlas.kt` |
| **AsupanKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `AsupanKomik.kt` |
| **IchiroManga** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `IchiroManga.kt` |
| **Kishisan** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Kishisan.kt` |
| **KlManhua** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KlManhua.kt` |
| **KomikGes** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikGes.kt` |
| **KomikRealm** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikRealm.kt` |
| **Lepoytl** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Lepoytl.kt` |
| **Magerin** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Magerin.kt` |
| **Mikoroku** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Mikoroku.kt` |
| **NgamenKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `NgamenKomik.kt` |
| **Nimemob** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Nimemob.kt` |
| **OkyyKomik** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `OkyyKomik.kt` |
| **ReYume** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ReYume.kt` |
| **ShiyuraSub** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ShiyuraSub.kt` |
| **Sobatmanku** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Sobatmanku.kt` |
| **ToonCubus** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ToonCubus.kt` |
| **UlasComic** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `UlasComic.kt` |
| **Hensekai** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `Hensekai.kt` |
| **KomikIndo.info** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `KomikIndoInfo.kt` |
| **MaidId** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `MaidId.kt` |
| **ShiroDoujin** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `ShiroDoujin.kt` |
| **YuraManga** | 🇮🇩 Indonesia | `-` | ✅ Aktif | `YuraManga.kt` |
| **LineWebtoons English** | 🌐 Global / EN | `webtoons.com` | ✅ Aktif | `LineWebtoonsParser.kt` |
| **Manga Ball (Arabic)** | 🌐 Global / AR | `-` | ✅ Aktif | `MangaBall.kt` |
| **MangaFire (English)** | 🌐 Global / EN | `mangafire.to` | ✅ Aktif | `MangaFireParser.kt` |
| **MANGA Plus English** | 🌐 Global / EN | `mangaplus.shueisha.co.jp` | ✅ Aktif | `MangaPlusParser.kt` |
| **NineManga English** | 🌐 Global / EN | `-` | ✅ Aktif | `NineMangaParser.kt` |
| **OniSaga (English)** | 🌐 Global / EN | `onisaga.com` | ✅ Aktif | `OniSaga.kt` |
| **Webtoons English** | 🌐 Global / EN | `webtoons.com` | ✅ Aktif | `WebtoonsParser.kt` |
| **WeebDex (English)** | 🌐 Global / EN | `weebdex.org` | ✅ Aktif | `WeebDex.kt` |
| **PapScan** | 🌐 Global / FR | `-` | ✅ Aktif | `PapScan.kt` |
| **Manga Swat** | 🌐 Global / AR | `meshmanga.com` | ✅ Aktif | `AppSwat.kt` |
| **Azoramoon** | 🌐 Global / AR | `azoramoon.com` | ✅ Aktif | `Azoramoon.kt` |
| **Dilar Tube** | 🌐 Global / AR | `v2.dilar.tube` | ✅ Aktif | `DilarTube.kt` |
| **FlixScans.net** | 🌐 Global / AR | `flixscans.net` | ✅ Aktif | `FlixScans.kt` |
| **Hentaman** | 🌐 Global / AR | `hentaman.net` | ✅ Aktif | `HentaMan.kt` |
| **MangaStorm** | 🌐 Global / AR | `mangastorm.org` | ✅ Aktif | `MangaStorm.kt` |
| **Prochan** | 🌐 Global / AR | `prochan.pro` | ✅ Aktif | `Prochan.kt` |
| **TeamXNovel** | 🌐 Global / AR | `olympustaff.com` | ✅ Aktif | `TeamXNovel.kt` |
| **VipManga** | 🌐 Global / AR | `vipmanga.org` | ✅ Aktif | `Vipmanga.kt` |
| **Waveteamy** | 🌐 Global / AR | `waveteamy.com` | ✅ Aktif | `Waveteamy.kt` |
| **Anibel** | 🌐 Global / BE | `anibel.net` | ✅ Aktif | `AnibelParser.kt` |
| **MangaHaus** | 🌐 Global / DE | `-` | ✅ Aktif | `MangaHaus.kt` |
| **EnLigneManga** | 🌐 Global / FR | `-` | ✅ Aktif | `EnLigneManga.kt` |
| **FrManga** | 🌐 Global / FR | `-` | ✅ Aktif | `FrManga.kt` |
| **SeineManga** | 🌐 Global / FR | `-` | ✅ Aktif | `SeineManga.kt` |
| **MangaKoinu** | 🌐 Global / JA | `-` | ✅ Aktif | `MangaKoinu.kt` |
| *...dan 1073 sumber lainnya* | 🌐 Multi-Language | - | ✅ Aktif | Lihat folder `site/` |


---

## 🛠️ Cara Menambah Parser Baru

Setiap parser dibuat dengan pola Kotlin idiomatik yang bersih:

```kotlin
@MangaSourceParser("NAMA_SUMBER", "Nama Tampilan", "id")
internal class NamaSumber(context: MangaLoaderContext) : 
    PagedMangaParser(context, MangaSource.NAMA_SUMBER, 20) {

    override val configKeyDomain = ConfigKey.Domain("domain1.com", "domain2.com")

    override suspend fun getListPage(page: Int, filter: MangaListFilter?): List<Manga> {
        val doc = context.httpClient.get(pageUrl).parseHtml()
        return doc.select(".komik-item").map { el ->
            Manga(
                id = el.attr("href"),
                title = el.select(".title").text(),
                coverUrl = el.select("img").attr("src")
            )
        }
    }
}
```

---

## 🏗️ Struktur Proyek

```
xmanhwa-parser/
├── kotatsu-parsers-ksp/   # KSP Annotation processor untuk auto-register sumber
├── src/main/kotlin/
│   └── org/koitharu/kotatsu/parsers/
│       ├── model/         # Data class: Manga, Chapter, Page, Filter
│       ├── site/          # Ratusan implementasi parser per bahasa (id, en, ja, dll)
│       └── util/          # Helper: Jsoup, OkHttp, Coroutines, AES Decryption
└── jitpack.yml            # Konfigurasi JDK 17 & build pipeline JitPack
```

---

## 🤝 Kontribusi

Pull requests dan laporan issue sangat diterima!
1. Fork repository ini
2. Buat branch fitur baru (`git checkout -b feature/tambah-sumber`)
3. Commit perubahan (`git commit -m 'Menambahkan parser WebKomik'`)
4. Push ke branch (`git push origin feature/tambah-sumber`)
5. Buka Pull Request

---

## ⚖️ Lisensi

Proyek ini dilisensikan di bawah **Apache License 2.0**. Lihat file [LICENSE](LICENSE) untuk informasi lebih lanjut.

<div align="center">
  <sub>Dibangun dengan ❤️ untuk komunitas pembaca komik Indonesia & dunia.</sub>
</div>
