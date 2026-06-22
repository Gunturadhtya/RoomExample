package com.gntr.roomexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gntr.roomexample.data.ApiService
import com.gntr.roomexample.ui.theme.RoomExampleTheme
import com.gntr.roomexample.viewmodel.RequestLogViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val apiService = ApiService()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as RoomExampleApp
        val viewModelFactory = RequestLogViewModel.Factory(app.requestLogRepository, app.apiKeyRepository)

        val viewModel: RequestLogViewModel by viewModels { viewModelFactory }

        enableEdgeToEdge()
        setContent {
            RoomExampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ApiDisplayScreen(
                        apiService = apiService,
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun ApiDisplayScreen(
    apiService: ApiService,
    viewModel: RequestLogViewModel,
    modifier: Modifier = Modifier
) {
    var responseText by rememberSaveable { mutableStateOf("Press the button to fetch data") }
    var idInput by rememberSaveable { mutableStateOf("") }

    val savedApiKey by viewModel.currentApiKey.collectAsStateWithLifecycle()
    var apiKeyInput by rememberSaveable(savedApiKey) { mutableStateOf(savedApiKey) }

    val requestLogs by viewModel.logs.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = apiKeyInput,
            onValueChange = {
                apiKeyInput = it
                viewModel.saveApiKey(it)
            },
            label = { Text("API Key") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = idInput,
            onValueChange = { idInput = it },
            label = { Text("ID (Optional)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                scope.launch {
                    val targetId = idInput.trim()
                    val endpoint = if (targetId.isNotEmpty()) "data/$targetId" else "data"
                    val currentKey = apiKeyInput // Capture locally for the log

                    responseText = "Fetching $endpoint..."

                    try {
                        val result = apiService.getGenericEndpoint(apiKey = currentKey, endpoint = endpoint)
                        responseText = result
                        viewModel.addLog(apiKey = currentKey, endpoint = endpoint, isSuccess = true, response = result)
                    } catch (e: Exception) {
                        val errorMessage = e.message ?: "Unknown error"
                        responseText = "Error: $errorMessage"
                        viewModel.addLog(apiKey = currentKey, endpoint = endpoint, isSuccess = false, response = errorMessage)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = apiKeyInput.isNotBlank()
        ) {
            Text("Fetch Users API")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = MaterialTheme.shapes.medium
        ) {
            val scrollState = rememberScrollState()

            Text(
                text = responseText,
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(scrollState),
                style = MaterialTheme.typography.bodyMedium,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Request Logs", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(requestLogs, key = { it.timestamp }) { log ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            apiKeyInput = log.apiKey
                            idInput = log.extractedId
                            viewModel.saveApiKey(log.apiKey)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "[${log.formattedTime}] /${log.endpoint}",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (log.isSuccess) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = log.response,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 2
                        )
                    }
                }
            }
        }
    }
}