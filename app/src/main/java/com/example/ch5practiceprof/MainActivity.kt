package com.example.ch5practiceprof

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // 인텐트 키 상수화 (Software Engineering 베스트 프랙티스)
    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_AGE = "extra_age"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.et_name)
        val etAge = findViewById<EditText>(R.id.et_age)
        val btnNext = findViewById<Button>(R.id.btn_next)

        btnNext.setOnClickListener {
            val name = etName.text.toString().trim()
            val age = etAge.text.toString().trim()

            // 입력값 검증 (방어적 프로그래밍)
            if (name.isEmpty() || age.isEmpty()) {
                Toast.makeText(this, "이름과 나이를 모두 입력해주세요.", Toast.LENGTH_SHORT).show()
            } else {
                // 명시적 인텐트를 통한 화면 전환
                val intent = Intent(this, QuestionActivity::class.java).apply {
                    putExtra(EXTRA_NAME, name)
                    putExtra(EXTRA_AGE, age)
                }
                startActivity(intent)
            }
        }
    }
}