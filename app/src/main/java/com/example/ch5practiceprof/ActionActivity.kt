package com.example.ch5practiceprof


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ActionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_action)

        val btnWeb = findViewById<Button>(R.id.btn_web)
        val btnMap = findViewById<Button>(R.id.btn_map)
        val btnDial = findViewById<Button>(R.id.btn_dial)

        // 1. 웹 브라우저 열기 (암시적 인텐트)
        btnWeb.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(intent)
        }

        // 2. 지도 앱 열기 (암시적 인텐트) - geo:위도,경도?q=검색어
        btnMap.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:37.5665,126.9780?q=Seoul"))
            startActivity(intent)
        }

        // 3. 전화 다이얼 열기 (암시적 인텐트)
        btnDial.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:010-1234-5678"))
            startActivity(intent)
        }
    }
}