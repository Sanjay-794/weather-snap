package com.example.weathersnap.presentation.camera

import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import com.example.weathersnap.presentation.create_report.CreateReportViewModel
import com.example.weathersnap.presentation.create_report.SharedReportViewModel
import com.example.weathersnap.ui.theme.LightOlive
import com.example.weathersnap.utils.ImageCompressor
import com.example.weathersnap.utils.createImageFile


@Composable
fun CameraScreen(

    navController: NavController,

    createReportViewModel:
    CreateReportViewModel,
    sharedReportViewModel: SharedReportViewModel

) {

    val context = LocalContext.current

    val lifecycleOwner =
        LocalLifecycleOwner.current

    val previewView = remember {
        PreviewView(context)
    }

    val imageCapture = remember {
        ImageCapture.Builder()
            .build()
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract =
            ActivityResultContracts
                .RequestPermission()
        ) {

        }

    BackHandler {

        navController.popBackStack()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        // CAMERA PREVIEW

        AndroidView(
            factory = {
                previewView
            },
            modifier = Modifier.fillMaxSize()
        )

        // DARK OVERLAY

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color.Black.copy(alpha = 0.15f)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 12.dp,
                    vertical = 18.dp
                )
                .navigationBarsPadding(),

            verticalArrangement =
            Arrangement.SpaceBetween
        ) {

            // TOP BAR

            Row(
                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement =
                Arrangement.SpaceBetween,

                verticalAlignment =
                Alignment.CenterVertically
            ) {

                Text(
                    text = "Custom Camera",

                    color = Color.White,

                    style =
                    MaterialTheme.typography
                        .headlineMedium,

                    fontWeight =
                    FontWeight.Bold
                )

                Button(
                    onClick = {

                        navController.popBackStack()
                    },

                    shape =
                    RoundedCornerShape(50.dp),

                    colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                        Color.Black.copy(
                            alpha = 0.35f
                        )
                    ),

                    modifier = Modifier
                        .height(42.dp)
                        .border(
                            width = 1.dp,
                            color =
                            Color.White.copy(
                                alpha = 0.25f
                            ),

                            shape =
                            RoundedCornerShape(
                                50.dp
                            )
                        )
                ) {

                    Text(
                        text = "Close",
                        color = Color.White
                    )
                }
            }

            // BOTTOM CAPTURE AREA

            Column {

                Button(
                    onClick = {

                        val imageFile =
                            createImageFile(context)

                        val outputOptions =
                            ImageCapture
                                .OutputFileOptions
                                .Builder(imageFile)
                                .build()

                        imageCapture.takePicture(

                            outputOptions,

                            ContextCompat
                                .getMainExecutor(
                                    context
                                ),

                            object :
                                ImageCapture
                                .OnImageSavedCallback {

                                override fun onImageSaved(
                                    outputFileResults:
                                    ImageCapture
                                    .OutputFileResults
                                ) {

                                    val compressedResult =
                                        ImageCompressor
                                            .compressImage(
                                                context =
                                                context,

                                                imagePath =
                                                imageFile
                                                    .absolutePath
                                            )

                                    if (
                                        imageFile.exists()
                                    ) {

                                        imageFile.delete()
                                    }

                                    val compressedPath =
                                        compressedResult
                                            .first

                                    val originalSize =
                                        compressedResult
                                            .second

                                    val compressedSize =
                                        compressedResult
                                            .third

                                    sharedReportViewModel
                                        .updateImage(

                                            imagePath =
                                            compressedPath,

                                            originalSize =
                                            originalSize,

                                            compressedSize =
                                            compressedSize
                                        )

//                                    createReportViewModel
//                                        .updateImage(
//
//                                            imagePath =
//                                            compressedPath,
//
//                                            originalSize =
//                                            originalSize,
//
//                                            compressedSize =
//                                            compressedSize
//                                        )

                                    navController
                                        .popBackStack()
                                }

                                override fun onError(
                                    exception:
                                    ImageCaptureException
                                ) {

                                    exception.printStackTrace()
                                }
                            }
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape =
                    RoundedCornerShape(50.dp),

                    colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                        LightOlive
                    )
                ) {

                    Text(
                        text = "Capture",
                        color = Color.Black
                    )
                }

                Spacer(
                    modifier = Modifier.height(6.dp)
                )
            }
        }
    }

    LaunchedEffect(Unit) {

        if (
            ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            startCamera(
                previewView = previewView,
                lifecycleOwner = lifecycleOwner,
                imageCapture = imageCapture
            )

        } else {

            permissionLauncher.launch(
                android.Manifest.permission.CAMERA
            )
        }
    }
}

private fun startCamera(

    previewView: PreviewView,

    lifecycleOwner:
    androidx.lifecycle.LifecycleOwner,

    imageCapture: ImageCapture

) {

    val cameraProviderFuture =
        ProcessCameraProvider
            .getInstance(previewView.context)

    cameraProviderFuture.addListener({

        val cameraProvider =
            cameraProviderFuture.get()

        val preview =
            Preview.Builder()
                .build()
                .also {

                    it.setSurfaceProvider(
                        previewView.surfaceProvider
                    )
                }

        val cameraSelector =
            CameraSelector.DEFAULT_BACK_CAMERA

        try {

            cameraProvider.unbindAll()

            cameraProvider.bindToLifecycle(
                lifecycleOwner,
                cameraSelector,
                preview,
                imageCapture
            )

        } catch (e: Exception) {

            e.printStackTrace()
        }

    }, ContextCompat.getMainExecutor(
        previewView.context
    ))
}

