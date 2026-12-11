package com.airo.app

sealed class Command {
    data class Open(val appName: String) : Command()
}

object CommandParser {
    private val openRegex = Regex("""^(?:airo\s+)?buka\s+(.+)$""", RegexOption.IGNORE_CASE)

    fun parse(text: String): Command? {
        val match = openRegex.find(text.trim()) ?: return null
        return Command.Open(match.groupValues[1])
    }
}
