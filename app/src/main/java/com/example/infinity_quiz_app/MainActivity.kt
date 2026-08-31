package com.example.infinity_quiz_app

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var questionNumber: TextView
    private lateinit var questionText: TextView
    private lateinit var timerText: TextView
    private lateinit var questionProgress: ProgressBar

    private lateinit var optionButton1: Button
    private lateinit var optionButton2: Button
    private lateinit var optionButton3: Button
    private lateinit var optionButton4: Button

    private lateinit var restartButton: Button

    private var questions: List<Question> = emptyList()
    private var currentQuestionIndex = 0
    private var score = 0

    private var selectedTopics = ArrayList<String>()
    private var difficulty = "Easy"

    private var timer: CountDownTimer? = null

    private val normalOptionColor = Color.parseColor("#252A40")
    private val correctOptionColor = Color.parseColor("#168A5B")
    private val wrongOptionColor = Color.parseColor("#B83232")

    companion object {
        private const val QUESTION_TIME = 20_000L
        private const val TIMER_INTERVAL = 1_000L
        private const val FEEDBACK_DELAY = 700L
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        selectedTopics =
            intent.getStringArrayListExtra("SELECTED_TOPICS")
                ?: arrayListOf("Java")

        difficulty =
            intent.getStringExtra("DIFFICULTY")
                ?: "Easy"

        questionNumber = findViewById(R.id.questionNumber)
        questionText = findViewById(R.id.questiontext)
        timerText = findViewById(R.id.timerText)
        questionProgress = findViewById(R.id.questionProgress)

        optionButton1 = findViewById(R.id.optionbtn1)
        optionButton2 = findViewById(R.id.optionbtn2)
        optionButton3 = findViewById(R.id.optionbtn3)
        optionButton4 = findViewById(R.id.optionbtn4)

        restartButton = findViewById(R.id.restartbtn)

        loadQuestions()

        optionButton1.setOnClickListener { checkAnswer(0) }
        optionButton2.setOnClickListener { checkAnswer(1) }
        optionButton3.setOnClickListener { checkAnswer(2) }
        optionButton4.setOnClickListener { checkAnswer(3) }

        restartButton.setOnClickListener {
            currentQuestionIndex = 0
            score = 0
            loadQuestions()
            showQuestion()
        }

        showQuestion()
    }

    private fun loadQuestions() {

        questions = QuestionBank.getQuestions(
            selectedTopics = selectedTopics,
            difficulty = difficulty
        )

        if (questions.isEmpty()) {
            Toast.makeText(
                this,
                "No questions available for $difficulty",
                Toast.LENGTH_LONG
            ).show()
            finish()
            return
        }

        questionProgress.max = questions.size
    }

    private fun showQuestion() {

        timer?.cancel()

        if (currentQuestionIndex >= questions.size) {
            openResult()
            return
        }

        resetOptionColors()

        val question = questions[currentQuestionIndex]

        questionNumber.text =
            "Question ${currentQuestionIndex + 1} of ${questions.size}"

        questionText.text = question.question

        optionButton1.text = "A. ${question.options[0]}"
        optionButton2.text = "B. ${question.options[1]}"
        optionButton3.text = "C. ${question.options[2]}"
        optionButton4.text = "D. ${question.options[3]}"

        questionProgress.progress =
            currentQuestionIndex + 1

        enableOptions(true)
        startTimer()
    }

    private fun startTimer() {

        timer?.cancel()

        timer = object : CountDownTimer(
            QUESTION_TIME,
            TIMER_INTERVAL
        ) {

            override fun onTick(millisUntilFinished: Long) {
                timerText.text =
                    "${millisUntilFinished / 1000}s"
            }

            override fun onFinish() {
                timerText.text = "0s"
                moveToNextQuestion()
            }

        }.start()
    }

    private fun checkAnswer(selectedIndex: Int) {

        timer?.cancel()

        val currentQuestion =
            questions[currentQuestionIndex]

        val selectedAnswer =
            currentQuestion.options[selectedIndex]

        val isCorrect =
            selectedAnswer == currentQuestion.correctAnswer

        enableOptions(false)

        if (isCorrect) {

            score++

            // Correct answer = GREEN
            colorOption(
                getOptionButton(selectedIndex),
                correctOptionColor
            )

        } else {

            // Selected wrong answer = RED
            colorOption(
                getOptionButton(selectedIndex),
                wrongOptionColor
            )

            // Correct answer = GREEN
            val correctIndex =
                currentQuestion.options.indexOf(
                    currentQuestion.correctAnswer
                )

            if (correctIndex >= 0) {
                colorOption(
                    getOptionButton(correctIndex),
                    correctOptionColor
                )
            }
        }

        Handler(Looper.getMainLooper()).postDelayed(
            {
                moveToNextQuestion()
            },
            FEEDBACK_DELAY
        )
    }

    private fun getOptionButton(index: Int): Button {

        return when (index) {
            0 -> optionButton1
            1 -> optionButton2
            2 -> optionButton3
            else -> optionButton4
        }
    }

    private fun colorOption(
        button: Button,
        color: Int
    ) {

        button.backgroundTintList =
            ColorStateList.valueOf(color)

        button.setTextColor(Color.WHITE)
    }

    private fun resetOptionColors() {

        val buttons = listOf(
            optionButton1,
            optionButton2,
            optionButton3,
            optionButton4
        )

        buttons.forEach { button ->

            button.backgroundTintList =
                ColorStateList.valueOf(normalOptionColor)

            button.setTextColor(
                Color.parseColor("#E9ECF7")
            )
        }
    }

    private fun enableOptions(enabled: Boolean) {

        optionButton1.isEnabled = enabled
        optionButton2.isEnabled = enabled
        optionButton3.isEnabled = enabled
        optionButton4.isEnabled = enabled
    }

    private fun moveToNextQuestion() {

        timer?.cancel()

        currentQuestionIndex++

        if (currentQuestionIndex >= questions.size) {
            openResult()
        } else {
            showQuestion()
        }
    }

    private fun openResult() {

        timer?.cancel()

        val intent =
            Intent(
                this,
                ResultActivity::class.java
            )

        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL", questions.size)
        intent.putExtra("TOTAL_QUESTIONS", questions.size)
        intent.putExtra("DIFFICULTY", difficulty)

        intent.putStringArrayListExtra(
            "SELECTED_TOPICS",
            selectedTopics
        )

        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        timer?.cancel()
        super.onDestroy()
    }
}