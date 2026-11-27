package org.xiel.xmanhwa.parsers.site.mangareader.es

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.mangareader.MangaReaderParser
import org.xiel.xmanhwa.parsers.Broken

@Broken
@MangaSourceParser("CARTELDEMANHWAS", "Cartel De Manhwas", "es")
internal class CartelDeManhwas(context: MangaLoaderContext) :
	MangaReaderParser(
		context,
		MangaParserSource.CARTELDEMANHWAS,
		"cartelmanhwas.net",
		pageSize = 20,
		searchPageSize = 20,
	) {
	override val listUrl = "/series"
	override val datePattern = "MMM d, yyyy"
}
