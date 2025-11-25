package com.example.marketpricetracker.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.widget.SearchView
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.marketpricetracker.R
import com.example.marketpricetracker.adapters.CommodityAdapter
import com.example.marketpricetracker.data.Commodity
import com.example.marketpricetracker.data.DatabaseHelper
import com.example.marketpricetracker.utils.SessionManager
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CommodityAdapter
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var sessionManager: SessionManager
    private lateinit var fabFilter: FloatingActionButton
    private var allCommodities: List<Commodity> = emptyList()
    private var currentMarketFilter: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        initializeComponents()
        setupRecyclerView()
        loadCommodities()
        setupClickListeners()
    }

    private fun initializeComponents() {
        sessionManager = SessionManager(this)
        databaseHelper = DatabaseHelper(this)
        recyclerView = findViewById(R.id.recyclerViewCommodities)
        fabFilter = findViewById(R.id.fabFilter)
    }

    private fun setupRecyclerView() {
        adapter = CommodityAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun loadCommodities() {
        allCommodities = databaseHelper.getAllCommodities()
        adapter.updateData(allCommodities)
    }

    private fun setupClickListeners() {
        fabFilter.setOnClickListener {
            showMarketFilterDialog()
        }
    }

    private fun showMarketFilterDialog() {
        val markets = arrayOf("All Markets", "Lilongwe Market", "Blantyre Market", "Mzuzu Market")
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle("Filter by Market")
            .setItems(markets) { _, which ->
                when (which) {
                    0 -> {
                        currentMarketFilter = null
                        adapter.updateData(allCommodities)
                    }
                    else -> {
                        currentMarketFilter = markets[which]
                        val filteredCommodities = databaseHelper.getCommoditiesByMarket(markets[which])
                        adapter.updateData(filteredCommodities)
                    }
                }
            }
            .show()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)

        val searchItem = menu.findItem(R.id.action_search)
        val searchView = searchItem.actionView as SearchView

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    if (currentMarketFilter != null) {
                        val filteredCommodities = databaseHelper.getCommoditiesByMarket(currentMarketFilter!!)
                        adapter.updateData(filteredCommodities)
                    } else {
                        adapter.updateData(allCommodities)
                    }
                } else {
                    val filteredCommodities = databaseHelper.searchCommodities(newText)
                    adapter.updateData(filteredCommodities)
                }
                return true
            }
        })

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_login -> {
                if (sessionManager.isLoggedIn()) {
                    if (sessionManager.isAdmin()) {
                        startActivity(Intent(this, AdminActivity::class.java))
                    } else {
                        Toast.makeText(this, "Already logged in as user", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    startActivity(Intent(this, LoginActivity::class.java))
                }
                true
            }
            R.id.action_logout -> {
                sessionManager.logoutUser()
                Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onResume() {
        super.onResume()
        loadCommodities()
    }
}