package com.example.seba.features.dollar.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "dollars")
data class DollarEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0,


//    @ColumnInfo(name = "oficialCompra")
//    var oficialCompra: String? = null,
//
//    @ColumnInfo(name = "oficialVenta")
//    var oficialVenta: String? = null,
//
//    @ColumnInfo(name = "paraleloCompra")
//    var paraleloCompra: String? = null,
//
//    @ColumnInfo(name = "paraleloVenta")
//    var paraleloVenta: String? = null,


    @ColumnInfo(name = "timestamp")
    val timestamp: Long = 0,

)