package com.example.posts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.posts.ui.theme.PostsTheme
import com.example.posts.viewmodel.PostViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ListViewScreen(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ListViewScreen(name: String, modifier: Modifier = Modifier) {
    val viewModel  = PostViewModel()

    val posts=viewModel.postData.collectAsStateWithLifecycle()
    Box(modifier = modifier.fillMaxWidth()){
        LazyColumn() {
            items(posts.value)
            {
                it ->

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(it.title)
                        Text(it.body)
                    }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListViewScreenPreview() {
    PostsTheme {
        ListViewScreen("Android")
    }
}