package br.edu.satc.navigationcompose.screens

import androidx.activity.compose.BackHandler
import androidx.compose.ui.tooling.preview.Preview
import br.edu.satc.navigationcompose.ui.theme.NavigationComposeTheme
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.satc.navigationcompose.data.clues
import br.edu.satc.navigationcompose.ui.components.GlassButton
import br.edu.satc.navigationcompose.ui.components.GlassCard
import br.edu.satc.navigationcompose.ui.components.GradientBackground
import br.edu.satc.navigationcompose.viewmodel.GameViewModel

@Composable
fun TreasureScreen(
    gameViewModel: GameViewModel,
    onRestart: () -> Unit,
    onGoHome: () -> Unit = onRestart
) {
    val elapsedSeconds by gameViewModel.elapsedSeconds.collectAsState()

    // Voltar físico vai para Home antes de sair do app
    BackHandler {
        onGoHome()
    }

    // Para o timer ao entrar nesta tela
    LaunchedEffect(Unit) {
        gameViewModel.stopTimer()
    }

    val trophyScale = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        trophyScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    val totalMinutes = elapsedSeconds / 60
    val totalSeconds = elapsedSeconds % 60
    val timeFormatted = "%02d:%02d".format(totalMinutes, totalSeconds)

    val performance = when {
        elapsedSeconds < 60 -> "Incrível! 🔥 Velocíssimo!"
        elapsedSeconds < 120 -> "Muito bom! ⚡ Expert em enigmas!"
        elapsedSeconds < 300 -> "Ótimo! 🌟 Caçador talentoso!"
        else -> "Parabéns! 🎉 Você chegou ao fim!"
    }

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
                fontSize = 96.sp,
                modifier = Modifier.graphicsLayer(
                    scaleX = trophyScale.value,
                    scaleY = trophyScale.value
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Parabéns!",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Você encontrou o tesouro!",
                fontSize = 18.sp,
                color = Color(0xFFFFD700),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(32.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {

                Text(
                    text = "📊 Resultado",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFB0A0FF)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "⏱️ Tempo total",
                        color = Color.White.copy(alpha = 0.75f),
                        fontSize = 15.sp
                    )
                    Text(
                        text = timeFormatted,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🧩 Enigmas resolvidos",
                        color = Color.White.copy(alpha = 0.75f),
                        fontSize = 15.sp
                    )
                    Text(
                        text = "${clues.size}/${clues.size}",
                        color = Color(0xFF4ADE80),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = performance,
                    color = Color(0xFFFFD700),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                GlassButton(
                    text = "🔄  Jogar Novamente",
                    onClick = onRestart,
                    modifier = Modifier.fillMaxWidth(),
                    isPrimary = true
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Tela do Tesouro")
@Composable
private fun TreasureScreenPreview() {
    NavigationComposeTheme {
        TreasureScreen(
            gameViewModel = GameViewModel(),
            onRestart = {}
        )
    }
}
