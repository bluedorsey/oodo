package com.example.reimbursementmanagement.Main_Ui

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.compose.ui.graphics.asAndroidBitmap
import com.cloudinary.Cloudinary
import com.example.reimbursementmanagement.Main_Ui.compo.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun NewExpenseScreen(
    onBackClick: () -> Unit,
    onSubmitSuccess: () -> Unit,
    modifier: Modifier = Modifier

) {
    var amountText by remember { mutableStateOf("") }
    var descriptionText by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }

    // Media States
    var imageBitmap by remember { mutableStateOf<ImageBitmap?>(null) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var isUploading by remember { mutableStateOf(false) }
    
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    
    // Resolve chosen gallery URI to ImageBitmap
    LaunchedEffect(imageUri) {
        if (imageUri != null) {
            withContext(Dispatchers.IO) {
                try {
                    val stream = context.contentResolver.openInputStream(imageUri!!)
                    val bm = BitmapFactory.decodeStream(stream)
                    withContext(Dispatchers.Main) {
                        imageBitmap = bm?.asImageBitmap()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    val takePictureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            imageBitmap = bitmap.asImageBitmap()
            imageUri = null
        }
    }

    val pickMediaLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            imageUri = uri
        }
    }

    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AppColors.Background,
        bottomBar = {
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500, delayMillis = 400)) + slideInVertically(tween(500, delayMillis = 400)) { it / 2 }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(AppColors.Background)
                        .navigationBarsPadding()
                        .padding(horizontal = AppDimens.ScreenPadding, vertical = 24.dp)
                ) {
                    PrimaryActionButton(
                        text = if (isUploading) "Uploading..." else "Submit Expense",
                        onClick = { 
                            if (isUploading) return@PrimaryActionButton
                            
                            coroutineScope.launch {
                                try {
                                    val bytesToUpload: ByteArray? = if (imageUri != null) {
                                        withContext(Dispatchers.IO) {
                                            context.contentResolver.openInputStream(imageUri!!)?.readBytes()
                                        }
                                    } else if (imageBitmap != null) {
                                        withContext(Dispatchers.Default) {
                                            val byteStream = java.io.ByteArrayOutputStream()
                                            imageBitmap!!.asAndroidBitmap().compress(android.graphics.Bitmap.CompressFormat.JPEG, 90, byteStream)
                                            byteStream.toByteArray()
                                        }
                                    } else {
                                        null
                                    }

                                    if (bytesToUpload != null) {
                                        isUploading = true
                                        withContext(Dispatchers.IO) {
                                            val appInfo = context.packageManager.getApplicationInfo(context.packageName, android.content.pm.PackageManager.GET_META_DATA)
                                            val url = appInfo.metaData.getString("CLOUDINARY_URL")
                                            if (url.isNullOrEmpty()) throw Exception("Cloudinary URL not configured")
                                            
                                            val cloudinary = com.cloudinary.Cloudinary(url)
                                            cloudinary.uploader().upload(bytesToUpload, mapOf("resource_type" to "auto"))
                                        }
                                        isUploading = false
                                        Toast.makeText(context, "Upload Success!", Toast.LENGTH_SHORT).show()
                                        imageBitmap = null
                                        imageUri = null
                                    } else {
                                        Toast.makeText(context, "Please select an image first", Toast.LENGTH_SHORT).show()
                                    }
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                    isUploading = false
                                    Toast.makeText(context, "Upload Failed: ${e.message}", Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            DetailTopBar(onBackClick = onBackClick)

            Spacer(modifier = Modifier.height(24.dp))

            // Header Section
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(400)) + slideInVertically(tween(400)) { 50 }
            ) {
                Column(modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding)) {
                    Text(
                        text = "New Expense",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.TextPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Log your latest transaction details for audit\ntrail.",
                        fontSize = 14.sp,
                        color = AppColors.TextSecondary,
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Form Fields
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500, delayMillis = 100)) + slideInVertically(tween(500, delayMillis = 100)) { 50 }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    ReceiptUploaderSection(
                        selectedBitmap = imageBitmap,
                        onScanClick = { takePictureLauncher.launch(null) },
                        onUploadClick = {
                            pickMediaLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        onClearImage = {
                            imageBitmap = null
                            imageUri = null
                        }
                    )
                    AmountInput(
                        currency = "USD",
                        amount = amountText,
                        onAmountChange = { amountText = it }
                    )

                    DropdownInput(
                        title = "CATEGORY",
                        hint = "Select Category",
                        onClick = { /* Open Category Selector */ }
                    )

                    DateInput(
                        date = "11/24/2023",
                        onClick = { /* Open Date Picker */ }
                    )

                    TextAreaInput(
                        value = descriptionText,
                        onValueChange = { descriptionText = it }
                    )


                    
                    Spacer(modifier = Modifier.height(32.dp)) // Bottom padding so it scrolls past submit button
                }
            }
        }
    }
}
