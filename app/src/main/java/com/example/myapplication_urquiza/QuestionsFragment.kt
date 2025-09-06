package com.example.myapplication_urquiza

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast


class QuestionsFragment : Activity() {

    private lateinit var tvQuestion: TextView
    private lateinit var btnMercury: Button
    private lateinit var btnVenus: Button
    private lateinit var btnEarth: Button
    private lateinit var btnMars: Button
    private lateinit var btnJupiter: Button
    private lateinit var btnSaturn: Button
    private lateinit var btnUranus: Button
    private lateinit var btnNeptune: Button

    private var currentQuestionResId: Int = 0


    companion object {
        const val EXTRA_SELECTED_ANSWER_ID = "extra_selected_answer_id"
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.page2_opts)


        currentQuestionResId = intent.getIntExtra(Page1QuestionsActivity.EXTRA_QUESTION_ID, 0)
        if (currentQuestionResId == 0) {
            Toast.makeText(this, "Error: No question received.", Toast.LENGTH_SHORT).show()
            finish() // Close activity if no question
            return
        }

        tvQuestion = findViewById(R.id.tvQuestion)
        btnMercury = findViewById(R.id.btnMercury)
        btnVenus = findViewById(R.id.btnVenus)
        btnEarth = findViewById(R.id.btnEarth)
        btnMars = findViewById(R.id.btnMars)
        btnJupiter = findViewById(R.id.btnJupiter)
        btnSaturn = findViewById(R.id.btnSaturn)
        btnUranus = findViewById(R.id.btnUranus)
        btnNeptune = findViewById(R.id.btnNeptune)

        try {
            tvQuestion.text = getString(currentQuestionResId)


            btnMercury.text = getString(R.string.planet_mercury)
            btnVenus.text = getString(R.string.planet_venus)
            btnEarth.text = getString(R.string.planet_earth)
            btnMars.text = getString(R.string.planet_mars)
            btnJupiter.text = getString(R.string.planet_jupiter)
            btnSaturn.text = getString(R.string.planet_saturn)
            btnUranus.text = getString(R.string.planet_uranus)
            btnNeptune.text = getString(R.string.planet_neptune)
        } catch (e: Exception) {
            Toast.makeText(this, "Error loading content: ${e.message}", Toast.LENGTH_LONG).show()
            finish()
        }


        val planetButtons = listOf(
            btnMercury to R.string.planet_mercury,
            btnVenus to R.string.planet_venus,
            btnEarth to R.string.planet_earth,
            btnMars to R.string.planet_mars,
            btnJupiter to R.string.planet_jupiter,
            btnSaturn to R.string.planet_saturn,
            btnUranus to R.string.planet_uranus,
            btnNeptune to R.string.planet_neptune
        )

        planetButtons.forEach { (button, planetResId) ->
            button.setOnClickListener {
                navigateToAnswerPage(planetResId)
            }
        }
    }

    private fun navigateToAnswerPage(selectedAnswerResId: Int) {

        val intent = Intent(this, AnswersFragment::class.java).apply {
            putExtra(Page1QuestionsActivity.EXTRA_QUESTION_ID, currentQuestionResId)
            putExtra(EXTRA_SELECTED_ANSWER_ID, selectedAnswerResId)
        }
        startActivity(intent)
        finish()
    }
}