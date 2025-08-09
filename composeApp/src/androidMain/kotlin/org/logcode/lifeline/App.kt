package org.logcode.lifeline

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.logcode.lifeline.ui.components.OverlappingLogos
import org.logcode.lifeline.ui.theme.Grey100
import org.logcode.lifeline.ui.theme.Grey80

@Composable
@Preview
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Grey80, Grey100)
                    )
                )
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(22.dp))
            Text(
                "SubLine", fontSize = 32.sp, fontWeight = FontWeight.W500,
                color = Color.White,
            )
            Spacer(modifier = Modifier.height(22.dp))
            OverlappingLogos()
            Spacer(modifier = Modifier.height(202.dp))
            Spacer(modifier = Modifier.height(202.dp))
            Spacer(modifier = Modifier.height(202.dp))
            Spacer(modifier = Modifier.height(202.dp))
        }
    }
}

