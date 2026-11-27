package org.xiel.xmanhwa.parsers.site.madara.vi

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.madara.MadaraParser
import org.xiel.xmanhwa.parsers.Broken

@Broken("No longer available")
@MangaSourceParser("FECOMICC", "Fecomic", "vi")
internal class Fecomicc(context: MangaLoaderContext) :
	MadaraParser(context, MangaParserSource.FECOMICC, "mangasup.net", 9) {
	override val listUrl = "comic/"
	override val tagPrefix = "the-loai/"
	override val datePattern = "dd/MM/yyyy"
}
