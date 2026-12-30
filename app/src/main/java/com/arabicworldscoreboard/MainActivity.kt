package com.arabicworldscoreboard

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 36, 28, 24)
            layoutDirection = LinearLayout.LAYOUT_DIRECTION_RTL
        }
        root.addView(TextView(this).apply {
            text = "السكوربورد العربي العالمي"
            textSize = 25f
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "نسخة أولية لجهاز GT MEDIA Combo 4K – Android 9 / Mars\n\nهذه النسخة تختبر طبقة العرض فوق التطبيقات. مزامنة ساعة القناة تلقائياً لم تُفعّل بعد."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 24)
        })
        root.addView(Button(this).apply {
            text = "السماح بالظهور فوق القنوات"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val i = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName"))
                    startActivity(i)
                } else Toast.makeText(this@MainActivity, "الإذن مفعّل", Toast.LENGTH_SHORT).show()
            }
        })
        root.addView(Button(this).apply {
            text = "تشغيل نموذج السكوربورد"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    Toast.makeText(this@MainActivity, "فعّل إذن الظهور فوق التطبيقات أولاً", Toast.LENGTH_LONG).show()
                } else {
                    startService(Intent(this@MainActivity, ScoreboardOverlayService::class.java))
                }
            }
        })
        root.addView(Button(this).apply {
            text = "إيقاف السكوربورد"
            setOnClickListener { stopService(Intent(this@MainActivity, ScoreboardOverlayService::class.java)) }
        })
        root.addView(TextView(this).apply {
            text = "ملاحظة: نجاح الظهور فوق فيديو DVB يعتمد على طريقة عرض الفيديو في سوفتوير Mars. قد تمنع وحدة فك الترميز التقاط صورة القناة أو تغطيتها."
            textSize = 13f
            setPadding(0, 28, 0, 0)
        })
        setContentView(root)
    }
}
