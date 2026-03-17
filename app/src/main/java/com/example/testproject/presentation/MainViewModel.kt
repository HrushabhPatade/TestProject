package com.example.testproject.presentation

import androidx.lifecycle.*
import com.example.testproject.data.model.DataModal
import com.example.testproject.data.model.GetDataModal
import com.example.testproject.domain.repository.MainRepository
import kotlinx.coroutines.launch

class MainViewModel(private val repository: MainRepository) : ViewModel() {

    val postResponse = MutableLiveData<DataModal>()
    val postList = MutableLiveData<List<GetDataModal>>()
    val error = MutableLiveData<String>()

    fun createPost(name: String, job: String) {
        viewModelScope.launch {
            try {
                val response = repository.createPost(DataModal(name, job))
                postResponse.value = response
            } catch (e: Exception) {
                error.value = e.message
            }
        }
    }

    fun getPosts() {
        viewModelScope.launch {
            try {
                val list = repository.getPosts()
                postList.value = list
            } catch (e: Exception) {
                error.value = e.message
            }
        }
    }
}