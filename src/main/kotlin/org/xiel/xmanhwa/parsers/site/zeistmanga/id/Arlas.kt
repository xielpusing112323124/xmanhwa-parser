package org.xiel.xmanhwa.parsers.site.zeistmanga.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.zeistmanga.ZeistMangaParser

@MangaSourceParser("ARLAS", "Arlas", "id")
internal class Arlas(context: MangaLoaderContext) :
	ZeistMangaParser(context, MangaParserSource.ARLAS, "www.arlas.my.id")
