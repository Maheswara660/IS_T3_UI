package com.maheswara660.infostream.data.repository

import com.maheswara660.infostream.data.api.NewsApiService
import com.maheswara660.infostream.data.model.Article
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NewsRepository(private val apiService: NewsApiService) {
    suspend fun getTopHeadlines(category: String): Result<List<Article>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getTopHeadlines(category)
            val articles = response.articles ?: emptyList()
            // Filter out empty, removed, or invalid articles
            val filteredArticles = articles.filter { 
                !it.title.isNullOrBlank() && 
                it.title != "[Removed]" && 
                !it.description.isNullOrBlank()
            }
            Result.success(filteredArticles)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
