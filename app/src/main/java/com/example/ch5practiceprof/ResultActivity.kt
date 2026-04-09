package com.example.ch5practiceprof

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvFinalResult = findViewById<TextView>(R.id.tv_final_result)
        val btnGoAction = findViewById<Button>(R.id.btn_go_action)

        // 전달받은 데이터 추출
        val name = intent.getStringExtra(MainActivity.EXTRA_NAME) ?: "이름 없음"
        val age = intent.getStringExtra(MainActivity.EXTRA_AGE) ?: "0"
        val drink = intent.getStringExtra(QuestionActivity.EXTRA_DRINK) ?: "선택 없음"

        // 결과 문구 조합 및 출력
        val resultText = "\"$name\"님은 \"$age\"세이며,\n\n\"$drink\"를(을)\n가장 좋아합니다!"
        tvFinalResult.text = resultText

        // 4번째 액티비티로 이동 (암시적 인텐트를 다루는 허브 화면)
        btnGoAction.setOnClickListener {
            val actionIntent = Intent(this, ActionActivity::class.java)
            startActivity(actionIntent)
        }
    }
}