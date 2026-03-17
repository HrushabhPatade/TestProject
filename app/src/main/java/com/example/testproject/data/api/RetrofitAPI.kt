package com.example.testproject.data.api

import com.example.testproject.data.model.DataModal
import com.example.testproject.data.model.GetDataModal
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface RetrofitAPI {

    @POST("posts")
    suspend fun createPost(@Body dataModal: DataModal): DataModal

    @GET("posts")
    suspend fun getPosts(): List<GetDataModal>
}