package com.example.productmanager_2204

import android.os.Bundle
import android.widget.Button
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Giữ giao diện không bị thanh hệ thống che
        val root = findViewById<View>(R.id.mainRoot)
        val padding = root.paddingLeft

        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                padding + bars.left,
                padding + bars.top,
                padding + bars.right,
                padding + bars.bottom
            )

            insets
        }

        // Mở trang chủ lần đầu
        if (savedInstanceState == null) {
            moFragment_2204(HomeFragment())
        }

        // Nút chuyển trang chủ
        findViewById<Button>(R.id.btnHome)
            .setOnClickListener {
                moFragment_2204(HomeFragment())
            }

        // Nút chuyển danh sách sản phẩm
        findViewById<Button>(R.id.btnProduct)
            .setOnClickListener {
                moFragment_2204(ProductFragment())
            }
    }

    // Thay Fragment đang hiển thị
    private fun moFragment_2204(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
