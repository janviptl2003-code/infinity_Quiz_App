package com.example.infinity_quiz_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CategoryActivity : AppCompatActivity() {

    private lateinit var selectedCount: TextView
    private lateinit var startQuizButton: Button

    // Technologies
    private lateinit var checkJava: CheckBox
    private lateinit var checkJavaScript: CheckBox
    private lateinit var checkTypeScript: CheckBox
    private lateinit var checkReact: CheckBox
    private lateinit var checkNextJs: CheckBox
    private lateinit var checkNodeJs: CheckBox
    private lateinit var checkNestJs: CheckBox
    private lateinit var checkPython: CheckBox
    private lateinit var checkKotlin: CheckBox
    private lateinit var checkAndroid: CheckBox
    private lateinit var checkSql: CheckBox

    // Difficulty
    private lateinit var easyRadio: RadioButton
    private lateinit var mediumRadio: RadioButton
    private lateinit var hardRadio: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_category)

        // =========================
        // FIND VIEWS
        // =========================

        selectedCount = findViewById(R.id.selectedCount)
        startQuizButton = findViewById(R.id.startQuizButton)

        // Technologies
        checkJava = findViewById(R.id.checkJava)
        checkJavaScript = findViewById(R.id.checkJavaScript)
        checkTypeScript = findViewById(R.id.checkTypeScript)
        checkReact = findViewById(R.id.checkReact)
        checkNextJs = findViewById(R.id.checkNextJs)
        checkNodeJs = findViewById(R.id.checkNodeJs)
        checkNestJs = findViewById(R.id.checkNestJs)
        checkPython = findViewById(R.id.checkPython)
        checkKotlin = findViewById(R.id.checkKotlin)
        checkAndroid = findViewById(R.id.checkAndroid)
        checkSql = findViewById(R.id.checkSql)

        // Difficulty
        easyRadio = findViewById(R.id.easyRadio)
        mediumRadio = findViewById(R.id.mediumRadio)
        hardRadio = findViewById(R.id.hardRadio)

        // =========================
        // TECHNOLOGY CHECKBOXES
        // =========================

        val checkBoxes = listOf(
            checkJava,
            checkJavaScript,
            checkTypeScript,
            checkReact,
            checkNextJs,
            checkNodeJs,
            checkNestJs,
            checkPython,
            checkKotlin,
            checkAndroid,
            checkSql
        )

        checkBoxes.forEach { checkBox ->

            // Initial icon state
            updateCheckIcon(checkBox)

            checkBox.setOnCheckedChangeListener { button, _ ->

                updateCheckIcon(button)

                updateSelectedCount(checkBoxes)
            }
        }

        // =========================
        // DIFFICULTY
        // =========================

        setupDifficultySelection()

        // Initial topic count
        updateSelectedCount(checkBoxes)

        // =========================
        // START QUIZ
        // =========================

        startQuizButton.setOnClickListener {

            val selectedTopics = getSelectedTopics()
            val selectedDifficulty = getSelectedDifficulty()

            // No technology selected
            if (selectedTopics.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please select at least one technology",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // No difficulty selected
            if (selectedDifficulty.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please select a difficulty level",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // =========================
            // SEND DATA TO MAIN ACTIVITY
            // =========================

            val intent = Intent(
                this,
                MainActivity::class.java
            )

            intent.putStringArrayListExtra(
                "SELECTED_TOPICS",
                ArrayList(selectedTopics)
            )

            intent.putExtra(
                "SELECTED_DIFFICULTY",
                selectedDifficulty
            )

            startActivity(intent)

            finish()
        }
    }

    // =========================================================
    // DIFFICULTY SELECTION
    // =========================================================

    private fun setupDifficultySelection() {

        // Initial state
        updateDifficultyIcons()

        easyRadio.setOnClickListener {

            easyRadio.isChecked = true
            mediumRadio.isChecked = false
            hardRadio.isChecked = false

            updateDifficultyIcons()
        }

        mediumRadio.setOnClickListener {

            easyRadio.isChecked = false
            mediumRadio.isChecked = true
            hardRadio.isChecked = false

            updateDifficultyIcons()
        }

        hardRadio.setOnClickListener {

            easyRadio.isChecked = false
            mediumRadio.isChecked = false
            hardRadio.isChecked = true

            updateDifficultyIcons()
        }
    }

    // =========================================================
    // UPDATE DIFFICULTY ICONS
    // =========================================================

    private fun updateDifficultyIcons() {

        // EASY
        if (easyRadio.isChecked) {

            easyRadio.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_radio_selected,
                0
            )

        } else {

            easyRadio.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_radio_unselected,
                0
            )
        }

        // MEDIUM
        if (mediumRadio.isChecked) {

            mediumRadio.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_check_circle,
                0
            )

        } else {

            mediumRadio.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_radio_unselected,
                0
            )
        }

        // HARD
        if (hardRadio.isChecked) {

            hardRadio.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_check_circle,
                0
            )

        } else {

            hardRadio.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_radio_unselected,
                0
            )
        }
    }

    // =========================================================
    // TECHNOLOGY CHECK ICON
    // =========================================================

    private fun updateCheckIcon(
        checkBox: CompoundButton
    ) {

        if (checkBox.isChecked) {

            checkBox.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                R.drawable.ic_check_circle,
                0
            )

        } else {

            checkBox.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                0,
                0
            )
        }
    }

    // =========================================================
    // UPDATE SELECTED COUNT
    // =========================================================

    private fun updateSelectedCount(
        checkBoxes: List<CheckBox>
    ) {

        val count = checkBoxes.count {
            it.isChecked
        }

        selectedCount.text = "$count selected"

        startQuizButton.alpha = if (count > 0) {
            1.0f
        } else {
            0.5f
        }
    }

    // =========================================================
    // GET SELECTED TOPICS
    // =========================================================

    private fun getSelectedTopics(): ArrayList<String> {

        val selectedTopics = ArrayList<String>()

        if (checkJava.isChecked) {
            selectedTopics.add("Java")
        }

        if (checkJavaScript.isChecked) {
            selectedTopics.add("JavaScript")
        }

        if (checkTypeScript.isChecked) {
            selectedTopics.add("TypeScript")
        }

        if (checkReact.isChecked) {
            selectedTopics.add("React.js")
        }

        if (checkNextJs.isChecked) {
            selectedTopics.add("Next.js")
        }

        if (checkNodeJs.isChecked) {
            selectedTopics.add("Node.js")
        }

        if (checkNestJs.isChecked) {
            selectedTopics.add("NestJS")
        }

        if (checkPython.isChecked) {
            selectedTopics.add("Python")
        }

        if (checkKotlin.isChecked) {
            selectedTopics.add("Kotlin")
        }

        if (checkAndroid.isChecked) {
            selectedTopics.add("Android")
        }

        if (checkSql.isChecked) {
            selectedTopics.add("SQL")
        }

        return selectedTopics
    }

    // =========================================================
    // GET SELECTED DIFFICULTY
    // =========================================================

    private fun getSelectedDifficulty(): String {

        return when {

            easyRadio.isChecked -> "Easy"

            mediumRadio.isChecked -> "Medium"

            hardRadio.isChecked -> "Hard"

            else -> ""
        }
    }
}