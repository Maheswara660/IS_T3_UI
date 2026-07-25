package com.maheswara660.infostream.ui.state

import com.maheswara660.infostream.data.model.Article

sealed interface NewsUiState {
    object Loading : NewsUiState
    data class Success(val articles: List<Article>) : NewsUiState
    data class Error(val message: String) : NewsUiState
    object Empty : NewsUiState
}
