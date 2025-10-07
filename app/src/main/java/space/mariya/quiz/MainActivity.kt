package space.mariya.quiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import space.mariya.quiz.ui.theme.ImageOption
import space.mariya.quiz.ui.theme.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import space.mariya.quiz.ui.theme.Data


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Инициализируем ViewModel
            val viewModel: MainViewModel = viewModel()
            QuizScreen(viewModel = viewModel)
        }
    }
}

@Composable
fun QuizScreen(viewModel: MainViewModel) {
    val currentQuestion = viewModel.currentQuestion
    val answerState = viewModel.answerState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Текст "Choose an [слово]"

        when (currentQuestion) {
            null -> {
                // Экран окончания игры
                Text(
                    text = "Congratulations! You've completed the quiz.",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = { viewModel.resetGame() }) {
                    Text("Play Again")
                }
            }
            else -> {
                // Экран с текущим вопросом
                Text(
                    text = "Question for: ${currentQuestion.word}",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(32.dp))

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    currentQuestion.options.forEach { option ->
                        AnswerButton(
                            option = option,
                            answerState = answerState,
                            isCurrentOption = (currentQuestion.options.firstOrNull { it.imageResId == option.imageResId } == option), // Проверка, является ли это текущей опцией
                            onClick = { viewModel.selectAnswer(option) }
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f)) // Занимает оставшееся пространство

                // Блок с кнопкой "Next Question" и/или сообщением о результате
                when (answerState) {
                    MainViewModel.AnswerState.CORRECT -> {
                        Button(onClick = { viewModel.goToNextQuestion() }) {
                            Text("Next Question")
                        }
                    }
                    MainViewModel.AnswerState.INCORRECT -> {
                        Text(
                            text = "Wrong answer! Try again.",
                            color = Color.Red,
                            textAlign = TextAlign.Center
                        )
                    }
                    MainViewModel.AnswerState.NONE -> {
                        // Ничего не показываем, пока ответ не выбран
                    }
                }
            }
        }
    }
}
@Composable
fun AnswerButton(
    option: ImageOption,
    answerState: MainViewModel.AnswerState,
    isCurrentOption: Boolean, // Может быть полезно для индикации, но здесь не используется напрямую
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(120.dp), // Примерный размер для кнопок с изображениями
        colors = ButtonDefaults.buttonColors(
            containerColor = when {
                // Если выбран правильный ответ и это он
                answerState == MainViewModel.AnswerState.CORRECT && option.isCorrect -> Color.Green.copy(alpha = 0.7f)
                // Если выбран неправильный ответ и это он
                answerState == MainViewModel.AnswerState.INCORRECT && !option.isCorrect -> Color.Red.copy(alpha = 0.7f)
                // Если выбран неправильный ответ, но мы показываем правильный
                answerState == MainViewModel.AnswerState.INCORRECT && option.isCorrect -> Color.Green.copy(alpha = 0.7f)
                // Если ответ еще не выбран
                else -> MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
            }
        ),
        enabled = answerState == MainViewModel.AnswerState.NONE // Кнопки активны, только если ответ не выбран
    ) {
        Image(
            painter = painterResource(id = option.imageResId),
            contentDescription = "Option Image",
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun QuizScreenPreview(
    @PreviewParameter(MainViewModelPreviewParameterProvider::class) viewModel: MainViewModel
) {
    QuizScreen(viewModel = viewModel)
}

