package org.xiel.xmanhwa.parsers.site.madara.en

import org.xiel.xmanhwa.parsers.Broken
import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.madara.MadaraParser

@Broken
@MangaSourceParser("GOODGIRLS", "GoodGirls", "en")
internal class GoodGirls(context: MangaLoaderContext) :
	MadaraParser(context, MangaParserSource.GOODGIRLS, "goodgirls.moe", 10) {
	override val selectDesc = "div.post-content_item:contains(Synopsis) div.summary-content"
}
