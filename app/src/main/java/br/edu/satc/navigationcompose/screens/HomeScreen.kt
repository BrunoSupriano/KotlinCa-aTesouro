package br.edu.satc.navigationcompose.screens

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.ui.tooling.preview.Preview
import br.edu.satc.navigationcompose.ui.theme.NavigationComposeTheme
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.satc.navigationcompose.ui.components.GlassButton
import br.edu.satc.navigationcompose.ui.components.GlassCard
import br.edu.satc.navigationcompose.ui.components.GradientBackground

@Composable
fun HomeScreen(onStartGame: () -> Unit) {
    val activity = LocalContext.current as Activity

    // Sair do app ao pressionar voltar na tela inicial
    BackHandler {
        activity.finish()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "🏆",
                fontSize = 90.sp,
                modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Caça ao Tesouro",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Resolva os enigmas e encontre o tesouro escondido!",
                fontSize = 15.sp,
                color = Color.White.copy(alpha = 0.65f),
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "✨ Como jogar",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Cada tela apresenta um enigma. Descubra a resposta e avance para a próxima pista até encontrar o tesouro!",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.70f),
                    lineHeight = 21.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                GlassButton(
                    text = "🚀  Iniciar Caça ao Tesouro",
                    onClick = onStartGame,
                    modifier = Modifier.fillMaxWidth(),
                    isPrimary = true
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Tela Inicial")
@Composable
private fun HomeScreenPreview() {
    NavigationComposeTheme {
        HomeScreen(onStartGame = {})
    }
}
