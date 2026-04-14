package com.example.routefinderke

import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.AnticipateOvershootInterpolator
import android.view.animation.BounceInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.progressindicator.CircularProgressIndicator

class SplashActivity : AppCompatActivity() {

    private lateinit var busIcon: ImageView
    private lateinit var appName: TextView
    private lateinit var subtitle: TextView
    private lateinit var progressIndicator: CircularProgressIndicator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        initializeViews()
        startAnimations()
    }

    private fun initializeViews() {
        busIcon = findViewById(R.id.busIcon)
        appName = findViewById(R.id.appName)
        subtitle = findViewById(R.id.subtitle)
        progressIndicator = findViewById(R.id.progressIndicator)
    }

    private fun startAnimations() {
        // Bus icon animation (bounce and fade in)
        val busScaleX = PropertyValuesHolder.ofFloat(View.SCALE_X, 0f, 1.2f, 1f)
        val busScaleY = PropertyValuesHolder.ofFloat(View.SCALE_Y, 0f, 1.2f, 1f)
        val busAlpha = PropertyValuesHolder.ofFloat(View.ALPHA, 0f, 1f)

        val busAnimator = ObjectAnimator.ofPropertyValuesHolder(busIcon, busScaleX, busScaleY, busAlpha)
        busAnimator.duration = 800
        busAnimator.interpolator = BounceInterpolator()
        busAnimator.start()

        // App name animation (slide up and fade in)
        val appNameY = PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, 100f, 0f)
        val appNameAlpha = PropertyValuesHolder.ofFloat(View.ALPHA, 0f, 1f)

        val appNameAnimator = ObjectAnimator.ofPropertyValuesHolder(appName, appNameY, appNameAlpha)
        appNameAnimator.duration = 600
        appNameAnimator.startDelay = 300
        appNameAnimator.interpolator = AccelerateDecelerateInterpolator()
        appNameAnimator.start()

        // Subtitle animation
        val subtitleAlpha = PropertyValuesHolder.ofFloat(View.ALPHA, 0f, 1f)
        val subtitleScale = PropertyValuesHolder.ofFloat(View.SCALE_X, 0.8f, 1f)

        val subtitleAnimator = ObjectAnimator.ofPropertyValuesHolder(subtitle, subtitleAlpha, subtitleScale)
        subtitleAnimator.duration = 500
        subtitleAnimator.startDelay = 600
        subtitleAnimator.interpolator = AnticipateOvershootInterpolator()
        subtitleAnimator.start()

        // Progress indicator
        Handler(Looper.getMainLooper()).postDelayed({
            progressIndicator.animate()
                .alpha(1f)
                .setDuration(300)
                .start()
        }, 800)

        // Navigate to Main Activity
        Handler(Looper.getMainLooper()).postDelayed({
            // Fade out animation
            busIcon.animate()
                .alpha(0f)
                .setDuration(300)
                .start()
            appName.animate()
                .alpha(0f)
                .setDuration(300)
                .start()
            subtitle.animate()
                .alpha(0f)
                .setDuration(300)
                .withEndAction {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                }
                .start()
        }, 3000)
    }
}