//@Composable
//fun CameraScreen(navController: NavController,
//
//                 createReportViewModel:
//                 CreateReportViewModel
//) {
//
//    val context = LocalContext.current
//
//    val permissionLauncher =
//        rememberLauncherForActivityResult(
//            contract =
//            ActivityResultContracts
//                .RequestPermission()
//        ) {
//
//        }
//
//    val lifecycleOwner =
//        LocalLifecycleOwner.current
//
//    val previewView = remember {
//        PreviewView(context)
//    }
//
//    val imageCapture = remember {
//        ImageCapture.Builder()
//            .build()
//    }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.Black)
//    ) {
//
//        AndroidView(
//            factory = {
//                previewView
//            },
//            modifier = Modifier.fillMaxSize()
//        )
//
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(16.dp),
//
//            verticalArrangement =
//            Arrangement.SpaceBetween
//        ) {
//
//            Text(
//                text = "Custom Camera",
//                color = Color.White,
//                style =
//                MaterialTheme.typography
//                    .headlineMedium
//            )
//
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth(),
//
//                horizontalArrangement =
//                Arrangement.SpaceEvenly
//            ) {
//
//                Button(
//                    onClick = {
//
//                        navController.popBackStack()
//
//                    }
//                ) {
//
//                    Text("Close")
//                }
//
//                Button(
//                    onClick = {
//
//                        val imageFile =
//                            createImageFile(context)
//
//                        val outputOptions =
//                            ImageCapture.OutputFileOptions.Builder(
//                                imageFile
//                            ).build()
//
//                        imageCapture.takePicture(
//                            outputOptions,
//                            ContextCompat.getMainExecutor(
//                                context
//                            ),
//
//                            object :
//                                ImageCapture
//                                .OnImageSavedCallback {
//
//                                override fun onImageSaved(
//                                    outputFileResults:
//                                    ImageCapture
//                                    .OutputFileResults
//                                ) {
//
//                                    val compressedResult =
//                                        ImageCompressor.compressImage(
//                                            context = context,
//                                            imagePath =
//                                            imageFile.absolutePath
//                                        )
//
//                                    if (imageFile.exists()) {
//                                        imageFile.delete()
//                                    }
//
//                                    val compressedPath =
//                                        compressedResult.first
//
//                                    val originalSize =
//                                        compressedResult.second
//
//                                    val compressedSize =
//                                        compressedResult.third
//
//                                    createReportViewModel
//                                        .updateImage(
//                                            imagePath =
//                                            compressedPath,
//                                            originalSize =
//                                            originalSize,
//                                            compressedSize =
//                                            compressedSize
//                                        )
//
//                                    navController.popBackStack()
//                                }
//
//                                override fun onError(
//                                    exception:
//                                    ImageCaptureException
//                                ) {
//
//                                    exception.printStackTrace()
//                                }
//                            }
//                        )
//
//                    }){
//
//                    Text(
//                        text = "Capture",
//                        color = Color.Black
//                    )
//                }
//            }
//        }
//    }
//
//    LaunchedEffect(Unit) {
//
//        if (
//            ContextCompat.checkSelfPermission(
//                context,
//                android.Manifest.permission.CAMERA
//            ) == PackageManager.PERMISSION_GRANTED
//        ) {
//
//            startCamera(
//                previewView = previewView,
//                lifecycleOwner = lifecycleOwner,
//                imageCapture = imageCapture
//            )
//
//        } else {
//
//            permissionLauncher.launch(
//                android.Manifest.permission.CAMERA
//            )
//        }
//    }
//}
//
//private fun startCamera(
//    previewView: PreviewView,
//    lifecycleOwner:
//    androidx.lifecycle.LifecycleOwner,
//    imageCapture: ImageCapture
//) {
//
//    val cameraProviderFuture =
//        ProcessCameraProvider
//            .getInstance(previewView.context)
//
//    cameraProviderFuture.addListener({
//
//        val cameraProvider =
//            cameraProviderFuture.get()
//
//        val preview =
//            Preview.Builder()
//                .build()
//                .also { preview ->
//
//                    preview.setSurfaceProvider(
//                        previewView.surfaceProvider
//                    )
//                }
//
//        val cameraSelector =
//            CameraSelector.DEFAULT_BACK_CAMERA
//
//        try {
//
//            cameraProvider.unbindAll()
//
//            cameraProvider.bindToLifecycle(
//                lifecycleOwner,
//                cameraSelector,
//                preview,
//                imageCapture
//            )
//
//        } catch (e: Exception) {
//
//            e.printStackTrace()
//        }
//
//    }, ContextCompat.getMainExecutor(
//        previewView.context
//    ))
//}