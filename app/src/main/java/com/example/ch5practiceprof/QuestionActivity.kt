package com.example.ch5practiceprof

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuestionActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_DRINK = "extra_drink"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        // 이전 액티비티에서 전달받은 데이터
        val name = intent.getStringExtra(MainActivity.EXTRA_NAME)
        val age = intent.getStringExtra(MainActivity.EXTRA_AGE)

        val radioGroup = findViewById<RadioGroup>(R.id.rg_drinks)
        val btnResult = findViewById<Button>(R.id.btn_result)

        btnResult.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId

            if (selectedId == -1) {
                Toast.makeText(this, "음료를 하나 선택해주세요.", Toast.LENGTH_SHORT).show()
            } else {
                val selectedRadioButton = findViewById<RadioButton>(selectedId)
                val drink = selectedRadioButton.text.toString()

                val resultIntent = Intent(this, ResultActivity::class.java).apply {
                    putExtra(MainActivity.EXTRA_NAME, name)
                    putExtra(MainActivity.EXTRA_AGE, age)
                    putExtra(EXTRA_DRINK, drink)
                }
                startActivity(resultIntent)
            }
        }
    }
}