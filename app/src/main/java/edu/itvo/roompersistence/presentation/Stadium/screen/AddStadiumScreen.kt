package edu.itvo.roompersistence.presentation.Stadium.screen

import android.Manifest
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import edu.itvo.roompersistence.core.createImageUri
import edu.itvo.roompersistence.presentation.core.components.BaseCard
import edu.itvo.roompersistence.presentation.Stadium.event.AddStadiumEvent
import edu.itvo.roompersistence.presentation.Stadium.event.AddStadiumUiEvent
import edu.itvo.roompersistence.presentation.Stadium.viewmodel.AddStadiumViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddStadiumScreen(
    stadiumId: Long?,
    onNavigateBack: () -> Unit,
    viewModel: AddStadiumViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    /*
    =========================================
    UI EVENTS
    =========================================
     */

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is AddStadiumUiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                    if (event.navigateBack) onNavigateBack()
                }
            }
        }
    }

    /*
    =========================================
    TEMP CAMERA URI
    =========================================
     */

    var cameraImageUri by remember {
        mutableStateOf<Uri>(createImageUri(context))
    }

    /*
    =========================================
    GALLERY PICKER
    =========================================
     */

    val imagePickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickVisualMedia()
        ) { uri ->
            uri?.let {
                viewModel.onEvent(AddStadiumEvent.OnPhotoSelected(it.toString()))
            }
        }

    /*
    =========================================
    CAMERA LAUNCHER
    =========================================
     */

    val takePictureLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicture()
        ) { success ->
            if (success) {
                viewModel.onEvent(AddStadiumEvent.OnPhotoSelected(cameraImageUri.toString()))
                cameraImageUri = createImageUri(context)
            }
        }

    /*
    =========================================
    CAMERA PERMISSION
    =========================================
     */

    val cameraPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) takePictureLauncher.launch(cameraImageUri)
        }

    Scaffold(

        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(if (stadiumId == null) "Add Stadium" else "Edit Stadium")
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    scrolledContainerColor = Color.Unspecified,
                    navigationIconContentColor = Color.Unspecified,
                    titleContentColor = Color.Unspecified,
                    actionIconContentColor = Color.Unspecified
                )
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            BaseCard {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    /*
                    =========================================
                    NAME
                    =========================================
                     */

                    OutlinedTextField(
                        value = uiState.name,
                        onValueChange = {
                            viewModel.onEvent(AddStadiumEvent.OnNameChanged(it))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Stadium Name") },
                        singleLine = true
                    )

                    /*
                    =========================================
                    CITY
                    =========================================
                     */

                    OutlinedTextField(
                        value = uiState.city,
                        onValueChange = {
                            viewModel.onEvent(AddStadiumEvent.OnCityChanged(it))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("City") },
                        singleLine = true
                    )

                    /*
                    =========================================
                    COUNTRY
                    =========================================
                     */

                    OutlinedTextField(
                        value = uiState.country,
                        onValueChange = {
                            viewModel.onEvent(AddStadiumEvent.OnCountryChanged(it))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Country") },
                        singleLine = true
                    )

                    /*
                    =========================================
                    CAPACITY
                    =========================================
                     */

                    OutlinedTextField(
                        value = uiState.capacity,
                        onValueChange = {
                            viewModel.onEvent(AddStadiumEvent.OnCapacityChanged(it))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Capacity") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    /*
                    =========================================
                    PHOTO SECTION
                    =========================================
                     */

                    Button(
                        onClick = {
                            imagePickerLauncher.launch(
                                PickVisualMediaRequest(
                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(imageVector = Icons.Default.PhotoLibrary, contentDescription = null)
                        Text(" Select From Gallery")
                    }

                    Button(
                        onClick = {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = null)
                        Text(" Take Photo")
                    }

                    HorizontalDivider()

                    /*
                    =========================================
                    PHOTO PREVIEW
                    =========================================
                     */

                    Card(modifier = Modifier.fillMaxWidth()) {
                        if (uiState.photoUri != null) {
                            AsyncImage(
                                model = uiState.photoUri,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(240.dp),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Text(
                                text = "No photo selected",
                                modifier = Modifier.padding(24.dp)
                            )
                        }
                    }

                    /*
                    =========================================
                    SAVE BUTTON
                    =========================================
                     */

                    Button(
                        onClick = { viewModel.onEvent(AddStadiumEvent.SaveStadium) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(if (stadiumId == null) "Save Stadium" else "Update Stadium")
                    }
                }
            }
        }
    }
}
