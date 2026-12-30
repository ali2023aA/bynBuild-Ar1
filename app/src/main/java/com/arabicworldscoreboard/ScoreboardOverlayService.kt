package com.arabicworldscoreboard

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView

/** Prototype overlay only. Clock is deliberately labelled as a demo, not broadcast-synchronised. */
class ScoreboardOverlayService : Service() {
    private lateinit var wm: WindowManager
    private var panel: LinearLayout? = null

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(18, 10, 18, 10)
            setBackgroundColor(Color.argb(238, 245, 245, 238))
            layoutDirection = LinearLayout.LAYOUT_DIRECTION_RTL
        }
        box.addView(TextView(this).apply {
            text = "الدوري الإنجليزي الممتاز"
            setTextColor(Color.rgb(25, 55, 110)); textSize = 13f; gravity = Gravity.CENTER
        })
        box.addView(TextView(this).apply {
            text = "إيفرتون      0  –  0      مانشستر سيتي"
            setTextColor(Color.BLACK); textSize = 21f; gravity = Gravity.CENTER
        })
        box.addView(TextView(this).apply {
            text = "توقيت تجريبي — بانتظار مزامنة ساعة البث"
            setTextColor(Color.DKGRAY); textSize = 11f; gravity = Gravity.CENTER
        })
        val type = if (android.os.Build.VERSION.SDK_INT >= 26)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL; y = 48 }
        wm.addView(box, params)
        panel = box
    }

    override fun onDestroy() {
        panel?.let { wm.removeView(it) }
        panel = null
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
