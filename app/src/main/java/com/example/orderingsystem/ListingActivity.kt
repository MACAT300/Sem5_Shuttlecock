package com.example.orderingsystem

import com.example.orderingsystem.data.MockData
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.orderingsystem.adapter.ProductAdapter
import com.example.orderingsystem.models.Details

class ListingActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private lateinit var fullList: List<Details>
    private var selectedCategory = "All"
    private var searchQuery = ""

    private lateinit var btnAll: Button
    private lateinit var btnYONEX: Button
    private lateinit var btnVICTOR: Button
    private lateinit var btnLINING: Button
    private lateinit var btnRSL: Button
    private lateinit var searchEditText: EditText

    // Search优化
    private val searchHandler = Handler(Looper.getMainLooper())
    private var searchRunnable: Runnable? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.listing_page)

        // default data
        fullList = MockData().populateData()
        adapter = ProductAdapter(fullList)

        // button
        btnAll = findViewById(R.id.btnAll)
        btnYONEX = findViewById(R.id.btnYONEX)
        btnVICTOR = findViewById(R.id.btnVICTOR)
        btnLINING = findViewById(R.id.btnLINING)
        btnRSL = findViewById(R.id.btnRSL)

        // Filter ALL
        btnAll.setOnClickListener {
            selectedCategory = "All"
            searchQuery = ""
            searchEditText.setText("")
            applyFilters()
        }

        btnYONEX.setOnClickListener {
            selectedCategory = "YONEX"
            applyFilters()
        }

        btnVICTOR.setOnClickListener {
            selectedCategory = "VICTOR"
            applyFilters()
        }

        btnLINING.setOnClickListener {
            selectedCategory = "LINING"
            applyFilters()
        }

        btnRSL.setOnClickListener {
            selectedCategory = "RSL"
            applyFilters()
        }

        // RecyclerView
        val productRecycler = findViewById<RecyclerView>(R.id.ball_recyclerView)
        productRecycler.layoutManager = LinearLayoutManager(this)
        productRecycler.adapter = adapter


        // Search
        searchEditText = findViewById<EditText>(R.id.searchEditText)


        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = s.toString()
                searchRunnable?.let { searchHandler.removeCallbacks(it) } //cancel last search task
                searchRunnable = Runnable { applyFilters() }
                searchHandler.postDelayed(searchRunnable!!, 300) // Debounce Search
            }
//            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
//                searchQuery = s.toString()
//                applyFilters()
//            }

            override fun afterTextChanged(s: Editable?) {}
        })
        val cartBtn = findViewById<ImageButton>(R.id.shopping_button)
        cartBtn.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
        }
    }

    // Filter data based on category and search query
    private fun applyFilters() {
        val query = searchQuery.trim().lowercase()

        val filtered = fullList.filter { item ->

            val matchCategory =
                selectedCategory == "All" || item.category == selectedCategory

            val matchSearch =
                query.isBlank() ||
                        item.name.lowercase().contains(query) ||
                        item.description.lowercase().contains(query)

            matchCategory && matchSearch
        }

        adapter.updateList(filtered)
    }
}