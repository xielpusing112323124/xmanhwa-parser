package org.xiel.xmanhwa.parsers.site.mangareader.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaListFilterCapabilities
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.mangareader.MangaReaderParser
import java.util.*

@MangaSourceParser("WEBKOMIKDEWASA", "WebKomikDewasa", "id")
internal class WebKomikDewasa(context: MangaLoaderContext) :
	MangaReaderParser(context, MangaParserSource.WEBKOMIKDEWASA, "webkomikdewasa.top", pageSize = 20, searchPageSize = 10) {
	override val listUrl = "/series"
	override val datePattern = "MMM d, yyyy"
	override val sourceLocale: Locale = Locale.ENGLISH

	override val filterCapabilities: MangaListFilterCapabilities
		get() = super.filterCapabilities.copy(
			isTagsExclusionSupported = false,
		)
  }
