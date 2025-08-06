package org.logcode.lifeline.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.logcode.lifeline.R

@Preview
@Composable
fun LogoChip(
    modifier: Modifier = Modifier,
    painter: Painter,
    imageScale: Float = 0.8f,
    ) {
    Box(modifier = modifier) {
        Image(
            painter = painterResource(R.drawable.logo_chip),
            contentDescription = "Chip Background Image",
            modifier = Modifier.fillMaxSize(),
        )
        Image(
            painter = painter,
            contentDescription = "Foreground Logo Image",
            modifier = Modifier
                .scale(imageScale)
                .aspectRatio(1f).align(Alignment.Center).clip(RoundedCornerShape(42.dp)),
            contentScale = ContentScale.Inside,
        )
    }
}