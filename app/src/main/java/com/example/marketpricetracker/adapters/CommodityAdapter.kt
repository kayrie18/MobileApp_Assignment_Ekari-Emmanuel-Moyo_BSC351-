package com.example.marketpricetracker.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.marketpricetracker.R
import com.example.marketpricetracker.data.Commodity

class CommodityAdapter(private var commodities: List<Commodity>) :
    RecyclerView.Adapter<CommodityAdapter.CommodityViewHolder>() {

    class CommodityViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.tvCommodityName)
        private val priceTextView: TextView = itemView.findViewById(R.id.tvCommodityPrice)
        private val dateTextView: TextView = itemView.findViewById(R.id.tvDateUpdated)
        private val marketTextView: TextView = itemView.findViewById(R.id.tvMarketLocation)

        fun bind(commodity: Commodity) {
            nameTextView.text = commodity.name
            priceTextView.text = "MWK ${String.format("%,.2f", commodity.price)}"
            dateTextView.text = "Updated: ${commodity.dateUpdated}"
            marketTextView.text = "Market: ${commodity.marketLocation}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommodityViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_commodity, parent, false)
        return CommodityViewHolder(view)
    }

    override fun onBindViewHolder(holder: CommodityViewHolder, position: Int) {
        holder.bind(commodities[position])
    }

    override fun getItemCount(): Int = commodities.size

    fun updateData(newCommodities: List<Commodity>) {
        commodities = newCommodities
        notifyDataSetChanged()
    }
}