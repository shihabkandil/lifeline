package org.logcode.lifeline.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.logcode.lifeline.R

@Preview
@Composable
fun OverlappingLogos() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        LogoChip(
            modifier = Modifier
                .align(Alignment.Center)
                .size(150.dp)
                .offset(y = 100.dp).rotate(18f),
            painter = painterResource(R.drawable.linkedin),
            imageScale = 0.55f
        )
        LogoChip(
            modifier = Modifier
                .size(120.dp)
                .offset(
                    x = 180.dp,
                    y = 200.dp
                ).rotate(18f),
            painter = painterResource(R.drawable.youtube),
            imageScale = 1.2f,
        )
        LogoChip(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .size(90.dp)
                .offset(
                    x = (-40).dp,
                    y = 80.dp
                ).rotate(-25f),
            painter = painterResource(R.drawable.adobe),
            imageScale = 0.5f
        )
        LogoChip(
            modifier = Modifier
                .size(90.dp)
                .offset(
                    x = 20.dp,
                    y = 260.dp
                ).rotate(16f),
            painter = painterResource(R.drawable.onedrive),
            imageScale = 1.2f,
        )
    }
}