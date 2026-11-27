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

## 📚 Daftar Sumber Unggulan (Indonesia & Global)

Pustaka ini mencakup ratusan sumber komik aktif, antara lain:

| Sumber | Bahasa | Status | Proteksi / Tipe |
|---|:---:|:---:|---|
| **CGBUM** | 🇮🇩 Indonesia | ✅ Aktif | Custom Reader JSON / Bypass Mirror |
| **Mgkomik** | 🇮🇩 Indonesia | ✅ Aktif | Multi-domain (`web1`, `web2`) |
| **CosmicScans** | 🇮🇩 Indonesia | ✅ Aktif | Dynamic CDN Pages |
| **KomikIndo** | 🇮🇩 Indonesia | ✅ Aktif | ZManga CMS Engine |
| **Kiryuu** | 🇮🇩 Indonesia | ✅ Aktif | Wp-Manga / Madara Core |
| **KumoPoi** | 🇮🇩 Indonesia | ✅ Aktif | Full Bypass Protection |
| **MangaDex** | 🌐 Multi (EN/ID) | ✅ Aktif | Official REST API v5 |
| **Webtoons** | 🌐 Multi | ✅ Aktif | Mobile App API Mirror |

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
