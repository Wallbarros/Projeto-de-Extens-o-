package com.wallace.distribuidora

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.wallace.distribuidora.databinding.ItemOrderBinding
import com.wallace.distribuidora.models.Order
import java.text.SimpleDateFormat
import java.util.*

class OrdersAdapter(
    private val items: List<Order>,
    private val onAction: (Order, String) -> Unit
) : RecyclerView.Adapter<OrdersAdapter.VH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class VH(private val b: ItemOrderBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(order: Order) {
            b.tvClient.text = "${order.clientName} - ${order.product} x${order.quantity}"
            b.tvAddress.text = order.address
            b.tvStatus.text = order.status
            val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            b.tvTimestamp.text = sdf.format(Date(order.timestamp))
            b.btnDeliver.setOnClickListener {
                if (order.status != "entregue") onAction(order, "mark_delivered")
            }
        }
    }
}
