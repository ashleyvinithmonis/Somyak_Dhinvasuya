package com.example.somiyakharsiya.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.somiyakharsiya.data.Hymn
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import java.io.IOException

class HymnViewModel(application: Application) : AndroidViewModel(application) {

    private val _hymns = MutableStateFlow<List<Hymn>>(emptyList())
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedAlphabet = MutableStateFlow<String?>(null)
    val selectedAlphabet: StateFlow<String?> = _selectedAlphabet

    val availableAlphabets: StateFlow<List<String>> = _hymns
        .map { hymns -> hymns.map { it.alphabet }.distinct().sorted() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredHymns: StateFlow<List<Hymn>> = combine(_hymns, _searchQuery, _selectedAlphabet) { hymns, query, alphabet ->
        val normalizedQuery = query.lowercase().replace(Regex("[^a-z0-9]"), "")
        hymns.filter { hymn ->
            val normalizedNumber = hymn.referenceNo.lowercase().replace(Regex("[^a-z0-9]"), "")
            val matchesQuery = normalizedQuery.isEmpty() || normalizedNumber.contains(normalizedQuery)
            val matchesAlphabet = alphabet == null || hymn.alphabet == alphabet
            matchesQuery && matchesAlphabet
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val json = Json { 
        ignoreUnknownKeys = true 
        coerceInputValues = true
    }

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch(Dispatchers.IO) {
            _isLoading.value = true
            try {
                val context = getApplication<Application>()
                val indexJson = context.assets.open("index.json").bufferedReader().use { it.readText() }
                val indexHymns = json.decodeFromString<List<Hymn>>(indexJson)
                
                // Load lyrics for each hymn from separate txt files
                val fullHymns = indexHymns.map { hymn ->
                    val lyrics = try {
                        context.assets.open("hymns/${hymn.referenceNo}.txt").bufferedReader().use { it.readText() }
                    } catch (e: IOException) {
                        "Lyrics not available for ${hymn.referenceNo}"
                    }
                    hymn.copy(lyrics = lyrics)
                }
                
                _hymns.value = fullHymns
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onAlphabetSelect(alphabet: String?) {
        _selectedAlphabet.value = if (_selectedAlphabet.value == alphabet) null else alphabet
    }

    fun getHymnByNumber(number: String): Hymn? {
        // Handle both "A.1" and "A-1"
        val normalized = number.replace(".", "-")
        return _hymns.value.find { it.referenceNo == normalized || it.number == number }
    }
}
