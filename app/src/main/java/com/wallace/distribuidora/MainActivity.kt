package com.wallace.distribuidora

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.wallace.distribuidora.databinding.ActivityMainBinding
import com.wallace.distribuidora.models.Order
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DatabaseReference
    private val orders = mutableListOf<Order>()
    private lateinit var adapter: OrdersAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = FirebaseDatabase.getInstance().reference

        adapter = OrdersAdapter(orders) { order, action ->
            when(action) {
                "mark_delivered" -> markAsDelivered(order)
            }
        }

        binding.recyclerOrders.layoutManager = LinearLayoutManager(this)
        binding.recyclerOrders.adapter = adapter

        binding.fabNewOrder.setOnClickListener {
            startActivity(Intent(this, NewOrderActivity::class.java))
        }

        listenOrders()
        binding.btnRefreshStock.setOnClickListener { loadStock() }
        loadStock()
    }

    private fun listenOrders() {
        db.child("orders").orderByChild("timestamp")
            .addValueEventListener(object: ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    orders.clear()
                    for (snap in snapshot.children) {
                        val order = snap.getValue(Order::class.java)
                        order?.let { orders.add(0, it) }
                    }
                    adapter.notifyDataSetChanged()
                }
                override fun onCancelled(error: DatabaseError) {}
            })
    }

    private fun markAsDelivered(order: Order) {
        val orderRef = db.child("orders").child(order.id)
        orderRef.child("status").setValue("entregue").addOnSuccessListener {
            decrementStock(order.product, order.quantity)
        }
    }

    private fun decrementStock(productKey: String, qty: Int) {
        val stockRef = db.child("stock").child(productKey)
        stockRef.runTransaction(object: Transaction.Handler {
            override fun doTransaction(currentData: MutableData): Transaction.Result {
                val current = currentData.getValue(Int::class.java) ?: 0
                currentData.value = (current - qty).coerceAtLeast(0)
                return Transaction.success(currentData)
            }
            override fun onComplete(err: DatabaseError?, committed: Boolean, snapshot: DataSnapshot?) {}
        })
    }

    private fun loadStock() {
        db.child("stock").get().addOnSuccessListener { snap ->
            val sb = StringBuilder()
            for (child in snap.children) {
                sb.append("${child.key}: ${child.getValue(Int::class.java) ?: 0}\n")
            }
            binding.tvStock.text = sb.toString()
        }
    }
}
