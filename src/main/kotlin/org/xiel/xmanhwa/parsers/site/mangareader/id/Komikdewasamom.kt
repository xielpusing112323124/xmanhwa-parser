package org.xiel.xmanhwa.parsers.site.mangareader.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.ContentType
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.mangareader.MangaReaderParser

@MangaSourceParser("KOMIKDEWASA_MOM", "komikdewasa.mom", "id", ContentType.HENTAI)
internal class komikdewasamom(context: MangaLoaderContext) :
	MangaReaderParser(context, MangaParserSource.KOMIKDEWASA_MOM, "komikdewasa.mom", pageSize = 20, searchPageSize = 10) {
	override val datePattern = "MMMM d, yyyy"
}
