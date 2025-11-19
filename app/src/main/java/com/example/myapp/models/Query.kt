package com.example.myapp.models

data class Query(
    val searchinfo: SearchInfo?,
    val search: List<SearchResult>?
)