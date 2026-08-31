package com.example.infinity_quiz_app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.infinity_quiz_app.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ==========================================
        // GET RESULT DATA
        // ==========================================

        val score = intent.getIntExtra("SCORE", 0)

        val totalQuestions =
            intent.getIntExtra(
                "TOTAL_QUESTIONS",
                intent.getIntExtra("TOTAL", 0)
            )

        val difficulty =
            intent.getStringExtra("DIFFICULTY")
                ?: "Easy"

        val selectedTopics =
            intent.getStringArrayListExtra("SELECTED_TOPICS")
                ?: arrayListOf("Java")

        // ==========================================
        // CALCULATE RESULT
        // ==========================================

        val wrongAnswers =
            (totalQuestions - score).coerceAtLeast(0)

        // ==========================================
        // SCORE
        // ==========================================

        binding.scoreTextView.text =
            "$score / $totalQuestions"

        // ==========================================
        // CORRECT / WRONG
        // ==========================================

        binding.correctCountTextView.text =
            score.toString()

        binding.wrongCountTextView.text =
            wrongAnswers.toString()

        // ==========================================
        // DIFFICULTY
        // ==========================================

        binding.difficultyTextView.text =
            difficulty

        // ==========================================
        // RESULT MESSAGE
        // ==========================================

        binding.resultMessageTextView.text =
            when {

                totalQuestions == 0 ->
                    "No questions were attempted."

                score == totalQuestions ->
                    "Perfect score! Excellent work."

                score >= totalQuestions * 0.75 ->
                    "Excellent performance! Keep it up."

                score >= totalQuestions * 0.50 ->
                    "Good job! A little more practice will make you stronger."

                score >= totalQuestions * 0.25 ->
                    "Nice effort! Keep practicing and improve your score."

                else ->
                    "Keep learning and try again. You’ll get better!"
            }

        // ==========================================
        // RETRY QUIZ
        // ==========================================

        binding.restartButton.setOnClickListener {

            val retryIntent =
                Intent(
                    this,
                    MainActivity::class.java
                )

            retryIntent.putStringArrayListExtra(
                "SELECTED_TOPICS",
                selectedTopics
            )

            retryIntent.putExtra(
                "DIFFICULTY",
                difficulty
            )

            retryIntent.flags =
                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_NEW_TASK

            startActivity(retryIntent)

            finish()
        }

        // ==========================================
        // BACK TO CATEGORIES
        // ==========================================

        binding.categoriesButton.setOnClickListener {

            finish()
        }
    }
}