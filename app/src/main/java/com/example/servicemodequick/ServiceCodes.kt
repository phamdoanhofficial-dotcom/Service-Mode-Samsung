package com.example.servicemodequick

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.widget.Toast

object ServiceCodes {
    const val EXTRA_CODE = "code"

    const val BAND_LOCK = "*#2263#"      // Chọn / khóa band (RF band selection)
    const val SERVICE_MODE = "*#0011#"   // Service mode: thông tin LTE/5G, CA

    /** Intent mở trình quay số (hoặc gọi thẳng nếu đã cấp quyền) với mã bí mật. */
    fun buildIntent(ctx: Context, code: String): Intent {
        val uri = Uri.parse("tel:" + Uri.encode(code)) // '#' -> %23
        val granted = ctx.checkSelfPermission(Manifest.permission.CALL_PHONE) ==
            PackageManager.PERMISSION_GRANTED
        return Intent(if (granted) Intent.ACTION_CALL else Intent.ACTION_DIAL, uri)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    fun launch(ctx: Context, code: String) {
        try {
            ctx.startActivity(buildIntent(ctx, code))
        } catch (e: Exception) {
            Toast.makeText(ctx, "Không mở được: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    /** Intent trampoline dùng cho Quick Settings tile. */
    fun trampoline(ctx: Context, code: String, requestCode: Int): PendingIntent {
        val i = Intent(ctx, LaunchActivity::class.java)
            .putExtra(EXTRA_CODE, code)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return PendingIntent.getActivity(
            ctx, requestCode, i,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun trampolineIntent(ctx: Context, code: String): Intent =
        Intent(ctx, LaunchActivity::class.java)
            .putExtra(EXTRA_CODE, code)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    val isAtLeast34 get() = Build.VERSION.SDK_INT >= 34
}
