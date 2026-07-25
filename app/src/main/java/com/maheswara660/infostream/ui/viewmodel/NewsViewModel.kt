package com.maheswara660.infostream.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.maheswara660.infostream.data.api.NewsApiService
import com.maheswara660.infostream.data.repository.NewsRepository
import com.maheswara660.infostream.ui.state.NewsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.UnknownHostException

class NewsViewModel(private val repository: NewsRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    private val _currentCategory = MutableStateFlow("general")
    val currentCategory: StateFlow<String> = _currentCategory.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        loadNews("general")
    }

    fun selectCategory(category: String) {
        if (_currentCategory.value != category) {
            _currentCategory.value = category
            loadNews(category)
        }
    }

    fun refreshNews() {
        viewModelScope.launch {
            _isRefreshing.value = true
            fetchNews(_currentCategory.value)
            _isRefreshing.value = false
        }
    }

    fun loadNews(category: String) {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            fetchNews(category)
        }
    }

    private suspend fun fetchNews(category: String) {
        val result = repository.getTopHeadlines(category)
        result.onSuccess { articles ->
            if (articles.isEmpty()) {
                _uiState.value = NewsUiState.Empty
            } else {
                _uiState.value = NewsUiState.Success(articles)
            }
        }.onFailure { exception ->
            val errorMessage = when (exception) {
                is UnknownHostException -> "No internet connection. Please check your network and try again."
                is IOException -> "Network error. Failed to load news stream."
                else -> exception.localizedMessage ?: "An unexpected error occurred."
            }
            _uiState.value = NewsUiState.Error(errorMessage)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val apiService = NewsApiService.create()
                val repository = NewsRepository(apiService)
                return NewsViewModel(repository) as T
            }
        }
    }
}
