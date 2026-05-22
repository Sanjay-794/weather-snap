package com.example.weathersnap.presentation.create_report

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.weathersnap.presentation.navigation.Routes
import com.example.weathersnap.presentation.weather.MetricCard
import com.example.weathersnap.ui.theme.CardDark
import com.example.weathersnap.ui.theme.DarkGreen
import com.example.weathersnap.ui.theme.LightOlive
import com.example.weathersnap.ui.theme.MetricBlue
import com.example.weathersnap.ui.theme.MetricBrown
import com.example.weathersnap.ui.theme.MetricGreen
import com.example.weathersnap.ui.theme.OliveGreen
import java.io.File


@Composable
fun CreateReportScreen(

    navController: NavController,

    sharedWeatherViewModel:
    SharedWeatherViewModel,

    sharedReportViewModel :
        SharedReportViewModel,

    viewModel: CreateReportViewModel =
        hiltViewModel()

) {

    val uiState by
    viewModel.uiState.collectAsState()

    val weather by
    sharedWeatherViewModel
        .selectedWeather
        .collectAsState()

    val imagePath by
    sharedReportViewModel
        .imagePath
        .collectAsState()

    val originalSize by
    sharedReportViewModel
        .originalSize
        .collectAsState()

    val compressedSize by
    sharedReportViewModel
        .compressedSize
        .collectAsState()

//    DisposableEffect(Unit) {
//
//        onDispose {
//
//            if (!uiState.isSaved) {
//
//                viewModel.clearTemporaryImage()
//            }
//        }
//    }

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
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(
                    horizontal = 8.dp,
                    vertical = 6.dp
                )
        )
        {

            // TOP CARD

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
                            text = "Create Report",
                            style =
                            MaterialTheme.typography
                                .headlineSmall,

                            fontWeight =
                            FontWeight.Bold,

                            color = Color(0xFF2D3A1F)
                        )

                        Text(
                            text =
                            "Capture, compress, annotate",

                            color = Color.DarkGray
                        )
                    }

                    Button(
                        onClick = {
                            navController.popBackStack()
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

            // WEATHER CARD

            weather?.let {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = CardDark
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            modifier =
                            Modifier.fillMaxWidth(),

                            horizontalArrangement =
                            Arrangement.SpaceBetween
                        ) {

                            Column {

                                Text(
                                    text = it.cityName,

                                    color = Color.White,

                                    style =
                                    MaterialTheme
                                        .typography
                                        .headlineSmall,

                                    fontWeight =
                                    FontWeight.Bold
                                )

                                Text(
                                    text =
                                    it.condition,

                                    color = Color.LightGray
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
                                    "${it.temperature}°C",

                                    modifier =
                                    Modifier.padding(
                                        horizontal =
                                        14.dp,
                                        vertical =
                                        10.dp
                                    ),

                                    color = Color.White,

                                    fontWeight =
                                    FontWeight.Bold
                                )
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Row(
                            modifier =
                            Modifier.fillMaxWidth(),

                            horizontalArrangement =
                            Arrangement.spacedBy(8.dp)
                        ) {

                            MetricCard(
                                title = "Humidity",
                                value = "${it.humidity}%",

                                color = MetricGreen,

                                modifier =
                                Modifier.weight(1f)
                            )

                            MetricCard(
                                title = "Wind",
                                value =
                                "${it.windSpeed} m/s",

                                color = MetricBlue,

                                modifier =
                                Modifier.weight(1f)
                            )

                            MetricCard(
                                title = "Pressure",
                                value =
                                "${it.pressure}",

                                color = MetricBrown,

                                modifier =
                                Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // PHOTO CARD

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardDark
                )
            ) {

                Column(
                    modifier = Modifier.padding(14.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clip(
                                RoundedCornerShape(
                                    16.dp
                                )
                            )
                            .background(
                                brush =
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFF4A4A3E),
                                        Color(0xFF5C6900)
                                    )
                                )
                            ),

                        contentAlignment =
                        Alignment.Center
                    ) {

                        if (imagePath == null) {

                            Text(
                                text = "Photo preview",
                                color = Color.White
                            )

                        } else {

                            Log.d(
                                "IMAGE_DEBUG",
                                "Path: $imagePath"
                            )

                            Log.d(
                                "IMAGE_DEBUG",
                                "File exists: ${
                                    imagePath?.let {
                                        File(it).exists()
                                    }
                                }"
                            )

                            Log.d(
                                "IMAGE_DEBUG",
                                "File size: ${
                                    imagePath?.let {
                                        File(it).length()
                                    }
                                }"
                            )

                            AsyncImage(
                                model = File(imagePath),

                                contentDescription =
                                null,

                                modifier = Modifier
                                    .fillMaxSize(),

                                contentScale =
                                ContentScale.Crop
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Button(
                        onClick = {

                            navController.navigate(
                                Routes.CameraScreen.route
                            )
                        },

                        modifier =
                        Modifier.fillMaxWidth(),

                        shape =
                        RoundedCornerShape(50.dp),

                        colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                            LightOlive
                        )
                    ) {

                        Text(
                            "Capture Photo",
                            color = Color.Black
                        )
                    }

                    if (imagePath != null) {

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text =
                            "Original: ${originalSize / 1024} KB",

                            color = Color.White
                        )

                        Text(
                            text =
                            "Compressed: ${compressedSize / 1024} KB",

                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // NOTES CARD

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardDark
                )
            ) {

                Column(
                    modifier = Modifier.padding(14.dp)
                ) {

                    Text(
                        text = "Field Notes",

                        color = Color.White,

                        fontWeight =
                        FontWeight.SemiBold
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    OutlinedTextField(
                        value = uiState.notes,

                        onValueChange = {
                            viewModel.updateNotes(it)
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),

                        placeholder = {

                            Text(
                                "Notes",
                                color = Color.Gray
                            )
                        },

                        shape =
                        RoundedCornerShape(12.dp),

                        colors =
                        TextFieldDefaults.colors(

                            focusedContainerColor =
                            Color.Transparent,

                            unfocusedContainerColor =
                            Color.Transparent,

                            focusedIndicatorColor =
                            Color.Gray,

                            unfocusedIndicatorColor =
                            Color.Gray,

                            focusedTextColor =
                            Color.White,

                            unfocusedTextColor =
                            Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(

                enabled =
                !uiState.isSaving &&
                        !uiState.isSaved,

                onClick = {

                    weather?.let {

                        viewModel.saveReport(

                            weather = it,

                            imagePath =
                            imagePath ?: "",

                            originalSize =
                            originalSize,

                            compressedSize =
                            compressedSize
                        ) {

                            navController.navigate(
                                Routes
                                    .SavedReportsScreen
                                    .route
                            )
                        }
                    }
                },

                modifier =
                Modifier.fillMaxWidth(),

                shape =
                RoundedCornerShape(50.dp),

                colors =
                ButtonDefaults.buttonColors(
                    containerColor =
                    LightOlive
                )
            ) {

                Text(

                    when {

                        uiState.isSaving ->
                            "Saving..."

                        uiState.isSaved ->
                            "Saved"

                        else ->
                            "Save Report"
                    },

                    color = Color.Black
                )
            }
        }
    }
}
//@Composable
//fun CreateReportScreen(
//
//    navController: NavController,
//
//    sharedWeatherViewModel:
//    SharedWeatherViewModel,
//
//    viewModel: CreateReportViewModel =
//        hiltViewModel()
//
//){
//
//    val uiState by
//    viewModel.uiState.collectAsState()
//
//    DisposableEffect(Unit) {
//
//        onDispose {
//
//            if (!uiState.isSaved) {
//
//                viewModel.clearTemporaryImage()
//            }
//        }
//    }
//
//    val weather by
//    sharedWeatherViewModel
//        .selectedWeather
//        .collectAsState()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.White)
//            .padding(16.dp)
//    ) {
//
//        Text(
//            text = "Create Report",
//            style = MaterialTheme.typography.headlineMedium,
//            fontWeight = FontWeight.Bold
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        weather?.let {
//
//            Card(
//                modifier = Modifier.fillMaxWidth(),
//                shape = RoundedCornerShape(20.dp),
//                elevation = CardDefaults.cardElevation(
//                    defaultElevation = 6.dp
//                )
//            ) {
//
//                Column(
//                    modifier = Modifier.padding(20.dp)
//                ) {
//
//                    Text(
//                        text = it.cityName,
//                        style = MaterialTheme.typography.headlineSmall,
//                        fontWeight = FontWeight.Bold
//                    )
//
//                    Spacer(modifier = Modifier.height(12.dp))
//
//                    Text(
//                        text = "${it.temperature}°C",
//                        style = MaterialTheme.typography.displaySmall,
//                        fontWeight = FontWeight.Bold
//                    )
//
//                    Spacer(modifier = Modifier.height(12.dp))
//
//                    Text(
//                        text = "Condition: ${it.condition}"
//                    )
//
//                    Text(
//                        text = "Humidity: ${it.humidity}%"
//                    )
//
//                    Text(
//                        text = "Wind Speed: ${it.windSpeed} km/h"
//                    )
//
//                    Text(
//                        text = "Pressure: ${it.pressure} hPa"
//                    )
//                }
//            }
//        }
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Text(
//            text = "Photo Preview",
//            style = MaterialTheme.typography.titleMedium,
//            fontWeight = FontWeight.SemiBold
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(220.dp)
//                .clip(RoundedCornerShape(20.dp))
//                .border(
//                    width = 1.dp,
//                    color = Color.Gray,
//                    shape = RoundedCornerShape(20.dp)
//                ),
//            contentAlignment = Alignment.Center
//        ) {
//
//            if (uiState.imagePath == null) {
//
//                Text(
//                    text = "No Image Captured",
//                    color = Color.Gray
//                )
//
//            } else {
//
//                AsyncImage(
//                    model = uiState.imagePath,
//                    contentDescription = null,
//
//                    modifier = Modifier
//                        .fillMaxSize(),
//
//                    contentScale =
//                    ContentScale.Crop
//                )
//            }
//        }
//
//        if (uiState.imagePath != null) {
//
//            Spacer(modifier = Modifier.height(12.dp))
//
//            Text(
//                text =
//                "Original Size: ${
//                    uiState.originalImageSize / 1024
//                } KB"
//            )
//
//            Text(
//                text =
//                "Compressed Size: ${
//                    uiState.compressedImageSize / 1024
//                } KB"
//            )
//        }
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Button(
//            onClick = {
//
//                navController.navigate(
//                    Routes.CameraScreen.route
//                )
//
//            },
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(16.dp)
//        ) {
//
//            Icon(
//                imageVector = Icons.Default.CameraAlt,
//                contentDescription = null
//            )
//
//            Spacer(modifier = Modifier.height(4.dp))
//
//            Text("Capture Photo")
//        }
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        OutlinedTextField(
//            value = uiState.notes,
//            onValueChange = {
//                viewModel.updateNotes(it)
//            },
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(140.dp),
//
//            placeholder = {
//                Text("Write notes...")
//            },
//
//            shape = RoundedCornerShape(20.dp),
//
//            colors = TextFieldDefaults.colors(
//                focusedIndicatorColor = Color.Black,
//                unfocusedIndicatorColor = Color.Gray,
//                focusedContainerColor = Color.White,
//                unfocusedContainerColor = Color.White
//            )
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(
//
//            enabled =
//            !uiState.isSaving &&
//                    !uiState.isSaved,
//
//            onClick = {
//
//                weather?.let {
//
//                    viewModel.saveReport(
//                        weather = it
//                    ) {
//
//                        navController.navigate(
//                            Routes.SavedReportsScreen.route
//                        )
//                    }
//                }
//            },
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(16.dp)
//        ) {
//
//            Text(
//
//                when {
//
//                    uiState.isSaving ->
//                        "Saving..."
//
//                    uiState.isSaved ->
//                        "Saved"
//
//                    else ->
//                        "Save Report"
//                }
//            )
//        }
//    }
//}