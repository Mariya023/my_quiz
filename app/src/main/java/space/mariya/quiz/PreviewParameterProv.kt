package space.mariya.quiz
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import space.mariya.quiz.ui.theme.Data
import space.mariya.quiz.ui.theme.ImageOption
import space.mariya.quiz.ui.theme.MainViewModel

class MainViewModelPreviewParameterProvider : PreviewParameterProvider<MainViewModel> {
    override val values: Sequence<MainViewModel> = sequenceOf(
        // Пример 1: Начальное состояние (вопрос есть, ответ не выбран)
        FakeMainViewModel(
            initialQuestion = Data(
                word = "Apple",
                correctAnswerImageResId = R.drawable.apple_image,
                options = listOf(
                    ImageOption(imageResId = R.drawable.apple_image, isCorrect = true),
                    ImageOption(imageResId = R.drawable.banana_image, isCorrect = false),
                    ImageOption(imageResId = R.drawable.orange_image, isCorrect = false)
                )
            ),
            initialAnswerState = MainViewModel.AnswerState.NONE // Используем AnswerState.NONE
        ),
        // Пример 2: Правильный ответ выбран
        FakeMainViewModel(
            initialQuestion = Data(
                word = "Apple",
                correctAnswerImageResId = R.drawable.apple_image,
                options = listOf(
                    ImageOption(imageResId = R.drawable.apple_image, isCorrect = true),
                    ImageOption(imageResId = R.drawable.banana_image, isCorrect = false),
                    ImageOption(imageResId = R.drawable.orange_image, isCorrect = false)
                )
            ),
            initialAnswerState = MainViewModel.AnswerState.CORRECT // Используем AnswerState.CORRECT
        ),

        // Пример 3: Неправильный ответ выбран
        FakeMainViewModel(
            initialQuestion = Data(
                word = "Apple",
                correctAnswerImageResId = R.drawable.apple_image,
                options = listOf(
                    ImageOption(imageResId = R.drawable.apple_image, isCorrect = true),
                    ImageOption(imageResId = R.drawable.banana_image, isCorrect = false),
                    ImageOption(imageResId = R.drawable.orange_image, isCorrect = false)
                )
            ),
            initialAnswerState = MainViewModel.AnswerState.INCORRECT // Используем AnswerState.INCORRECT
        ),

        // Пример 4: Конец викторины (нет вопросов)
        FakeMainViewModel(
            initialQuestion = null,
            initialAnswerState = MainViewModel.AnswerState.NONE // Обычно NONE при отсутствии вопросов
        )
    )
}
