package org.xiel.xmanhwa.parsers.site.comicaso.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.comicaso.ComicasoParser

@MangaSourceParser("COMICAZEN", "Comicazen", "id")
internal class Comicazen(context: MangaLoaderContext) :
	ComicasoParser(context, MangaParserSource.COMICAZEN, "v3.comicaso.pro", pageSize = 20) {

	override val apiSource: String = "comicazen"
}