package org.xiel.xmanhwa.parsers.site.mangareader.tr

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.initmanga.InitMangaParser

@MangaSourceParser("MERLINSCANS", "MerlinScans", "tr")
internal class MerlinScans(context: MangaLoaderContext) :
	InitMangaParser(
		context = context,
		source = MangaParserSource.MERLINSCANS,
		domain = "merlintoon.com",
		pageSize = 20,
		searchPageSize = 20,
		latestUrlSlug = "son-guncellenenler",
	)
