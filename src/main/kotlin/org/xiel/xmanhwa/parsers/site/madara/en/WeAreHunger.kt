package org.xiel.xmanhwa.parsers.site.madara.en

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.madara.MadaraParser

@MangaSourceParser("WEAREHUNGER", "WeAreHunger", "en")
internal class WeAreHunger(context: MangaLoaderContext) :
	MadaraParser(context, MangaParserSource.WEAREHUNGER, "www.wearehunger.site")
