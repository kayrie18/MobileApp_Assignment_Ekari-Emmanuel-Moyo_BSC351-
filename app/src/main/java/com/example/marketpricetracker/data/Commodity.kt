package com.example.marketpricetracker.data

data class Commodity(
    val id: Int = 0,
    val name: String,
    val price: Double,
    val dateUpdated: String,
    val marketLocation: String
) {
    companion object {
        val defaultCommodities = listOf(
            Commodity(1, "Maize", 15000.0, "2024-01-15", "Lilongwe Market"),
            Commodity(2, "Rice", 25000.0, "2024-01-15", "Lilongwe Market"),
            Commodity(3, "Beans", 12000.0, "2024-01-15", "Blantyre Market"),
            Commodity(4, "Sugar", 18000.0, "2024-01-14", "Blantyre Market"),
            Commodity(5, "Cooking Oil", 35000.0, "2024-01-14", "Mzuzu Market"),
            Commodity(6, "Tomatoes", 8000.0, "2024-01-15", "Mzuzu Market"),
            Commodity(7, "Salt", 3000.0, "2024-01-14", "Lilongwe Market"),
            Commodity(8, "Meat", 12000.0, "2024-01-15", "Blantyre Market")
        )
    }
}