package com.example.bookshelf.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    extraSmall = RoundedCornerShape(0.dp), // Badges y etiquetas cuadradas
    small = RoundedCornerShape(4.dp),      // Botones e inputs con borde mínimo
    medium = RoundedCornerShape(0.dp),     // Tarjetas (Cards) totalmente cuadradas
    large = RoundedCornerShape(0.dp),      // Modales y menús cuadrados
    extraLarge = RoundedCornerShape(0.dp)
)