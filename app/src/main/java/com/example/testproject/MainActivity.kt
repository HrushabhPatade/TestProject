package com.example.testproject

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.testproject.data.api.RetrofitAPI
import com.example.testproject.data.model.DataModal
import com.example.testproject.data.repository.RepositoryImpl
import com.example.testproject.presentation.MainViewModel
import com.example.testproject.presentation.MainViewModelFactory
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var nameEdt: EditText
    private lateinit var jobEdt: EditText
    private lateinit var postDataBtn: Button

    private lateinit var idGetPost: Button
    private lateinit var responseTV: TextView

    private lateinit var recyclerView: RecyclerView
    private lateinit var loadingPB: ProgressBar

    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        nameEdt = findViewById(R.id.idEdtName)
        jobEdt = findViewById(R.id.idEdtJob)
        postDataBtn = findViewById(R.id.idBtnPost)
        responseTV = findViewById(R.id.idTVResponse)
        loadingPB = findViewById(R.id.idLoadingPB)
        idGetPost = findViewById(R.id.idGetPost)
        recyclerView = findViewById(R.id.recyclerView)

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(RetrofitAPI::class.java)
        val repository = RepositoryImpl(api)

        viewModel = ViewModelProvider(
            this,
            MainViewModelFactory(repository)
        )[MainViewModel::class.java]

        // OBSERVE DATA 🔥
        viewModel.postList.observe(this) { list ->
            recyclerView.layoutManager = LinearLayoutManager(this)
            recyclerView.adapter = PostAdapter(list)
        }

        viewModel.postResponse.observe(this) {
            responseTV.text = "Name: ${it.name} Job: ${it.job}"
        }

        viewModel.error.observe(this) {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }

        idGetPost.setOnClickListener {
            viewModel.getPosts()
        }

        postDataBtn.setOnClickListener {
            viewModel.createPost(
                nameEdt.text.toString(),
                jobEdt.text.toString()
            )
        }
    }
}