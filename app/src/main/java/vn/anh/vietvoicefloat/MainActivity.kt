package vn.anh.vietvoicefloat

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val requestAudio = 41
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 40, 32, 28)
            setBackgroundColor(0xFF111318.toInt())
        }
        val heading = TextView(this).apply {
            text = "VIỆT VOICE FLOAT"
            textSize = 23f
            setTextColor(0xFFF2F2F2.toInt())
            setPadding(0, 8, 0, 18)
        }
        box.addView(heading)
        val desc = TextView(this).apply {
            text = "Micro nổi kéo thả • Nhận dạng tiếng Việt • Giao diện tối\n\n1. Cấp quyền hiển thị nổi.\n2. Bật dịch vụ Trợ năng để chèn chữ.\n3. Cấp quyền micro rồi bật nút nổi."
            textSize = 15f
            setTextColor(0xFFCCCCCC.toInt())
            setPadding(0, 0, 0, 18)
        }
        box.addView(desc)
        fun addButton(caption: String, action: () -> Unit) {
            box.addView(Button(this).apply { text = caption; setOnClickListener { action() } })
        }
        addButton("CẤP QUYỀN HIỂN THỊ NỔI") {
            if (!Settings.canDrawOverlays(this)) startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            else Toast.makeText(this, "Đã có quyền hiển thị nổi", Toast.LENGTH_SHORT).show()
        }
        addButton("MỞ CÀI ĐẶT TRỢ NĂNG") { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        addButton("CẤP QUYỀN MICRO") {
            if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
                requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), requestAudio)
            else Toast.makeText(this, "Đã có quyền micro", Toast.LENGTH_SHORT).show()
        }
        addButton("BẬT NÚT MICRO NỔI") {
            if (!Settings.canDrawOverlays(this)) {
                Toast.makeText(this, "Hãy cấp quyền hiển thị nổi trước", Toast.LENGTH_LONG).show()
            } else if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), requestAudio)
            } else {
                startService(Intent(this, FloatingService::class.java))
                finish()
            }
        }
        setContentView(box)
    }
}
