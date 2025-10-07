package space.mariya.quiz.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import space.mariya.quiz.R


open class MainViewModel : ViewModel() {

    // Состояние UI, которое будет отслеживаться Compose
    var currentQuestion by mutableStateOf<Data?>(null)
        set // Доступ для чтения снаружи, только для записи внутри ViewModel

    enum class AnswerState {
        NONE, CORRECT, INCORRECT
    }


    var answerState by mutableStateOf(AnswerState.NONE)

    var selectedOption by mutableStateOf<ImageOption?>(null)
        private set

    var canGoToNextQuestion by mutableStateOf(false)
        private set

    private val questions = listOf(
        Data(
            word = "Apple",
            correctAnswerImageResId = space.mariya.quiz.R.drawable.apple_image, // Предполагаем, что у вас есть такие ресурсы
            options = listOf(
                ImageOption(imageResId = space.mariya.quiz.R.drawable.apple_image, isCorrect = true),
                ImageOption(imageResId = space.mariya.quiz.R.drawable.banana_image, isCorrect = false),
                ImageOption(imageResId = space.mariya.quiz.R.drawable.orange_image, isCorrect = false)


            )

        ),
        Data(
            word = "Banana",
            correctAnswerImageResId = R.drawable.banana_image, // Замените на актуальный R.drawable
            options = listOf(
                ImageOption(imageResId = R.drawable.apple_image, isCorrect = false), // Замените на актуальный R.drawable
                ImageOption(imageResId = R.drawable.banana_image, isCorrect = true), // Замените на актуальный R.drawable
                ImageOption(imageResId = R.drawable.grape_image, isCorrect = false)  // Замените на актуальный R.drawable
            )
        )
    )


    private var currentQuestionIndex = 0

    init {
        loadQuestion()
    }

    private fun loadQuestion() {
        if (currentQuestionIndex < questions.size) {
            currentQuestion = questions[currentQuestionIndex]
            answerState = AnswerState.NONE
            selectedOption = null // Сбрасываем выбранный вариант
            canGoToNextQuestion = false
        } else {
            currentQuestion = null // Игра окончена
            answerState = AnswerState.NONE
            selectedOption = null
            canGoToNextQuestion = false
        }
    }

    fun selectAnswer(selectedOption: ImageOption) {
        // Проверяем, не был ли уже дан ответ на текущий вопрос
        if (answerState != AnswerState.NONE || this.selectedOption == selectedOption) {
            return // Если ответ уже дан, ничего не делаем
        }
        this.selectedOption = selectedOption
        if (selectedOption.isCorrect) {
            answerState = AnswerState.CORRECT
            canGoToNextQuestion = true
            // Не загружаем следующую задачу сразу.
            // Это будет сделано после того, как пользователь увидит, что ответ правильный,
            // и, возможно, нажмет кнопку "Далее".
        } else {
            answerState = AnswerState.INCORRECT
            // При неправильном ответе, мы не переключаем вопрос.
            // Пользователь может выбрать другую опцию.
        }
    }

    // Метод для перехода к следующему вопросу после получения правильного ответа
    fun goToNextQuestion() {
        if (answerState == AnswerState.CORRECT && canGoToNextQuestion) {
            currentQuestionIndex++
            loadQuestion()
        }
        // Если ответ был неправильным, ничего не происходит, пользователь может выбрать другую опцию.
    }

    fun resetGame() {
        currentQuestionIndex = 0
        loadQuestion()
    }
}