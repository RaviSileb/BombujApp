package com.bombujapp.core.scraper

import org.jsoup.Jsoup

class MediaExtractorEngine {
    fun extractStreamUrl(html: String): String? {
        val document = Jsoup.parse(html)
        val streamMatch = document.select("iframe,video,source").attr("src").ifBlank { null }
        if (streamMatch != null) return streamMatch

        val regex = Regex("https?:\\/\\/[^\"'\\s>]+(?:\\.m3u8|\\.mp4)")
        return regex.find(html)?.value
    }
}
