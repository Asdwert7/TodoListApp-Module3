package com.example.myapplication

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class CardItem(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

// Можно заменить R.drawable.ic_launcher_foreground на свои картинки в res/drawable
val sampleCardItems = listOf(
    CardItem(1, "Kotlin", "Современный статически типизированный язык для Android.", R.drawable.ic_launcher_foreground),
    CardItem(2, "Jetpack Compose", "Декларативный UI-инструментарий от Google.", R.drawable.ic_launcher_foreground),
    CardItem(3, "LazyColumn", "Эффективная отрисовка только видимых элементов списка.", R.drawable.ic_launcher_foreground),
    CardItem(4, "Material Design 3", "Адаптивные цвета, типографика и формы компонентов.", R.drawable.ic_launcher_foreground),
    CardItem(5, "ViewModel", "Сохранение состояния интерфейса при повороте экрана.", R.drawable.ic_launcher_foreground),
    CardItem(6, "Navigation Compose", "Декларативные переходы между экранами приложения.", R.drawable.ic_launcher_foreground),
    CardItem(7, "StateFlow", "Реактивный поток состояния с поддержкой корутин.", R.drawable.ic_launcher_foreground),
    CardItem(8, "Clean Architecture", "Разделение проекта на слои Data, Domain и Presentation.", R.drawable.ic_launcher_foreground)
)

@Composable
fun ScrollableCardListScreen(
    itemsList: List<CardItem> = sampleCardItems,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(items = itemsList, key = { it.id }) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = item.imageRes),
                        contentDescription = item.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                    )
                    Column(
                        modifier = Modifier
                            .padding(start = 14.dp)
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ScrollableCardListPreview() {
    ScrollableCardListScreen()
}
