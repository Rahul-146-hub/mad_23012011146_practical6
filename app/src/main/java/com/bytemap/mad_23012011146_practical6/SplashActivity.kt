package com.bytemap.mad_23012011146_practical6

import android.content.Intent
import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity(), Animation.AnimationListener {
    lateinit var gunilogo : ImageView
    lateinit var animgrowspin : Animation
    lateinit var guniframeanimation : AnimationDrawable
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }


        gunilogo = findViewById(R.id.image)
        gunilogo.setBackgroundResource(R.drawable.uvpce_animation_list)
        guniframeanimation = gunilogo.background as AnimationDrawable

        animgrowspin = AnimationUtils.loadAnimation(this, R.anim.twin_animation)
        animgrowspin.setAnimationListener(this)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            guniframeanimation.start()
            gunilogo.startAnimation(animgrowspin)
        } else {
            guniframeanimation.stop()
        }
    }

    override fun onAnimationEnd(p0: Animation?) {
        Intent(this,MainActivity::class.java).also {startActivity(it) }
    }

    override fun onAnimationRepeat(p0: Animation?) {
    }

    override fun onAnimationStart(p0: Animation?) {
    }

}