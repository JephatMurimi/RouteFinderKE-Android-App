package com.example.routefinderke

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RouteAdapter(private val fullList: List<Route>) :
    RecyclerView.Adapter<RouteAdapter.RouteViewHolder>() {

    // Filtered list that will be displayed
    private var filteredList: MutableList<Route> = fullList.toMutableList()

    class RouteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRouteNumber: TextView = itemView.findViewById(R.id.tvRouteNumber)
        val tvStartDestination: TextView = itemView.findViewById(R.id.tvStartDestination)
        val tvFareRange: TextView = itemView.findViewById(R.id.tvFareRange)
        val tvMajorStop: TextView = itemView.findViewById(R.id.tvMajorStop)
        val ivBusRoute: ImageView = itemView.findViewById(R.id.ivBusRoute)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RouteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_route, parent, false)
        return RouteViewHolder(view)
    }

    override fun onBindViewHolder(holder: RouteViewHolder, position: Int) {
        val currentRoute = filteredList[position]

        holder.tvRouteNumber.text = currentRoute.routeNumber
        holder.tvStartDestination.text = "${currentRoute.startPoint} → ${currentRoute.destination}"
        holder.tvFareRange.text = currentRoute.fareRange

        if (currentRoute.stops.isNotEmpty()) {
            holder.tvMajorStop.text = "via ${currentRoute.stops.take(2).joinToString(", ")}"
        } else {
            holder.tvMajorStop.text = "via No stops listed"
        }

        holder.itemView.setOnClickListener {
            Log.d("RouteFinderKE", "Route clicked: ${currentRoute.routeNumber}")
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("route_data", currentRoute)
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = filteredList.size

    // Filter method called from MainActivity
    fun filter(text: String) {
        filteredList.clear()
        if (text.isEmpty()) {
            filteredList.addAll(fullList)
        } else {
            val lowerCaseQuery = text.lowercase()
            fullList.forEach { route ->
                if (route.routeNumber.lowercase().contains(lowerCaseQuery) ||
                    route.startPoint.lowercase().contains(lowerCaseQuery) ||
                    route.destination.lowercase().contains(lowerCaseQuery) ||
                    route.stops.any { it.lowercase().contains(lowerCaseQuery) }
                ) {
                    filteredList.add(route)
                }
            }
        }
        notifyDataSetChanged()
    }
}