package com.example.weathersnap.presentation.weather

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.weathersnap.domain.model.City
import com.example.weathersnap.presentation.create_report.SharedWeatherViewModel
import com.example.weathersnap.presentation.navigation.Routes
import com.example.weathersnap.ui.theme.CardDark
import com.example.weathersnap.ui.theme.DarkGreen
import com.example.weathersnap.ui.theme.LightOlive
import com.example.weathersnap.ui.theme.MetricBlue
import com.example.weathersnap.ui.theme.MetricBrown
import com.example.weathersnap.ui.theme.MetricGreen
import com.example.weathersnap.ui.theme.OliveGreen

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun WeatherScreen(

    navController: NavController,

    sharedWeatherViewModel:
    SharedWeatherViewModel,

    viewModel: WeatherViewModel =
        hiltViewModel()

) {

    val uiState by
    viewModel.uiState.collectAsState()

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
//                .padding(12.dp)
        ) {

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
                            text = "WeatherSnap",
                            style =
                            MaterialTheme.typography
                                .headlineSmall,

                            fontWeight =
                            FontWeight.Bold,

                            color = Color(0xFF2D3A1F)
                        )

                        Text(
                            text =
                            "Live weather reports \n with camera evidence",

                            color = Color.DarkGray
                        )
                    }

                    Button(
                        onClick = {
                            navController.navigate(
                                Routes.SavedReportsScreen.route
                            )
                        },
                        colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                            OliveGreen
                        ),
                        shape =
                        RoundedCornerShape(12.dp)
                    ) {

                        Text(
                            "Reports",
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // SEARCH CARD

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF11160D)
                )
            ) {

                Column(
                    modifier = Modifier.padding(14.dp)
                ) {

                    Text(
                        text = "City",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment =
                        Alignment.CenterVertically
                    ) {

                        OutlinedTextField(
                            value = uiState.query,
                            onValueChange = {
                                viewModel.onQueryChanged(it)
                            },

                            modifier = Modifier.weight(1f),

                            shape =
                            RoundedCornerShape(10.dp),

                            colors =
                            TextFieldDefaults.colors(
                                focusedContainerColor =
                                Color.Transparent,

                                unfocusedContainerColor =
                                Color.Transparent,

                                focusedIndicatorColor =
                                LightOlive,

                                unfocusedIndicatorColor =
                                Color.Gray,

                                focusedTextColor =
                                Color.White,

                                unfocusedTextColor =
                                Color.White
                            )
                        )

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Button(
                            onClick = {

                            },
                            shape =
                            RoundedCornerShape(50.dp),

                            colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                LightOlive
                            )
                        ) {

                            Text(
                                "Search",
                                color = Color.Black
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text =
                        "Enter more than 2 letters to start city suggestions.",

                        color = Color.Gray,

                        style =
                        MaterialTheme.typography
                            .bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // SUGGESTIONS

            if (uiState.cities.isNotEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    LazyColumn {

                        items(uiState.cities) { city ->

                            CityItem(
                                city = city,
                                onClick = {
                                    viewModel.fetchWeather(city)
                                }
                            )

                            HorizontalDivider()
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            // WEATHER CARD

            uiState.weather?.let { weather ->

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
                                    text = weather.cityName,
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
                                    weather.condition,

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
                                    "${weather.temperature}°C",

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
                                value =
                                "${weather.humidity}%",

                                color = MetricGreen,

                                modifier =
                                Modifier.weight(1f)
                            )

                            MetricCard(
                                title = "Wind",
                                value =
                                "${weather.windSpeed} m/s",

                                color = MetricBlue,

                                modifier =
                                Modifier.weight(1f)
                            )

                            MetricCard(
                                title = "Pressure",
                                value =
                                "${weather.pressure}",

                                color = MetricBrown,

                                modifier =
                                Modifier.weight(1f)
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(14.dp)
                        )

                        Card(
                            modifier =
                            Modifier.fillMaxWidth(),

                            colors =
                            CardDefaults.cardColors(
                                containerColor =
                                Color(0xFF45453B)
                            )
                        ) {

                            Row(
                                modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),

                                horizontalArrangement =
                                Arrangement.SpaceBetween
                            ) {

                                Text(
                                    text =
                                    "Report readiness",

                                    color = Color.LightGray
                                )

                                Text(
                                    text =
                                    "Camera and Room DB enabled",

                                    color = Color.White,

                                    fontWeight =
                                    FontWeight.SemiBold
                                )
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(18.dp)
                        )

                        Button(
                            onClick = {

                                sharedWeatherViewModel
                                    .setWeather(weather)

                                navController.navigate(
                                    Routes
                                        .CreateReportScreen
                                        .route
                                )
                            },

                            modifier =
                            Modifier.fillMaxWidth(),

                            shape =
                            RoundedCornerShape(
                                50.dp
                            ),

                            colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                LightOlive
                            )
                        ) {

                            Text(
                                "Create Report",
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MetricCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        )
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = title,
                color = Color.LightGray,

                style =
                MaterialTheme.typography
                    .bodySmall
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


//@Composable
//fun WeatherScreen(
//
//    navController: NavController,
//
//    sharedWeatherViewModel:
//    SharedWeatherViewModel,
//
//    viewModel: WeatherViewModel =
//        hiltViewModel()
//
//) {
//
//    val uiState by viewModel.uiState.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.White)
//            .padding(16.dp)
//    ) {
//
//        Text(
//            text = "WeatherSnap",
//            style = MaterialTheme.typography.headlineMedium,
//            fontWeight = FontWeight.Bold
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        OutlinedTextField(
//            value = uiState.query,
//            onValueChange = {
//                viewModel.onQueryChanged(it)
//            },
//            modifier = Modifier.fillMaxWidth(),
//            placeholder = {
//                Text("Search city")
//            },
//            leadingIcon = {
//                Icon(
//                    imageVector = Icons.Default.Search,
//                    contentDescription = null
//                )
//            },
//            singleLine = true,
//            shape = RoundedCornerShape(16.dp),
//            colors = TextFieldDefaults.colors(
//                focusedIndicatorColor = Color.Black,
//                unfocusedIndicatorColor = Color.Gray,
//                focusedContainerColor = Color.White,
//                unfocusedContainerColor = Color.White
//            )
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        Text(
//            text = "Enter more than 2 letters to start city suggestions",
//            style = MaterialTheme.typography.bodySmall,
//            color = Color.Gray
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        AnimatedVisibility(
//            visible = uiState.cities.isNotEmpty()
//        ) {
//
//            Card(
//                modifier = Modifier.fillMaxWidth(),
//                shape = RoundedCornerShape(16.dp),
//                elevation = CardDefaults.cardElevation(
//                    defaultElevation = 4.dp
//                )
//            ) {
//
//                LazyColumn {
//
//                    items(uiState.cities) { city ->
//
//                        CityItem(
//                            city = city,
//                            onClick = {
//                                viewModel.fetchWeather(city)
//                            }
//                        )
//
//                        HorizontalDivider()
//                    }
//                }
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        if (uiState.isLoading) {
//
//            Box(
//                modifier = Modifier.fillMaxWidth(),
//                contentAlignment = Alignment.Center
//            ) {
//
//                CircularProgressIndicator()
//            }
//        }
//
//        uiState.error?.let {
//
//            Text(
//                text = it,
//                color = Color.Red
//            )
//        }
//
//        uiState.weather?.let { weather ->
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
//                        text = weather.cityName,
//                        style = MaterialTheme.typography.headlineSmall,
//                        fontWeight = FontWeight.Bold
//                    )
//
//                    Spacer(modifier = Modifier.height(12.dp))
//
//                    Text(
//                        text = "${weather.temperature}°C",
//                        style = MaterialTheme.typography.displaySmall,
//                        fontWeight = FontWeight.Bold
//                    )
//
//                    Spacer(modifier = Modifier.height(12.dp))
//
//                    Text(
//                        text = "Condition: ${weather.condition}"
//                    )
//
//                    Text(
//                        text = "Humidity: ${weather.humidity}%"
//                    )
//
//                    Text(
//                        text = "Wind Speed: ${weather.windSpeed} km/h"
//                    )
//
//                    Text(
//                        text = "Pressure: ${weather.pressure} hPa"
//                    )
//                }
//            }
//
//            Spacer(modifier = Modifier.height(20.dp))
//
//            Button(
//                onClick = {
//
//                    uiState.weather?.let {
//
//                        sharedWeatherViewModel
//                            .setWeather(it)
//
//                        navController.navigate(
//                            Routes.CreateReportScreen.route
//                        )
//                    }},
//                modifier = Modifier.fillMaxWidth(),
//                shape = RoundedCornerShape(16.dp)
//            ) {
//
//                Text("Create Report")
//            }
//
//            Spacer(modifier = Modifier.height(12.dp))
//
//            Button(
//                onClick = {
//
//                },
//                modifier = Modifier.fillMaxWidth(),
//                shape = RoundedCornerShape(16.dp)
//            ) {
//
//                Text("Saved Reports")
//            }
//        }
//    }
//}
//


@Composable
fun CityItem(
    city: City,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .padding(16.dp)
    ) {

        Text(
            text = city.name,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = buildString {

                append(city.country)

                city.state?.let {
                    append(", $it")
                }
            },
            color = Color.Gray,
            style = MaterialTheme.typography.bodySmall
        )
    }
}