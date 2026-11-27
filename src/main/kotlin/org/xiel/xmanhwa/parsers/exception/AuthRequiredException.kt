package org.xiel.xmanhwa.parsers.exception

import okio.IOException
import org.xiel.xmanhwa.parsers.InternalParsersApi
import org.xiel.xmanhwa.parsers.model.MangaSource

/**
 * Authorization is required for access to the requested content
 */
public class AuthRequiredException @InternalParsersApi @JvmOverloads constructor(
	public val source: MangaSource,
	cause: Throwable? = null,
) : IOException("Authorization required", cause)
