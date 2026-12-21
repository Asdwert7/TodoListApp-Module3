package com.example.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class CourseTopic(val title: String, val details: String)

private val sampleTopics = listOf(
    CourseTopic("LazyColumn", "Эффективное отображение длинных прокручиваемых списков в Jetpack Compose."),
    CourseTopic("Material Theme 3", "Настройка цветовых схем, шрифтов Google Fonts и форм компонентов."),
    CourseTopic("ViewModel & Flow", "Хранение состояния экрана и подписка UI на обновления через StateFlow."),
    CourseTopic("Navigation Compose", "Декларативный граф переходов между экранами приложения."),
    CourseTopic("Clean Architecture", "Разделение ответственности между слоями Data, Domain и Presentation.")
)

@Composable
fun AdaptiveCatalogScreen(
    windowWidthSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    var selectedIndex by remember { mutableIntStateOf(0) }

    when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            // 1 колонка — для смартфонов
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Режим Compact (1 колонка)",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                TopicListPane(
                    topics = sampleTopics,
                    selectedIndex = selectedIndex,
                    showInlineDetails = true,
                    onSelect = { selectedIndex = it }
                )
            }
        }

        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            // 2 колонки — для складных устройств и планшетов
            Row(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    Text(
                        text = "Список тем (${windowWidthSizeClass})",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    TopicListPane(
                        topics = sampleTopics,
                        selectedIndex = selectedIndex,
                        showInlineDetails = false,
                        onSelect = { selectedIndex = it }
                    )
                }
                TopicDetailsPane(
                    topic = sampleTopics[selectedIndex],
                    modifier = Modifier.weight(1.4f).fillMaxHeight()
                )
            }
        }
    }
}

@Composable
private fun TopicListPane(
    topics: List<CourseTopic>,
    selectedIndex: Int,
    showInlineDetails: Boolean,
    onSelect: (Int) -> Unit
) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        itemsIndexed(topics) { index, topic ->
            val isSelected = index == selectedIndex
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelect(index) },
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    }
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = topic.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    if (showInlineDetails && isSelected) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = topic.details,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicDetailsPane(topic: CourseTopic, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Подробности раздела",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = topic.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = topic.details,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview(name = "Compact Phone", widthDp = 380, heightDp = 760, showBackground = true)
@Composable
fun AdaptiveCompactPreview() {
    AdaptiveCatalogScreen(WindowWidthSizeClass.Compact)
}

@Preview(name = "Expanded Tablet", widthDp = 900, heightDp = 600, showBackground = true)
@Composable
fun AdaptiveExpandedPreview() {
    AdaptiveCatalogScreen(WindowWidthSizeClass.Expanded)
}
