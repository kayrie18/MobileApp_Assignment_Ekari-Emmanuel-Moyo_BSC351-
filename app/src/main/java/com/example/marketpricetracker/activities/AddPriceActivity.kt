package com.example.marketpricetracker.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import com.example.marketpricetracker.R
import com.example.marketpricetracker.data.Commodity
import com.example.marketpricetracker.data.DatabaseHelper
import com.example.marketpricetracker.utils.SessionManager
import java.util.*

class AddPriceActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var sessionManager: SessionManager
    private lateinit var spinnerCommodity: Spinner
    private lateinit var etPrice: EditText
    private lateinit var spinnerMarket: Spinner
    private lateinit var btnUpdatePrice: Button
    private lateinit var commodities: List<Commodity>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_price)

        sessionManager = SessionManager(this)
        if (!checkAdminAccess()) {
            return
        }

        databaseHelper = DatabaseHelper(this)
        initializeViews()
        loadCommodities()
        setupCommoditySpinner()
        setupMarketSpinner()
        setupClickListeners()
    }

    private fun checkAdminAccess(): Boolean {
        if (!sessionManager.isLoggedIn() || !sessionManager.isAdmin()) {
            Toast.makeText(this, "Admin access required", Toast.LENGTH_SHORT).show()
            finish()
            return false
        }
        return true
    }

    private fun initializeViews() {
        spinnerCommodity = findViewById(R.id.spinnerCommodity)
        etPrice = findViewById(R.id.etPrice)
        spinnerMarket = findViewById(R.id.spinnerMarket)
        btnUpdatePrice = findViewById(R.id.btnUpdatePrice)
    }

    private fun loadCommodities() {
        commodities = databaseHelper.getAllCommodities()
    }

    private fun setupCommoditySpinner() {
        val commodityNames = commodities.map { it.name }

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, commodityNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCommodity.adapter = adapter
    }

    private fun setupMarketSpinner() {
        val markets = arrayOf("Lilongwe Market", "Blantyre Market", "Mzuzu Market", "Zomba Market")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, markets)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerMarket.adapter = adapter
    }

    private fun setupClickListeners() {
        btnUpdatePrice.setOnClickListener {
            updateCommodityPrice()
        }
    }

    private fun updateCommodityPrice() {
        val selectedCommodityName = spinnerCommodity.selectedItem.toString()
        val priceText = etPrice.text.toString()
        val selectedMarket = spinnerMarket.selectedItem.toString()

        if (priceText.isEmpty()) {
            Toast.makeText(this, "Please enter a price", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceText.toDoubleOrNull()
        if (price == null || price <= 0) {
            Toast.makeText(this, "Please enter a valid price", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedCommodity = commodities.find { it.name == selectedCommodityName }

        if (selectedCommodity != null) {
            val success = databaseHelper.updateCommodityPrice(
                selectedCommodity.id,
                price,
                selectedMarket
            )

            if (success) {
                Toast.makeText(this, "Price updated successfully", Toast.LENGTH_SHORT).show()
                etPrice.text.clear()
            } else {
                Toast.makeText(this, "Failed to update price", Toast.LENGTH_SHORT).show()
            }
        }
    }
}