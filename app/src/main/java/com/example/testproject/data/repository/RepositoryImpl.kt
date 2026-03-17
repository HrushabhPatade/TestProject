package com.example.testproject.data.repository

import com.example.testproject.data.api.RetrofitAPI
import com.example.testproject.data.model.DataModal
import com.example.testproject.data.model.GetDataModal
import com.example.testproject.domain.repository.MainRepository

class RepositoryImpl(private val api: RetrofitAPI) : MainRepository {

    override suspend fun createPost(dataModal: DataModal): DataModal {
        return api.createPost(dataModal)
    }

    override suspend fun getPosts(): List<GetDataModal> {
        return api.getPosts()
    }
}