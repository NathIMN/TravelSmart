package com.example.travelsmart

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Destination(
    val id: Int,
    val name: String,
    val shortDescription: String,
    val fullDescription: String,
    val imageResource: Int,
    val safetyLevel: String,
    val bestTimeToVisit: String,
    val averageCost: String,
    val topAttractions: List<String>
) : Parcelable