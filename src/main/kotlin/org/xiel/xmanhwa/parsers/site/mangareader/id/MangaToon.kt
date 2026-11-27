package org.xiel.xmanhwa.parsers.site.mangareader.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.config.ConfigKey
import org.xiel.xmanhwa.parsers.model.ContentType
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.mangareader.MangaReaderParser

@MangaSourceParser("MANGATOON", "MangaToon", "id", ContentType.HENTAI)
internal class Mangatoon(context: MangaLoaderContext) :
    MangaReaderParser(context, MangaParserSource.MANGATOON, "komik6.mangatoon.cc", pageSize = 20, searchPageSize = 10) {

    override val configKeyDomain = ConfigKey.Domain(
        "komik6.mangatoon.cc",
        "komik5.mangatoon.cc",
        "komik4.mangatoon.cc",
        "komik3.mangatoon.cc",
        "komik2.mangatoon.cc",
        "komik1.mangatoon.cc"
    )

    override val datePattern = "MMM d, yyyy"
}
