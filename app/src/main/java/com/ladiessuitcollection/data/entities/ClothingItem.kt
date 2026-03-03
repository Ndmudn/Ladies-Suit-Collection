package com.ladiessuitcollection.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "clothing_items")
data class ClothingItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val itemName: String,
    val category: String,
    val purchasePrice: Double,
    val markupPercentage: Double,
    val bargainingPrice: Double? = null,
    val sellingPrice: Double,
    val profitMargin: Double,
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val userId: String
)