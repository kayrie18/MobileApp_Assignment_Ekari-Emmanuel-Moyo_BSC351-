# Malawi Market Prices App

A comprehensive Android application for tracking and managing commodity prices across various markets in Malawi. Built with Kotlin and SQLite for offline functionality.

## Features

- **Offline SQLite Database**: Works completely offline with local data storage
- **Admin Authentication**: Secure admin login for price management
- **Commodity Price Tracking**: View prices for common Malawi commodities
- **Market-based Organization**: Prices organized by market locations
- **Search & Filter**: Search commodities and filter by market
- **Admin Privileges**: Only admins can update commodity prices
- **Real-time Updates**: Date tracking for price updates

## Commodities Tracked

- Maize
- Rice
- Beans
- Sugar
- Cooking Oil
- Tomatoes
- Salt
- Meat

## Screenshots

*(Placeholder for app screenshots)*

- Home Screen with commodity list
- Admin login screen
- Price update interface
- Search functionality
- Market filter

## Installation

### Prerequisites

- Android Studio Hedgehog or later
- Android SDK 21+
- Kotlin plugin

### Setup Steps

1. **Create New Project**
    - File → New → New Project
    - Choose "Empty Activity"
    - Name: "MarketPrices"
    - Package name: `com.example.marketprices`
    - Language: Kotlin
    - Minimum SDK: API 21

2. **Create Package Structure**
    - Right-click on `java/com/example/marketprices/`
    - New → Package
    - Create: `data`, `adapters`, `activities`, `utils`

3. **Create Kotlin Classes**
    - Right-click on each package
    - New → Kotlin Class/File
    - Paste the corresponding code

4. **Create Layout Files**
    - Right-click on `res/layout/`
    - New → Layout Resource File
    - Paste the XML content

5. **Create Menu Directory**
    - Right-click on `res/`
    - New → Android Resource Directory
    - Type: "menu"
    - Then create menu XML files inside

6. **Update build.gradle**
    - Replace the app-level build.gradle with provided content
    - Sync project

## Database Schema

The app uses SQLite with the following structure:

```sql
CREATE TABLE commodities (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    price REAL NOT NULL,
    date_updated TEXT NOT NULL,
    market_location TEXT NOT NULL
)