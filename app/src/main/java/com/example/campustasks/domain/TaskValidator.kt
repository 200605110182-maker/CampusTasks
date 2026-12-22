package com.example.campustasks.domain

object TaskValidator {
    const val MIN_TITLE_LENGTH = 3
    const val MAX_TITLE_LENGTH = 80
    const val MIN_ESTIMATED_MINUTES = 5
    const val MAX_ESTIMATED_MINUTES = 480

    fun normalizeTitle(rawTitle: String): String =
        rawTitle.trim().replace(Regex("\\s+"), " ")

    fun normalizeDescription(rawDescription: String?): String? =
        rawDescription?.trim()?.takeIf { it.isNotEmpty() }

    fun normalizeTags(rawTags: Iterable<String>): Set<String> =
        rawTags.map { it.trim().lowercase() }.toSet()

    fun validateTitle(title: String): String? {
        val normalized = normalizeTitle(title)
        return when {
            normalized.length < MIN_TITLE_LENGTH ->
                "Title must be at least $MIN_TITLE_LENGTH characters."
            normalized.length > MAX_TITLE_LENGTH ->
                "Title must be at most $MAX_TITLE_LENGTH characters."
            else -> null
        }
    }

    fun validateEstimatedMinutes(minutes: Int): String? = when {
        minutes < MIN_ESTIMATED_MINUTES ->
            "Estimated minutes must be at least $MIN_ESTIMATED_MINUTES."
        minutes > MAX_ESTIMATED_MINUTES ->
            "Estimated minutes must be at most $MAX_ESTIMATED_MINUTES."
        else -> null
    }

    fun validateTags(tags: Iterable<String>): String? {
        val hasBlank = tags.any { it.isBlank() }
        return if (hasBlank) "Tags must not contain blank values." else null
    }

    fun validateAll(
        title: String,
        estimatedMinutes: Int,
        tags: Iterable<String>
    ): List<String> = listOfNotNull(
        validateTitle(title),
        validateEstimatedMinutes(estimatedMinutes),
        validateTags(tags)
    )
}
