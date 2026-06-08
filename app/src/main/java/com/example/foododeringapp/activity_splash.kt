package com.example.foododeringapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // තත්පර 3කට පස්සේ MainActivity එකට යනවා
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // ආයෙත් Back එද්දී Splash එකට එන්න බැරි වෙන්න මේක වහනවා
        }, 3000)
    }
}