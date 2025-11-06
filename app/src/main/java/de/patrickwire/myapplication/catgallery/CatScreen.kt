package de.patrickwire.myapplication.catgallery

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@Composable
fun CatScreen(vm: CatViewModel = viewModel ()) {
    val cats = vm.cats
    val loading = vm.isLoading
    val error = vm.error
    LaunchedEffect(Unit) {
        vm.loadCats()
    }
    when{
        loading -> CircularProgressIndicator()
        error != null -> Text(error)
        else -> CatList(cats)
    }
}

@Composable
fun CatList(
   cats: List<Cat>
){
    println(cats)
    LazyColumn { items(cats) { CatItem(it) } }
}

@Composable
fun CatItem(cat: Cat){
    Text(cat.url)
    AsyncImage(
        model = cat.url,
        contentDescription = cat.id
    )
}

