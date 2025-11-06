package de.patrickwire.myapplication.catgallery

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class
CatViewModel: ViewModel() {
    var cats by mutableStateOf<List<Cat>>(emptyList())
    var isLoading by mutableStateOf(false)

    var error by mutableStateOf<String?>(null)
    fun loadCats() = viewModelScope.launch {
        isLoading = true; error = null
        try {
            cats = APIClient.catApi.getCats()
            println(cats)
        }
        catch (e: Exception) { error = e.message
        print(e.message)
        }
        finally { isLoading = false }
    }

}