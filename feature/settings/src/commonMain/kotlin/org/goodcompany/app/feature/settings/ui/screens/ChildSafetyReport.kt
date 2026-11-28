package org.goodcompany.app.feature.settings.ui.screens

/** Where child safety reports go. Same address as the published child safety standards. */
internal const val CHILD_SAFETY_EMAIL = "play-store-neteinstein@googlegroups.com"

/** A `mailto:` link to [CHILD_SAFETY_EMAIL] with [subject] and [body] prefilled (percent-encoded UTF-8). */
internal fun childSafetyReportUri(subject: String, body: String): String =
    "mailto:$CHILD_SAFETY_EMAIL?subject=${percentEncode(subject)}&body=${percentEncode(body)}"

private fun percentEncode(text: String): String = buildString {
    for (byte in text.encodeToByteArray()) {
        val c = byte.toInt() and 0xFF
        val unreserved = c in 'A'.code..'Z'.code || c in 'a'.code..'z'.code || c in '0'.code..'9'.code ||
            c == '-'.code || c == '_'.code || c == '.'.code || c == '~'.code
        if (unreserved) {
            append(c.toChar())
        } else {
            append('%')
            append("0123456789ABCDEF"[c shr 4])
            append("0123456789ABCDEF"[c and 0xF])
        }
    }
}
