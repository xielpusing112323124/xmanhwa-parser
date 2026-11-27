package org.xiel.xmanhwa.parsers.site.zeistmanga.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.zeistmanga.ZeistMangaParser

@MangaSourceParser("KOMIKREALM", "KomikRealm", "id")
internal class KomikRealm(context: MangaLoaderContext) :
	ZeistMangaParser(context, MangaParserSource.KOMIKREALM, "komikrealm.org")
