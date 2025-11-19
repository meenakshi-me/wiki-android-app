package com.example.myapp.models

data class WikipediaSearchResponse(
    val batchcomplete: String? = null,
    val `continue`: Continue? = null,
    val query: Query?
)

data class Continue(
    val sroffset: Int? = null,
    val `continue`: String? = null
)

data class SearchQuery(
    val searchinfo: SearchInfo? = null,
    val search: List<SearchResult>? = null
)

data class SearchInfo(
    val totalhits: Int? = null,
    val suggestion: String? = null,
    val suggestionsnippet: String? = null
)

data class SearchResult(
    val ns: Int? = null,
    val title: String? = null,
    val pageid: Int? = null,
    val size: Int? = null,
    val wordcount: Int? = null,
    val snippet: String? = null,
    val timestamp: String? = null
)