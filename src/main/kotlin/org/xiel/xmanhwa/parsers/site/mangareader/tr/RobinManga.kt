package org.xiel.xmanhwa.parsers.site.mangareader.tr

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaListFilterCapabilities
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.mangareader.MangaReaderParser
import org.xiel.xmanhwa.parsers.Broken

@Broken
@MangaSourceParser("ROBINMANGA", "RobinManga", "tr")
internal class RobinManga(context: MangaLoaderContext) :
	MangaReaderParser(
		context,
		MangaParserSource.ROBINMANGA,
		"www.guildknives.com",
		pageSize = 20,
		searchPageSize = 25,
	) {
	override val filterCapabilities: MangaListFilterCapabilities
		get() = super.filterCapabilities.copy(
			isTagsExclusionSupported = false,
		)
}
