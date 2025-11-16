package com.wallace.distribuidora.models

data class Order(
    var id: String = "",
    var clientName: String = "",
    var address: String = "",
    var product: String = "",
    var quantity: Int = 1,
    var status: String = "pendente",
    var timestamp: Long = System.currentTimeMillis()
)
