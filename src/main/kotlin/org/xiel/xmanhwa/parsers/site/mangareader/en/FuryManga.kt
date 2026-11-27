package org.xiel.xmanhwa.parsers.site.mangareader.en

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.mangareader.MangaReaderParser

@MangaSourceParser("FURYMANGA", "KingOfScans", "en")
internal class FuryManga(context: MangaLoaderContext) :
	MangaReaderParser(context, MangaParserSource.FURYMANGA, "myshojo.com", pageSize = 30, searchPageSize = 10) {
	override val listUrl = "/comics"
}
