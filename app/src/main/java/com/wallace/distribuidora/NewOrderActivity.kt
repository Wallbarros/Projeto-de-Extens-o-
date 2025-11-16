package com.wallace.distribuidora

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wallace.distribuidora.databinding.ActivityNewOrderBinding
import com.wallace.distribuidora.models.Order
import com.google.firebase.database.FirebaseDatabase
import java.util.*

class NewOrderActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewOrderBinding
    private val db = FirebaseDatabase.getInstance().reference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val products = listOf("Gas_5Kg", "Gas_45Kg", "Agua_10L")
        binding.autoProduct.setAdapter(ArrayAdapter(this, android.R.layout.simple_list_item_1, products))

        binding.btnSave.setOnClickListener { saveOrder() }
    }

    private fun saveOrder() {
        val client = binding.etClientName.text.toString().trim()
        val address = binding.etAddress.text.toString().trim()
        val product = binding.autoProduct.text.toString().trim()
        val qty = binding.etQuantity.text.toString().toIntOrNull() ?: 1

        if (client.isEmpty() || address.isEmpty() || product.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        val id = db.child("orders").push().key ?: UUID.randomUUID().toString()
        val order = Order(id, client, address, product, qty)
        db.child("orders").child(id).setValue(order).addOnSuccessListener {
            Toast.makeText(this, "Pedido salvo!", Toast.LENGTH_SHORT).show()
            finish()
        }.addOnFailureListener {
            Toast.makeText(this, "Erro ao salvar: \${it.message}", Toast.LENGTH_LONG).show()
        }
    }
}
