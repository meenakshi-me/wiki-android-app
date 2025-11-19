package com.example.myapp.api

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

// Data classes defined right here in the same file
data class WikipediaSearchResponse(
    val query: Query?
)

data class Query(
    val searchinfo: SearchInfo?,
    val search: List<SearchResult>?
)

data class SearchInfo(
    val totalhits: Int?
)

data class SearchResult(
    val title: String?,
    val snippet: String?
)

interface WikimediaApiService {
    @GET("w/api.php")
    fun search(
        @Query("action") action: String = "query",
        @Query("format") format: String = "json",
        @Query("list") list: String = "search",
        @Query("srsearch") query: String
    ): Call<WikipediaSearchResponse>
}