package com.example.posts.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.posts.api.ApiClient
import com.example.posts.api.ApiInterface
import com.example.posts.models.PostsResponseItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel: ViewModel() {
    var _postData = MutableStateFlow<ArrayList<PostsResponseItem>>(ArrayList<PostsResponseItem>())
    val postData: StateFlow<ArrayList<PostsResponseItem>>
        get() = _postData

    init {
        val apiInterface = ApiClient.getRetrofitInstance().create(ApiInterface::class.java)
        viewModelScope.launch {
            var responce = apiInterface.getPost()
            responce.body()?.let {
                _postData.value= responce.body()!!
            }


        }
    }
}