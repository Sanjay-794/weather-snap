package com.example.weathersnap.presentation.saved_reports

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.weathersnap.presentation.weather.MetricCard
import com.example.weathersnap.ui.theme.CardDark
import com.example.weathersnap.ui.theme.DarkGreen
import com.example.weathersnap.ui.theme.MetricBrown
import com.example.weathersnap.ui.theme.MetricGreen
import com.example.weathersnap.ui.theme.OliveGreen
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@Composable
fun SavedReportsScreen(

    onBackClick: () -> Unit ,

    viewModel: SavedReportsViewModel =
        hiltViewModel()

) {

    val reports by
    viewModel.reports.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        DarkGreen,
                        Color.Black
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
//                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(
                    horizontal = 8.dp,
                    vertical = 6.dp
                )
        ) {

            // TOP HEADER

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFC7D6B4)
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),

                    horizontalArrangement =
                    Arrangement.SpaceBetween,

                    verticalAlignment =
                    Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            text = "Saved Reports",

                            style =
                            MaterialTheme.typography
                                .headlineSmall,

                            fontWeight =
                            FontWeight.Bold,

                            color = Color(0xFF1F2C12)
                        )

                        Text(
                            text =
                            "${reports.size} report stored locally",

                            color = Color.DarkGray
                        )
                    }

                    Button(
                        onClick = {
                            onBackClick()
                        },

                        colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                            OliveGreen
                        ),

                        shape =
                        RoundedCornerShape(50.dp)
                    ) {

                        Text(
                            "Back",
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (reports.isEmpty()) {

                Column(
                    modifier = Modifier.fillMaxSize(),

                    verticalArrangement =
                    Arrangement.Center,

                    horizontalAlignment =
                    Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "No Saved Reports",
                        color = Color.White
                    )
                }

            } else {

                LazyColumn {

                    items(reports) { report ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),

                            shape =
                            RoundedCornerShape(18.dp),

                            colors =
                            CardDefaults.cardColors(
                                containerColor =
                                CardDark
                            )
                        ) {

                            Column(
                                modifier = Modifier
                                    .padding(14.dp)
                            ) {

                                // IMAGE

                                AsyncImage(
                                    model =
                                    File(report.imagePath),

                                    contentDescription =
                                    null,

                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp)
                                        .clip(
                                            RoundedCornerShape(
                                                14.dp
                                            )
                                        ),

                                    contentScale =
                                    ContentScale.Crop
                                )

                                Spacer(
                                    modifier =
                                    Modifier.height(14.dp)
                                )

                                // CITY + TEMP

                                Row(
                                    modifier =
                                    Modifier.fillMaxWidth(),

                                    horizontalArrangement =
                                    Arrangement.SpaceBetween
                                ) {

                                    Column {

                                        Text(
                                            text =
                                            report.cityName,

                                            color =
                                            Color.White,

                                            style =
                                            MaterialTheme
                                                .typography
                                                .headlineSmall,

                                            fontWeight =
                                            FontWeight.Bold
                                        )

                                        Text(
                                            text =
                                            report.condition,

                                            color =
                                            Color.LightGray
                                        )

                                        Spacer(
                                            modifier =
                                            Modifier.height(
                                                4.dp
                                            )
                                        )

                                        Text(
                                            text =
                                            formatTimestamp(
                                                report.timestamp
                                            ),

                                            color =
                                            Color.Gray,

                                            style =
                                            MaterialTheme
                                                .typography
                                                .bodySmall
                                        )
                                    }

                                    Card(
                                        shape =
                                        RoundedCornerShape(
                                            12.dp
                                        ),

                                        colors =
                                        CardDefaults.cardColors(
                                            containerColor =
                                            OliveGreen
                                        )
                                    ) {

                                        Text(
                                            text =
                                            "${report.temperature}°C",

                                            modifier =
                                            Modifier.padding(
                                                horizontal =
                                                14.dp,
                                                vertical =
                                                10.dp
                                            ),

                                            color =
                                            Color.White,

                                            fontWeight =
                                            FontWeight.Bold
                                        )
                                    }
                                }

                                Spacer(
                                    modifier =
                                    Modifier.height(14.dp)
                                )

                                // SIZE CARDS

                                Row(
                                    modifier =
                                    Modifier.fillMaxWidth(),

                                    horizontalArrangement =
                                    Arrangement.spacedBy(
                                        8.dp
                                    )
                                ) {

                                    MetricCard(
                                        title = "Original",

                                        value =
                                        "${
                                            report.originalImageSize / 1024
                                        } KB",

                                        color =
                                        MetricBrown,

                                        modifier =
                                        Modifier.weight(
                                            1f
                                        )
                                    )

                                    MetricCard(
                                        title = "Compressed",

                                        value =
                                        "${
                                            report.compressedImageSize / 1024
                                        } KB",

                                        color =
                                        MetricGreen,

                                        modifier =
                                        Modifier.weight(
                                            1f
                                        )
                                    )
                                }

                                Spacer(
                                    modifier =
                                    Modifier.height(14.dp)
                                )

                                // NOTES CHIP

                                Card(
                                    shape =
                                    RoundedCornerShape(
                                        10.dp
                                    ),

                                    colors =
                                    CardDefaults.cardColors(
                                        containerColor =
                                        Color(
                                            0xFF565648
                                        )
                                    )
                                ) {

                                    Text(
                                        text =
                                        report.notes,

                                        modifier =
                                        Modifier.padding(
                                            horizontal =
                                            12.dp,
                                            vertical =
                                            8.dp
                                        ),

                                        color =
                                        Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatTimestamp(
    timestamp: Long
): String {

    val formatter =
        SimpleDateFormat(
            "dd MMM yyyy, hh:mm a",
            Locale.getDefault()
        )

    return formatter.format(
        Date(timestamp)
    )
}

//@Composable
//fun SavedReportsScreen(
//
//    viewModel: SavedReportsViewModel =
//        hiltViewModel()
//
//) {
//
//    val reports by
//    viewModel.reports.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.White)
//            .padding(16.dp)
//    ) {
//
//        Text(
//            text = "Saved Reports",
//            style =
//            MaterialTheme.typography
//                .headlineMedium,
//            fontWeight = FontWeight.Bold
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        if (reports.isEmpty()) {
//
//            Column(
//                modifier = Modifier.fillMaxSize(),
//                verticalArrangement =
//                Arrangement.Center
//            ) {
//
//                Text(
//                    text = "No Reports Saved"
//                )
//            }
//
//        } else {
//
//            LazyColumn {
//
//                items(reports) { report ->
//
//                    Card(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(bottom = 16.dp),
//
//                        shape =
//                        RoundedCornerShape(20.dp),
//
//                        elevation =
//                        CardDefaults.cardElevation(
//                            defaultElevation = 6.dp
//                        )
//                    ) {
//
//                        Column(
//                            modifier = Modifier
//                                .padding(16.dp)
//                        ) {
//
//                            AsyncImage(
//                                model =
//                                report.imagePath,
//
//                                contentDescription =
//                                null,
//
//                                modifier = Modifier
//                                    .fillMaxWidth()
//                                    .height(220.dp),
//
//                                contentScale =
//                                ContentScale.Crop
//                            )
//
//                            Spacer(
//                                modifier =
//                                Modifier.height(16.dp)
//                            )
//
//                            Text(
//                                text =
//                                report.cityName,
//
//                                style =
//                                MaterialTheme
//                                    .typography
//                                    .headlineSmall,
//
//                                fontWeight =
//                                FontWeight.Bold
//                            )
//
//                            Spacer(
//                                modifier =
//                                Modifier.height(8.dp)
//                            )
//
//                            Text(
//                                text =
//                                "Temperature: ${
//                                    report.temperature
//                                }°C"
//                            )
//
//                            Text(
//                                text =
//                                "Condition: ${
//                                    report.condition
//                                }"
//                            )
//
//                            Text(
//                                text =
//                                "Humidity: ${
//                                    report.humidity
//                                }%"
//                            )
//
//                            Text(
//                                text =
//                                "Wind Speed: ${
//                                    report.windSpeed
//                                } km/h"
//                            )
//
//                            Text(
//                                text =
//                                "Pressure: ${
//                                    report.pressure
//                                } hPa"
//                            )
//
//                            Spacer(
//                                modifier =
//                                Modifier.height(12.dp)
//                            )
//
//                            Text(
//                                text =
//                                "Notes: ${
//                                    report.notes
//                                }"
//                            )
//
//                            Spacer(
//                                modifier =
//                                Modifier.height(12.dp)
//                            )
//
//                            Text(
//                                text =
//                                "Original Size: ${
//                                    report.originalImageSize / 1024
//                                } KB"
//                            )
//
//                            Text(
//                                text =
//                                "Compressed Size: ${
//                                    report.compressedImageSize / 1024
//                                } KB"
//                            )
//
//                            Spacer(
//                                modifier =
//                                Modifier.height(12.dp)
//                            )
//
//                            Text(
//                                text =
//                                formatTimestamp(
//                                    report.timestamp
//                                )
//                            )
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//private fun formatTimestamp(
//    timestamp: Long
//): String {
//
//    val formatter =
//        SimpleDateFormat(
//            "dd MMM yyyy, hh:mm a",
//            Locale.getDefault()
//        )
//
//    return formatter.format(
//        Date(timestamp)
//    )
//}