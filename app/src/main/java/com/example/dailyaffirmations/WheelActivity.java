package com.example.dailyaffirmations;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class WheelActivity extends AppCompatActivity {

    private View wheel;

    private final Runnable openQuotes = () -> {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wheel);

        wheel = findViewById(R.id.wheelView);
        Button spinButton = findViewById(R.id.spinButton);

        spinButton.setOnClickListener(v -> {
            spinButton.setEnabled(false); // one spin at a time

            float degrees = 1800 + new Random().nextInt(360);

            wheel.animate()
                    .rotationBy(degrees)
                    .setDuration(3000)
                    .setInterpolator(new DecelerateInterpolator())
                    .withEndAction(() -> {
                        ConfettiView confetti = new ConfettiView(this);
                        addContentView(confetti, new android.view.ViewGroup.LayoutParams(
                                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                                android.view.ViewGroup.LayoutParams.MATCH_PARENT));
                        confetti.start();
                        wheel.postDelayed(openQuotes, 2000);
                    })
                    .start();
        });
    }

    @Override
    protected void onDestroy() {
        wheel.removeCallbacks(openQuotes);
        super.onDestroy();
    }
}