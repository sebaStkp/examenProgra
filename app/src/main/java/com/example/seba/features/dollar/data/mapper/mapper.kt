package com.example.seba.features.dollar.data.mapper

import com.example.seba.features.dollar.data.database.entity.DollarEntity
import com.example.seba.features.dollar.domain.model.DollarModel

fun DollarEntity.toModel() : DollarModel {
    return DollarModel(
//        oficialCompra = oficialCompra,
//        oficialVenta = oficialVenta,
//        paraleloCompra = paraleloCompra,
//        paraleloVenta = paraleloVenta,
        timestamp = timestamp
    )
}

fun DollarModel.toEntity() : DollarEntity {
    return DollarEntity(
//        oficialCompra = oficialCompra,
//        oficialVenta = oficialVenta,
//        paraleloCompra = paraleloCompra,
//        paraleloVenta = paraleloVenta,
        timestamp = timestamp,
        )
}