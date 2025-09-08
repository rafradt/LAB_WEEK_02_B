package com.example.lab_week_02_b

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    companion object {
        private const val COLOR_KEY = "COLOR_KEY"
        private const val ERROR_KEY = "ERROR_KEY"
    }

    // This launcher is for starting ResultActivity and getting a result back
    private val startForResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { activityResult ->
            // This block is executed when ResultActivity finishes
            val data = activityResult.data
            val error = data?.getBooleanExtra(ERROR_KEY, false) ?: false // Elvis operator for null safety

            if (activityResult.resultCode == RESULT_OK && error) {
                // Handle the error case from ResultActivity
                Toast.makeText(
                    this,
                    getString(R.string.color_code_input_invalid), // Make sure this string exists
                    Toast.LENGTH_LONG
                ).show()
            }
            // You can add more conditions here to handle other results from ResultActivity if needed
        }

    // Declare the Button and TextInputEditText as lateinit properties
    private lateinit var submitButton: Button
    private lateinit var colorCodeInputField: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // This links to your activity_main.xml

        // Initialize the views after setContentView
        submitButton = findViewById(R.id.submit_button)
        colorCodeInputField = findViewById(R.id.color_code_input_field)

        submitButton.setOnClickListener {
            val colorCode = colorCodeInputField.text.toString()

            if (colorCode.isNotEmpty()) {
                if (colorCode.length < 6) {
                    Toast.makeText(
                        this,
                        getString(R.string.color_code_input_wrong_length), // Make sure this string exists
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    // Create an Intent to start ResultActivity
                    val resultIntent = Intent(this, ResultActivity::class.java)
                    resultIntent.putExtra(COLOR_KEY, colorCode)
                    startForResult.launch(resultIntent) // Use the new Activity Result API
                }
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.color_code_input_empty), // Make sure this string exists
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
