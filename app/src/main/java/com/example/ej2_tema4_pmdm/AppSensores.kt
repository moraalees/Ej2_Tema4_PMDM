package com.example.ej2_tema4_pmdm

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.ui.platform.LocalContext
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaSensores(onBack: () -> Unit) {
    val context = LocalContext.current
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }
    var acelerometro by remember { mutableStateOf(FloatArray(3)) }
    var giroscopio by remember { mutableStateOf(FloatArray(3)) }
    var luz by remember { mutableStateOf(0f) }

    val sensorListener = remember {
        object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    when (event.sensor.type) {
                        Sensor.TYPE_ACCELEROMETER ->
                            acelerometro = event.values.clone()
                        Sensor.TYPE_GYROSCOPE ->
                            giroscopio = event.values.clone()
                        Sensor.TYPE_LIGHT ->
                            luz = event.values[0]
                    }
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
    }

    DisposableEffect(Unit) {
        val accel = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val gyro = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val light = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
        accel?.let { sensorManager.registerListener(sensorListener, it, SensorManager.SENSOR_DELAY_UI) }
        gyro?.let { sensorManager.registerListener(sensorListener, it, SensorManager.SENSOR_DELAY_UI) }
        light?.let { sensorManager.registerListener(sensorListener, it, SensorManager.SENSOR_DELAY_UI) }

        onDispose {
            sensorManager.unregisterListener(sensorListener)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sensores") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .padding(padding),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Text("Acelerómetro", fontSize = 22.sp, color = MaterialTheme.colorScheme.primary)
            Text("X: ${acelerometro[0]}", fontSize = 18.sp)
            Text("Y: ${acelerometro[1]}", fontSize = 18.sp)
            Text("Z: ${acelerometro[2]}", fontSize = 18.sp)

            Spacer(modifier = Modifier.height(20.dp))

            Text("Giroscopio", fontSize = 22.sp, color = MaterialTheme.colorScheme.primary)
            Text("X: ${giroscopio[0]}", fontSize = 18.sp)
            Text("Y: ${giroscopio[1]}", fontSize = 18.sp)
            Text("Z: ${giroscopio[2]}", fontSize = 18.sp)

            Spacer(modifier = Modifier.height(20.dp))

            Text("Luz ambiental", fontSize = 22.sp, color = MaterialTheme.colorScheme.primary)
            Text("$luz lx", fontSize = 18.sp)
        }
    }
}