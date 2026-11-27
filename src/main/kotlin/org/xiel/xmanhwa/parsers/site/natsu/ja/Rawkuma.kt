package org.dokiteam.doki.parsers.site.natsu.ja

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.config.ConfigKey
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.natsu.NatsuParser

@MangaSourceParser("RAWKUMA", "Rawkuma", "ja")
internal class Rawkuma(context: MangaLoaderContext) :
    NatsuParser(context, MangaParserSource.RAWKUMA, 24) {
    override val configKeyDomain = ConfigKey.Domain("rawkuma.net")
}
