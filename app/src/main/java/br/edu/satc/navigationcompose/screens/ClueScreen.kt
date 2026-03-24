package br.edu.satc.navigationcompose.screens

import androidx.activity.compose.BackHandler
import androidx.compose.ui.tooling.preview.Preview
import br.edu.satc.navigationcompose.ui.theme.NavigationComposeTheme
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.satc.navigationcompose.data.clues
import br.edu.satc.navigationcompose.ui.components.GlassButton
import br.edu.satc.navigationcompose.ui.components.GlassCard
import br.edu.satc.navigationcompose.ui.components.GradientBackground

@Composable
fun ClueScreen(
    clueIndex: Int,
    onNext: (nextIndex: Int) -> Unit,
    onBack: () -> Unit,
    onGoHome: () -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    // Voltar físico vai para Home antes de sair do app
    BackHandler {
        onGoHome()
    }

    val clue = clues[clueIndex]
    val totalClues = clues.size
    var answerText by remember(clueIndex) { mutableStateOf("") }
    var showError by remember(clueIndex) { mutableStateOf(false) }
    var showHint by remember(clueIndex) { mutableStateOf(false) }

    val normalizedAnswer = answerText.trim().lowercase()
        .replace("ã", "a").replace("â", "a").replace("á", "a").replace("à", "a")
        .replace("ê", "e").replace("é", "e")
        .replace("í", "i")
        .replace("ô", "o").replace("ó", "o")
        .replace("ú", "u").replace("ü", "u")
        .replace("ç", "c")

    val normalizedCorrect = clue.answer.trim().lowercase()
        .replace("ã", "a").replace("â", "a").replace("á", "a").replace("à", "a")
        .replace("ê", "e").replace("é", "e")
        .replace("í", "i")
        .replace("ô", "o").replace("ó", "o")
        .replace("ú", "u").replace("ü", "u")
        .replace("ç", "c")

    val isCorrect = normalizedAnswer == normalizedCorrect
    val isLastClue = clueIndex == totalClues - 1

    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Cabeçalho com progresso
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Pista ${clueIndex + 1} de $totalClues",
                        color = Color.White.copy(alpha = 0.65f),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = clue.emoji,
                        fontSize = 28.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Barra de progresso
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    repeat(totalClues) { i ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(4.dp)
                                .background(
                                    color = if (i <= clueIndex)
                                        Color(0xFF8B5CF6)
                                    else
                                        Color.White.copy(alpha = 0.20f),
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }

            // Conteúdo central
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                // Card do enigma
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "🔍 Enigma",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFB0A0FF)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = clue.riddle,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White,
                        lineHeight = 26.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Card da resposta
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "💡 Sua resposta",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFB0A0FF)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = answerText,
                        onValueChange = {
                            answerText = it
                            showError = false
                        },
                        placeholder = {
                            Text("Digite sua resposta...", color = Color.White.copy(alpha = 0.35f))
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = if (isCorrect && answerText.isNotEmpty())
                                Color(0xFF4ADE80)
                            else
                                Color(0xFF8B5CF6),
                            unfocusedBorderColor = Color.White.copy(alpha = 0.25f),
                            cursorColor = Color(0xFF8B5CF6),
                            focusedContainerColor = Color.White.copy(alpha = 0.05f),
                            unfocusedContainerColor = Color.White.copy(alpha = 0.05f)
                        ),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(
                            onDone = { keyboardController?.hide() }
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Feedback de resposta
                    AnimatedVisibility(
                        visible = answerText.isNotEmpty(),
                        enter = fadeIn() + slideInVertically(),
                        exit = fadeOut()
                    ) {
                        Column {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (isCorrect) "✅ Resposta correta!" else "❌ Tente novamente",
                                color = if (isCorrect) Color(0xFF4ADE80) else Color(0xFFFF6B6B),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Botão de dica
                    GlassButton(
                        text = if (showHint) "🙈 Ocultar dica" else "💭 Ver dica",
                        onClick = { showHint = !showHint },
                        modifier = Modifier.fillMaxWidth()
                    )

                    AnimatedVisibility(
                        visible = showHint,
                        enter = fadeIn() + slideInVertically(),
                        exit = fadeOut()
                    ) {
                        Column {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Dica: ${clue.hint}",
                                color = Color(0xFFFFD700).copy(alpha = 0.85f),
                                fontSize = 13.sp,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }

            // Botões de navegação
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GlassButton(
                    text = "← Voltar",
                    onClick = onBack,
                    modifier = Modifier.weight(1f)
                )
                GlassButton(
                    text = if (isLastClue) "Tesouro! 🏆" else "Próxima →",
                    onClick = {
                        if (isCorrect) {
                            keyboardController?.hide()
                            onNext(clueIndex + 1)
                        } else {
                            showError = true
                        }
                    },
                    enabled = isCorrect,
                    isPrimary = true,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Pista 1")
@Composable
private fun ClueScreenFirstPreview() {
    NavigationComposeTheme {
        ClueScreen(clueIndex = 0, onNext = {}, onBack = {}, onGoHome = {})
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Pista Final")
@Composable
private fun ClueScreenLastPreview() {
    NavigationComposeTheme {
        ClueScreen(clueIndex = 3, onNext = {}, onBack = {}, onGoHome = {})
    }
}
