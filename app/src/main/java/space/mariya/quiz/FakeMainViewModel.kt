package space.mariya.quiz
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import space.mariya.quiz.R
import space.mariya.quiz.ui.theme.Data
import space.mariya.quiz.ui.theme.MainViewModel


class FakeMainViewModel(
    initialQuestion: Data?,
    initialAnswerState: MainViewModel.AnswerState // Измените тип на MainViewModel.AnswerState
) : MainViewModel() {

    init {
        // Переопределяем состояния с фиктивными данными
        currentQuestion = initialQuestion
        answerState = initialAnswerState // Теперь присваивание корректное
    }
}


