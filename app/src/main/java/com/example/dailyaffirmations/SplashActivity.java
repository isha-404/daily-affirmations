// app/src/main/java/.../SplashActivity.java
package com.example.dailyaffirmations;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final long TYPING_DELAY = 60; // ms per char
    private static final long WAIT_AFTER_TYPING = 700; // ms before transition
    private final Handler handler = new Handler();
    private String splashText = "Daily Affirmations";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Important: use Splash theme in manifest so windowBackground shows instantly
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        TextView splashTextView = findViewById(R.id.splashText);
        startTypingAnimation(splashTextView, splashText);
    }

    private void startTypingAnimation(TextView tv, String text) {
        tv.setText("");
        final int length = text.length();
        final Runnable[] charRunner = new Runnable[1];
        final int[] index = {0};

        charRunner[0] = () -> {
            if (index[0] < length) {
                tv.append(String.valueOf(text.charAt(index[0])));
                index[0]++;
                handler.postDelayed(charRunner[0], TYPING_DELAY);
            } else {
                // small pause then fade + launch main
                handler.postDelayed(this::fadeAndStartMain, WAIT_AFTER_TYPING);
            }
        };
        handler.post(charRunner[0]);
    }

    private void fadeAndStartMain() {
        // Fade-out animation for the entire activity's root view
        Animation fadeOut = new AlphaAnimation(1.0f, 0.0f);
        fadeOut.setDuration(350);
        fadeOut.setAnimationListener(new Animation.AnimationListener() {
            @Override public void onAnimationStart(Animation animation) {}
            @Override public void onAnimationEnd(Animation animation) {
                // Start MainActivity
                Intent intent = new Intent(SplashActivity.this, WheelActivity.class);
                startActivity(intent);
                finish();
                // Optional: override transition to none because we already faded
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
            @Override public void onAnimationRepeat(Animation animation) {}
        });

        findViewById(R.id.splashLayout).startAnimation(fadeOut);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
