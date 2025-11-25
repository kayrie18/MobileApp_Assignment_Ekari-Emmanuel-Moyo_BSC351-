package com.example.marketpricetracker.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "MarketPrices.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_COMMODITIES = "commodities"
        private const val COLUMN_ID = "id"
        private const val COLUMN_NAME = "name"
        private const val COLUMN_PRICE = "price"
        private const val COLUMN_DATE_UPDATED = "date_updated"
        private const val COLUMN_MARKET_LOCATION = "market_location"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_COMMODITIES (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NAME TEXT NOT NULL,
                $COLUMN_PRICE REAL NOT NULL,
                $COLUMN_DATE_UPDATED TEXT NOT NULL,
                $COLUMN_MARKET_LOCATION TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
        db.beginTransaction()
        try {
            insertDefaultData(db)
            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_COMMODITIES")
        onCreate(db)
    }

    private fun insertDefaultData(db: SQLiteDatabase) {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val currentDate = dateFormat.format(Date())

        Commodity.defaultCommodities.forEach { commodity ->
            val values = ContentValues().apply {
                put(COLUMN_NAME, commodity.name)
                put(COLUMN_PRICE, commodity.price)
                put(COLUMN_DATE_UPDATED, currentDate)
                put(COLUMN_MARKET_LOCATION, commodity.marketLocation)
            }
            db.insert(TABLE_COMMODITIES, null, values)
        }
    }

    fun getAllCommodities(): List<Commodity> {
        val commodities = mutableListOf<Commodity>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_COMMODITIES,
            null, null, null, null, null,
            "$COLUMN_NAME ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                val commodity = Commodity(
                    id = it.getInt(it.getColumnIndexOrThrow(COLUMN_ID)),
                    name = it.getString(it.getColumnIndexOrThrow(COLUMN_NAME)),
                    price = it.getDouble(it.getColumnIndexOrThrow(COLUMN_PRICE)),
                    dateUpdated = it.getString(it.getColumnIndexOrThrow(COLUMN_DATE_UPDATED)),
                    marketLocation = it.getString(it.getColumnIndexOrThrow(COLUMN_MARKET_LOCATION))
                )
                commodities.add(commodity)
            }
        }
        return commodities
    }

    fun updateCommodityPrice(id: Int, newPrice: Double, marketLocation: String): Boolean {
        val db = writableDatabase
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val currentDate = dateFormat.format(Date())

        val values = ContentValues().apply {
            put(COLUMN_PRICE, newPrice)
            put(COLUMN_DATE_UPDATED, currentDate)
            put(COLUMN_MARKET_LOCATION, marketLocation)
        }

        val rowsAffected = db.update(
            TABLE_COMMODITIES,
            values,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )
        return rowsAffected > 0
    }

    fun searchCommodities(query: String): List<Commodity> {
        val commodities = mutableListOf<Commodity>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_COMMODITIES,
            null,
            "$COLUMN_NAME LIKE ? OR $COLUMN_MARKET_LOCATION LIKE ?",
            arrayOf("%$query%", "%$query%"),
            null, null,
            "$COLUMN_NAME ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                val commodity = Commodity(
                    id = it.getInt(it.getColumnIndexOrThrow(COLUMN_ID)),
                    name = it.getString(it.getColumnIndexOrThrow(COLUMN_NAME)),
                    price = it.getDouble(it.getColumnIndexOrThrow(COLUMN_PRICE)),
                    dateUpdated = it.getString(it.getColumnIndexOrThrow(COLUMN_DATE_UPDATED)),
                    marketLocation = it.getString(it.getColumnIndexOrThrow(COLUMN_MARKET_LOCATION))
                )
                commodities.add(commodity)
            }
        }
        return commodities
    }

    fun getCommoditiesByMarket(market: String): List<Commodity> {
        val commodities = mutableListOf<Commodity>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_COMMODITIES,
            null,
            "$COLUMN_MARKET_LOCATION = ?",
            arrayOf(market),
            null, null,
            "$COLUMN_NAME ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                val commodity = Commodity(
                    id = it.getInt(it.getColumnIndexOrThrow(COLUMN_ID)),
                    name = it.getString(it.getColumnIndexOrThrow(COLUMN_NAME)),
                    price = it.getDouble(it.getColumnIndexOrThrow(COLUMN_PRICE)),
                    dateUpdated = it.getString(it.getColumnIndexOrThrow(COLUMN_DATE_UPDATED)),
                    marketLocation = it.getString(it.getColumnIndexOrThrow(COLUMN_MARKET_LOCATION))
                )
                commodities.add(commodity)
            }
        }
        return commodities
    }
}