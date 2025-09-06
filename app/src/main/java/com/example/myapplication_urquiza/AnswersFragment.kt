package com.example.myapplication_urquiza

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import android.graphics.Color

class AnswersFragment : Activity() {

    private lateinit var tvAnswerQuestion: TextView
    private lateinit var btnAnswerJupiter: Button
    private lateinit var tvAnswerDetail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.answerpage)

        tvAnswerQuestion = findViewById(R.id.tvAnswerQuestion)
        btnAnswerJupiter = findViewById(R.id.btnAnswerJupiter)
        tvAnswerDetail = findViewById(R.id.tvAnswerDetail)


        val questionResId = intent.getIntExtra(Page1QuestionsActivity.EXTRA_QUESTION_ID, 0)
        val selectedAnswerResId = intent.getIntExtra(QuestionsFragment.EXTRA_SELECTED_ANSWER_ID, 0)

        if (questionResId == 0 || selectedAnswerResId == 0) {
            Toast.makeText(this, "Error: Missing data for answer.", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        try {
            tvAnswerQuestion.text = getString(questionResId)
            btnAnswerJupiter.text = getString(selectedAnswerResId) // Displays the chosen planet name
            checkAnswer(questionResId, selectedAnswerResId)
        } catch (e: Exception) {
            Toast.makeText(this, "Error loading content: ${e.message}", Toast.LENGTH_LONG).show()
            finish()
        }

        btnAnswerJupiter.setOnClickListener {

            val intent = Intent(this, Page1QuestionsActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun checkAnswer(questionResId: Int, selectedAnswerResId: Int) {
        val isCorrect: Boolean
        val explanationResId: Int

        when (questionResId) {
            R.string.question_largest -> {
                isCorrect = (selectedAnswerResId == R.string.planet_jupiter)
                explanationResId = R.string.answer_largest
            }
            R.string.question_most_moons -> {
                isCorrect = (selectedAnswerResId == R.string.planet_saturn)
                explanationResId = R.string.answer_most_moons
            }
            R.string.question_spins_side -> {
                isCorrect = (selectedAnswerResId == R.string.planet_uranus)
                explanationResId = R.string.answer_spins_side
            }
            else -> {
                Toast.makeText(this, "Error: Unknown question.", Toast.LENGTH_SHORT).show()
                finish()
                return
            }
        }

        try {
            if (isCorrect) {
                btnAnswerJupiter.setBackgroundColor(Color.parseColor("#4CAF50")) // Green color
                tvAnswerDetail.text = getString(explanationResId)
            } else {
                btnAnswerJupiter.setBackgroundColor(Color.parseColor("#F44336")) // Red color
                tvAnswerDetail.text = getString(R.string.answer_incorrect)
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error setting answer result: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}