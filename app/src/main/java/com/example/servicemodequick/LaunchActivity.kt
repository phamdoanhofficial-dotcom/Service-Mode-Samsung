package com.example.servicemodequick

import android.app.Activity
import android.os.Bundle

/** Activity không giao diện: nhận mã từ shortcut/tile, quay số rồi tự đóng. */
class LaunchActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val code = intent.getStringExtra(ServiceCodes.EXTRA_CODE)
        if (code != null) ServiceCodes.launch(this, code)
        finish()
    }
}
