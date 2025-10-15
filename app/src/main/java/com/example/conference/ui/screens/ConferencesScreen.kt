package com.example.conference.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.conference.ui.components.ConferenceCard
import com.example.conference.ui.viewmodel.ConferenceViewModel
import org.koin.androidx.compose.get

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConferencesScreen(
    onConferenceClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ConferenceViewModel = get()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadConferences()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = "Конференции",
                        color = Color.Black,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back navigation */ }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Назад",
                            tint = Color.Black
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Handle headphones action */ }) {
                        Icon(
                            Icons.Default.Headphones,
                            contentDescription = "Поддержка",
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE3F2FD) // Light blue background
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = modifier.fillMaxSize().padding(paddingValues)) {
            if (uiState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (uiState.error != null) {
                Text(
                    text = "Ошибка: ${uiState.error}",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.Center).padding(16.dp)
                )
            } else if (uiState.conferences.isEmpty()) {
                Text(
                    text = "Конференции не найдены.",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.Center).padding(16.dp)
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Group conferences by month
                    val groupedConferences = uiState.conferences.groupBy { conference ->
                        // Simple month grouping based on date
                        conference.date.substring(0, 7) // YYYY-MM format
                    }
                    
                    groupedConferences.forEach { (month, conferences) ->
                        // Month header
                        item {
                            Text(
                                text = getMonthName(month),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                        
                        // Conference cards for this month
                        items(conferences) { conference ->
                            ConferenceCard(conference = conference, onConferenceClick = onConferenceClick)
                        }
                    }
                }
            }
        }
    }
}

private fun getMonthName(monthKey: String): String {
    return when (monthKey.substring(5, 7)) {
        "01" -> "Январь, ${monthKey.substring(0, 4)}"
        "02" -> "Февраль, ${monthKey.substring(0, 4)}"
        "03" -> "Март, ${monthKey.substring(0, 4)}"
        "04" -> "Апрель, ${monthKey.substring(0, 4)}"
        "05" -> "Май, ${monthKey.substring(0, 4)}"
        "06" -> "Июнь, ${monthKey.substring(0, 4)}"
        "07" -> "Июль, ${monthKey.substring(0, 4)}"
        "08" -> "Август, ${monthKey.substring(0, 4)}"
        "09" -> "Сентябрь, ${monthKey.substring(0, 4)}"
        "10" -> "Октябрь, ${monthKey.substring(0, 4)}"
        "11" -> "Ноябрь, ${monthKey.substring(0, 4)}"
        "12" -> "Декабрь, ${monthKey.substring(0, 4)}"
        else -> monthKey
    }
}
