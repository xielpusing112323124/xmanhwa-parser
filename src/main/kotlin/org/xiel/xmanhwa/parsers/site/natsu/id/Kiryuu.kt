package org.xiel.xmanhwa.parsers.site.natsu.id

import org.xiel.xmanhwa.parsers.MangaLoaderContext
import org.xiel.xmanhwa.parsers.MangaSourceParser
import org.xiel.xmanhwa.parsers.config.ConfigKey
import org.xiel.xmanhwa.parsers.model.MangaParserSource
import org.xiel.xmanhwa.parsers.site.natsu.NatsuParser

@MangaSourceParser("KIRYUU", "Kiryuu", "id")
internal class Kiryuu(context: MangaLoaderContext) :
	NatsuParser(context, MangaParserSource.KIRYUU, pageSize = 24) {

	override val configKeyDomain = ConfigKey.Domain(
		"v7.kiryuu.to",
		"v6.kiryuu.to",
		"v5.kiryuu.to",
		"v4.kiryuu.to",
		"v3.kiryuu.to",
		"v2.kiryuu.to",
		"v1.kiryuu.to",
	)

	override fun onCreateConfig(keys: MutableCollection<ConfigKey<*>>) {
		super.onCreateConfig(keys)
		keys.add(ConfigKey.DisableUpdateChecking(defaultValue = true))
	}
}