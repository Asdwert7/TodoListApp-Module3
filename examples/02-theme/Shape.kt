package com.example.myapplication.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val CustomShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(
        topStart = 12.dp,
        topEnd = 28.dp,
        bottomStart = 28.dp,
        bottomEnd = 12.dp
    ),
    large = RoundedCornerShape(24.dp)
)
