package com.example.servicemodequick

import android.Manifest
import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Xin quyền gọi để mã được thực thi ngay, không cần bấm nút gọi
        requestPermissions(arrayOf(Manifest.permission.CALL_PHONE), 100)

        val pad = (20 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad * 2, pad, pad)
        }

        root.addView(TextView(this).apply {
            text = "Service Mode nhanh"
            textSize = 26f
            gravity = Gravity.CENTER
        })

        fun addButton(label: String, code: String) {
            root.addView(Button(this).apply {
                text = label
                isAllCaps = false
                textSize = 16f
                setOnClickListener { ServiceCodes.launch(this@MainActivity, code) }
            }, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = pad })
        }

        addButton("Khóa band  (${ServiceCodes.BAND_LOCK})", ServiceCodes.BAND_LOCK)
        addButton("Service mode / CA  (${ServiceCodes.SERVICE_MODE})", ServiceCodes.SERVICE_MODE)

        root.addView(TextView(this).apply {
            text = """
                Cách dùng nhanh:
                • Nhấn giữ icon app để chọn shortcut.
                • Vuốt Quick Settings → biểu tượng bút chì → kéo ô "Khóa band" / "Service mode" ra.

                Gợi ý trong menu *#2263#:
                • Chọn "LTE BAND PREFERENCE" hoặc "5G/NR BAND" rồi tick band muốn dùng.
                • Muốn gộp CA: chọn đủ các band thuộc tổ hợp CA nhà mạng hỗ trợ (ví dụ B3+B7, B1+B3...), đừng khóa 1 band duy nhất.
                • Dùng *#0011# để xem band/CA đang chạy (mục PCC/SCC).

                Lưu ý: menu có thể bị ẩn hoặc không có trên một số firmware/nhà mạng. Thay đổi sai có thể mất sóng — bật/tắt chế độ máy bay hoặc khởi động lại để về mặc định.
            """.trimIndent()
            textSize = 14f
            setPadding(0, pad * 2, 0, 0)
        })

        setContentView(ScrollView(this).apply { addView(root) })
    }
}
