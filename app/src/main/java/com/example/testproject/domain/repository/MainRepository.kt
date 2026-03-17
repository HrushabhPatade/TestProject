package com.example.testproject.domain.repository

import com.example.testproject.data.model.DataModal
import com.example.testproject.data.model.GetDataModal

interface MainRepository {

    suspend fun createPost(dataModal: DataModal): DataModal

    suspend fun getPosts(): List<GetDataModal>
}