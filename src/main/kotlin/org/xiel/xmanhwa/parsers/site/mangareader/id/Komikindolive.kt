package org.xiel.xmanhwa.parsers.site.mangareader.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.ContentType
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.mangareader.MangaReaderParser

@MangaSourceParser("KOMIKINDO_LIVE", "Komikindo.live", "id", ContentType.HENTAI)
internal class KomikindoLive(context: MangaLoaderContext) :
	MangaReaderParser(context, MangaParserSource.KOMIKINDO_LIVE, "komikindo.live", pageSize = 20, searchPageSize = 10) {
	override val datePattern = "MMMM d, yyyy"
}
