package space.mariya.quiz.ui.theme

data class ImageOption(val imageResId: Int, val isCorrect: Boolean)
data class Data(val word: String, val correctAnswerImageResId: Int, val options: List<ImageOption>)
