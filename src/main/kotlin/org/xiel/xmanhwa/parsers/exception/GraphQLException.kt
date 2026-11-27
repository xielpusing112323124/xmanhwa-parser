package org.xiel.xmanhwa.parsers.exception

import okio.IOException
import org.json.JSONArray
import org.xiel.xmanhwa.parsers.InternalParsersApi
import org.xiel.xmanhwa.parsers.util.json.mapJSONNotNull

public class GraphQLException @InternalParsersApi constructor(errors: JSONArray) : IOException() {

	public val messages: List<String> = errors.mapJSONNotNull {
		it.getString("message")
	}

	override val message: String
		get() = messages.joinToString("\n")
}
