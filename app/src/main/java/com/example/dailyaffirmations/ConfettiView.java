package com.example.dailyaffirmations;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import java.util.Random;

public class ConfettiView extends View {

    private static final int COUNT = 180;
    private static final int[] PALETTE = {
            0xFFFF8FAB, 0xFFFFB870, 0xFFFFE066,
            0xFF8FD694, 0xFF7CC4FA, 0xFFB794F4
    };

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float[] dx = new float[COUNT];
    private final float[] dy = new float[COUNT];
    private final float[] radius = new float[COUNT];
    private final int[] color = new int[COUNT];
    private final ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);

    public ConfettiView(Context context) {
        super(context);

        Random random = new Random();
        float density = getResources().getDisplayMetrics().density;

        for (int i = 0; i < COUNT; i++) {
            double angle = random.nextDouble() * Math.PI; // upward half only
            float speed = 0.7f + random.nextFloat() * 0.5f;

            dx[i] = (float) Math.cos(angle) * speed;
            dy[i] = (float) Math.sin(angle) * speed;
            radius[i] = (5 + random.nextFloat() * 7) * density / 2f;
            color[i] = PALETTE[random.nextInt(PALETTE.length)];
        }

        animator.setDuration(2000);
        animator.setInterpolator(new DecelerateInterpolator());
        animator.addUpdateListener(a -> invalidate());
    }

    public void start() {
        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float progress = (float) animator.getAnimatedValue();
        float distance = progress * getHeight() * 0.75f;
        float centerX = getWidth() / 2f;
        float centerY = getHeight() * 0.95f;
        int alpha = (int) (255 * Math.min(1f, (1f - progress) / 0.35f));

        for (int i = 0; i < COUNT; i++) {
            paint.setColor(color[i]);
            paint.setAlpha(alpha);
            canvas.drawCircle(
                    centerX + dx[i] * distance,
                    centerY - dy[i] * distance,
                    radius[i],
                    paint);
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        animator.cancel();
        super.onDetachedFromWindow();
    }
}