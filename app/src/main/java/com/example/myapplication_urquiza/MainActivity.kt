package com.example.myapplication_urquiza

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast


class Page1QuestionsActivity : Activity() {

    private lateinit var tvQuizTitle: TextView
    private lateinit var btnLargestPlanet: Button
    private lateinit var btnMostMoons: Button
    private lateinit var btnSpinsOnSide: Button


    companion object {
        const val EXTRA_QUESTION_ID = "extra_question_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.page1_questions)

        tvQuizTitle = findViewById(R.id.tvQuizTitle)
        btnLargestPlanet = findViewById(R.id.btnLargestPlanet)
        btnMostMoons = findViewById(R.id.btnMostMoons)
        btnSpinsOnSide = findViewById(R.id.btnSpinsOnSide)


        try {
            tvQuizTitle.text = getString(R.string.app_name)
            btnLargestPlanet.text = getString(R.string.question_largest)
            btnMostMoons.text = getString(R.string.question_most_moons)
            btnSpinsOnSide.text = getString(R.string.question_spins_side)
        } catch (e: Exception) {
            Toast.makeText(this, "Error loading content: ${e.message}", Toast.LENGTH_LONG).show()
            finish()
        }

        btnLargestPlanet.setOnClickListener {
            navigateToOptionsPage(R.string.question_largest)
        }

        btnMostMoons.setOnClickListener {
            navigateToOptionsPage(R.string.question_most_moons)
        }

        btnSpinsOnSide.setOnClickListener {
            navigateToOptionsPage(R.string.question_spins_side)
        }
    }

    private fun navigateToOptionsPage(questionResId: Int) {

        val intent = Intent(this, QuestionsFragment::class.java).apply {
            putExtra(EXTRA_QUESTION_ID, questionResId)
        }
        startActivity(intent)
    }
}