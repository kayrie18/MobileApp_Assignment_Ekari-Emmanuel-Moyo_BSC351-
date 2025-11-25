package com.example.marketpricetracker.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.marketpricetracker.adapters.CommodityAdapter
import com.example.marketpricetracker.data.DatabaseHelper
import com.example.marketpricetracker.R
import com.example.marketpricetracker.utils.SessionManager
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AdminActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CommodityAdapter
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var sessionManager: SessionManager
    private lateinit var fabAddPrice: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        sessionManager = SessionManager(this)
        if (!checkAdminAccess()) {
            return
        }

        initializeComponents()
        setupRecyclerView()
        loadCommodities()
        setupClickListeners()
    }

    private fun checkAdminAccess(): Boolean {
        if (!sessionManager.isLoggedIn() || !sessionManager.isAdmin()) {
            Toast.makeText(this, "Admin access required", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return false
        }
        return true
    }

    private fun initializeComponents() {
        databaseHelper = DatabaseHelper(this)
        recyclerView = findViewById(R.id.recyclerViewCommodities)
        fabAddPrice = findViewById(R.id.fabAddPrice)
    }

    private fun setupRecyclerView() {
        adapter = CommodityAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun loadCommodities() {
        val commodities = databaseHelper.getAllCommodities()
        adapter.updateData(commodities)
    }

    private fun setupClickListeners() {
        fabAddPrice.setOnClickListener {
            val intent = Intent(this, AddPriceActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.admin_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                sessionManager.logoutUser()
                Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
                finish()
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