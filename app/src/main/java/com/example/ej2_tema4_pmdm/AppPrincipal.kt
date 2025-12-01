package com.example.ej2_tema4_pmdm

import android.media.MediaPlayer
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
@Composable
fun VistaTiendas(modifier: Modifier = Modifier){
    var rvstate = rememberLazyListState()

    LazyColumn(
        state = rvstate
    ) {
        items(getTiendas()) {tienda ->
            CardTienda(tienda)
        }
    }
}

@Composable
fun CardTienda(tienda: Tienda) {
    val context = LocalContext.current
    var enDetalle by rememberSaveable { mutableStateOf(false) }
    val infiniteTransition = rememberInfiniteTransition(label = "ofertaTransition")
    val ofertaScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (tienda.oferta) 1.05f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ofertaScale"
    )
    val transition = updateTransition(enDetalle, label = "detalleTransition")
    val cardScale by transition.animateFloat(label = "cardScale") { if (it) 1.03f else 1f }
    val cardElevation by transition.animateDp(label = "cardElevation") {
        if (it) 12.dp else 4.dp
    }
    val shadowColor by transition.animateColor(label = "shadowColor") {
        if (it) Color(0x55FF0000) else Color.Black.copy(alpha = 0.25f)
    }
    val offsetX = remember { Animatable(0f) }
    suspend fun playSound(rawId: Int) {
        val mp = MediaPlayer.create(context, rawId)
        mp.start()
        mp.setOnCompletionListener { it.release() }
    }
    val swipeScope = rememberCoroutineScope()
    val gestureModifier = Modifier.pointerInput(Unit) {
        detectHorizontalDragGestures(
            onDragEnd = {
                swipeScope.launch {
                    if (offsetX.value > 200f) {
                        playSound(R.raw.caja)
                    }
                    else if (offsetX.value < -200f) {
                        playSound(R.raw.explosion)
                    }
                    offsetX.animateTo(
                        targetValue = 0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    )
                }
            }
        ) { change, dragAmount ->
            change.consume()
            swipeScope.launch {
                offsetX.snapTo(offsetX.value + dragAmount)
            }
        }
    }
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .height(300.dp)
            .offset { IntOffset(offsetX.value.toInt(), 0) }
            .graphicsLayer {
                scaleX = cardScale * ofertaScale
                scaleY = cardScale * ofertaScale
                shadowElevation = cardElevation.toPx()
                shape = RoundedCornerShape(16.dp)
                clip = false
            }
            .shadow(cardElevation, RoundedCornerShape(16.dp), ambientColor = shadowColor)
            .then(gestureModifier)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = tienda.photo),
                    contentDescription = "Imagen de la tienda",
                    modifier = Modifier
                        .size(160.dp)
                        .clip(CircleShape)
                )
                Spacer(Modifier.height(15.dp))
                Button(onClick = { enDetalle = !enDetalle }) {
                    Text(text = if (enDetalle) "Modo Normal" else "Modo Detalle")
                }
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(8.dp)
            ) {
                Text(tienda.nombre, fontSize = 20.sp)
                Text(tienda.calle, fontSize = 15.sp)
                Text(tienda.productoPrincipal, fontSize = 15.sp)

                if (tienda.oferta) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color.Green
                    )
                }
                Spacer(Modifier.height(10.dp))
                AnimatedVisibility(
                    visible = enDetalle,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Text(tienda.descripcion, fontSize = 15.sp)
                }
                AnimatedVisibility(visible = !enDetalle) {
                    Text(tienda.descripcion, fontSize = 10.sp)
                }
            }
        }
    }
}


