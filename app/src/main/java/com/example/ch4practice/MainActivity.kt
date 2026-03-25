package com.example.ch4practice
// 안드로이드 액티비티의 생명주기에서 상태를 전달받을 때 사용하는 클래스
import android.os.Bundle

// 클릭 이벤트 등 View 객체를 다룰 때 사용하는 클래스
import android.view.View

// 배너 이미지를 직접 찾아와 바꾸기 위해 ImageView 사용
import android.widget.ImageView

// 화면에 짧은 안내 문구를 띄우는 Toast 클래스
import android.widget.Toast

// Edge-to-Edge(화면 끝까지 UI 확장) 기능 사용
import androidx.activity.enableEdgeToEdge

// AppCompatActivity를 상속받아 액티비티 생성
import androidx.appcompat.app.AppCompatActivity

// 윈도우 인셋 처리용 클래스
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// MainActivity 클래스 선언
// AppCompatActivity를 상속받아 안드로이드의 기본 액티비티 기능 사용
class MainActivity : AppCompatActivity() {

    // 배너 이미지가 몇 번 클릭되었는지 저장하는 변수
    // 처음에는 0으로 시작
    // 이 값을 이용해 banner1과 banner2를 번갈아 보여줌
    var index = 0

    // 액티비티가 처음 생성될 때 자동으로 실행되는 함수
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 상태바/내비게이션바 영역까지 화면을 확장해서 사용할 수 있게 설정
        enableEdgeToEdge()

        // 화면에 보여줄 XML 레이아웃 파일을 activity_main.xml로 지정
        setContentView(R.layout.activity_main)

        // menu라는 id를 가진 최상위 레이아웃에 대해
        // 시스템 바(상태바, 내비게이션바) 영역만큼 padding을 자동으로 적용
        // 즉, 화면 요소가 상태바나 하단 내비게이션바에 겹치지 않도록 처리
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.menu)) { v, insets ->

            // 시스템 바 영역의 크기를 가져옴
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // 가져온 시스템 바 크기만큼 padding 적용
            // left, top, right, bottom 순서
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            // 처리된 insets 반환
            insets
        }
    }

    // -----------------------------
    // 아래부터는 각 메뉴 버튼의 클릭 이벤트 처리 함수들
    // XML 파일에서 android:onClick 속성으로 연결해서 사용 가능
    // 예: android:onClick="onBookListClick"
    // -----------------------------

    // 도서목록 버튼 클릭 시 실행
    fun onBookListClick(view: View?) {
        // 현재 화면(MainActivity) 기준으로 Toast 메시지 출력
        // LENGTH_LONG: 비교적 길게 표시
        Toast.makeText(
            applicationContext,
            "도서목록 버튼을 클릭하였습니다",
            Toast.LENGTH_LONG
        ).show()
    }

    // E-Book 버튼 클릭 시 실행
    fun onEBookClick(view: View?) {
        Toast.makeText(
            applicationContext,
            "E-Book 버튼을 클릭하였습니다",
            Toast.LENGTH_LONG
        ).show()
    }

    // 고객문의 버튼 클릭 시 실행
    fun onCustomerInquiryClick(view: View?) {
        Toast.makeText(
            applicationContext,
            "고객문의 버튼을 클릭하였습니다",
            Toast.LENGTH_LONG
        ).show()
    }

    // 나의페이지 버튼 클릭 시 실행
    fun onMyPageClick(view: View?) {
        Toast.makeText(
            applicationContext,
            "나의페이지 버튼을 클릭하였습니다",
            Toast.LENGTH_LONG
        ).show()
    }

    // 마켓정보 버튼 클릭 시 실행
    fun onMarketInfoClick(view: View?) {
        Toast.makeText(
            applicationContext,
            "마켓정보 버튼을 클릭하였습니다",
            Toast.LENGTH_LONG
        ).show()
    }

    // 설정 버튼 클릭 시 실행
    fun onSettingClick(view: View?) {
        Toast.makeText(
            applicationContext,
            "설정 버튼을 클릭하였습니다",
            Toast.LENGTH_LONG
        ).show()
    }

    // -----------------------------
    // 배너 이미지 클릭 이벤트 처리
    // -----------------------------
    fun onBannerClick(view: View?) {

        // activity_main.xml 안에 있는 imageView2를 찾아서 ImageView 객체로 저장
        // imageView2는 현재 배너 역할을 하는 이미지라고 볼 수 있음
        val menuObj: ImageView = findViewById(R.id.imageView2)

        // index 값이 짝수이면 banner2를 보여주고,
        // 홀수이면 banner1을 보여줌
        // 즉, 클릭할 때마다 두 배너 이미지가 번갈아 교체됨
        if (index % 2 == 0) {
            menuObj.setImageResource(R.drawable.banner2)
        } else {
            menuObj.setImageResource(R.drawable.banner1)
        }

        // 클릭이 끝났으므로 index를 1 증가시킴
        // 다음 클릭에서는 반대 이미지가 나오게 됨
        index++
    }
}